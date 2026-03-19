package se.telenor.posimplification.service;

import io.temporal.workflow.Async;
import io.temporal.workflow.Promise;
import io.temporal.workflow.Workflow;
import org.slf4j.Logger;
import se.telenor.posimplification.orchestration.workflow.WorkflowActivityBase;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.records.ProcessContext;
import se.telenor.posimplification.service.dataObjects.records.ProductOrderStatus;
import se.telenor.posimplification.service.enums.GroupStage;
import se.telenor.posimplification.service.enums.GroupState;

import java.util.*;
import java.util.stream.Collectors;

public class ProductOrderProcessOrchestrator {

    private static final Logger log = Workflow.getLogger(ProductOrderProcessOrchestrator.class);

    private final GroupProcessorRegistry groupProcessorRegistry;
    private  Map<Integer, Group> groupsById;
    private  ProcessContext processContext;
    private  OrderStatusStore statusStore;

    public ProductOrderProcessOrchestrator(WorkflowActivityBase activities) {
        this.groupProcessorRegistry = new GroupProcessorRegistry(activities);
    }

    /**
     * Stage + State orchestration:
     * - Groups move independently through PRODUCT -> RESOURCE -> SERVICE
     * - Work runs only for groups in READY
     * - BLOCKED -> READY when all dependencies have completed the group's CURRENT stage
     *   (or are already beyond that stage)
     * - If a dependency is HELD/PAUSED/FAILED/CANCELLED, dependents stay BLOCKED
     * - Unrelated groups continue (no global stage barrier)
     */
    public void orchestrateProductOrderProcessByGroups(ProcessContext processContext, OrderStatusStore statusStore) {

        initOrchestration(processContext, statusStore);

        if (groupsById == null || groupsById.isEmpty()) {
            return;
        }

        processAllGroups();
        // log/emit summary of stuck groups
        logStuckGroups();
    }

    private void initOrchestration(ProcessContext processContext, OrderStatusStore statusStore) {
        this.groupsById = processContext.groupsById();
        this.processContext = processContext;
        this.statusStore = statusStore;
    }

    private void processAllGroups() {
        while (true) {

            boolean unblockedAny = unblockEligibleGroups();
            List<Group> runnable = getRunnableGroups(); // state == READY

            if (shouldStopProcessing(runnable, unblockedAny)) {
                break;
            }

            if (runnable.isEmpty()) {
                continue;
            }

            runRunnableGroupsInParallel(runnable);
        }
    }

    private boolean shouldStopProcessing(List<Group> runnable, boolean unblockedAny) {
        return runnable.isEmpty() && !unblockedAny;
    }

    private List<Group> getRunnableGroups() {
        return sortedGroups().stream()
                .filter(g -> g.getState() == GroupState.READY)
                .collect(Collectors.toList());
    }

    private void runRunnableGroupsInParallel(List<Group> runnable) {
        List<Promise<Void>> promises = new ArrayList<>();

        for (Group group : runnable) {
            Promise<Void> p = Async.procedure(() -> runOneGroupStage(group));
            promises.add(p);
        }

        Promise.allOf(promises).get();
    }

    private void runOneGroupStage(Group group) {
        transitionGroupStateToInProgress(group);

        try {
            executeGroupStage(group);
            handleStageSuccess(group);

        } catch (Exception e) {
            handleStageFailure(group, e);
        }
    }

    private void handleStageFailure(Group group, Exception exception) {

        // TBD on how to classify failures (FAILED vs PAUSED vs HELD).
        // For now: FAILED
        transitionGroupState(
                group,
                GroupState.FAILED,
                exception
        );
    }

    private void transitionGroupStateToInProgress(Group group) {

        // Move to IN_PROGRESS
        transitionGroupState(
                group,
                GroupState.IN_PROGRESS,
                null
        );
    }

    private void transitionGroupState(Group group, GroupState newState, Exception e) {

        boolean isError = null != e;

        String eventMessage = isError
                ? "Stage " + group.getStage() + " failed " + e.getMessage()
                : group.getType() + " started stage " + group.getStage();

                group.setState(newState);

        ProductOrderStatus.StatusEvent event = isError
                ? ProductOrderStatus.StatusEvent.error(Workflow.currentTimeMillis(), newState.name(), eventMessage)
                : ProductOrderStatus.StatusEvent.info(Workflow.currentTimeMillis(), newState.name(), eventMessage);

        statusStore.setGroupState(
                group.getId(),
                newState.name(),
                toStatusStage(group.getStage()),
                event,
                Workflow.currentTimeMillis()
        );
    }

    private void handleStageSuccess(Group group) {
        // Stage execution successful

        group.setState(GroupState.COMPLETED);
        statusStore.addGroupEvent(
                group.getId(),
                ProductOrderStatus.StatusEvent.info(
                        Workflow.currentTimeMillis(),
                        "STAGE_COMPLETED",
                        "Stage " + group.getStage() + " completed successfully"
                ),
                Workflow.currentTimeMillis()
        );

        // Advance to next stage (or remain COMPLETED if already at SERVICE)
        advanceGroupToNextStage(group);
    }

    private void executeGroupStage(Group group) {
        GroupProcessor processor = groupProcessorRegistry.resolve(group.getType(), group.getStage());
        processor.processGroup(
                processContext.productOrder(),
                processContext.itemsById(),
                group,
                statusStore
        );
    }

    private void advanceGroupToNextStage(Group group) {
        GroupStage current = group.getStage();

        if (current == GroupStage.SERVICE) {
            // Entire lifecycle done
            statusStore.addGroupEvent(
                    group.getId(),
                    ProductOrderStatus.StatusEvent.info(
                            Workflow.currentTimeMillis(),
                            "GROUP_LIFECYCLE_COMPLETED",
                            "Group lifecycle completed (SERVICE done)"
                    ),
                    Workflow.currentTimeMillis()
            );
            return;
        }

        GroupStage next = nextStage(current);
        group.setStage(next);

        // When entering a stage:
        // - independent groups start READY
        // - dependent groups start BLOCKED
        boolean hasDeps = group.getDependentGroups() != null && !group.getDependentGroups().isEmpty();
        group.setState(hasDeps ? GroupState.BLOCKED : GroupState.READY);

        statusStore.setGroupState(
                group.getId(),
                group.getState().name(),
                toStatusStage(group.getStage()),
                ProductOrderStatus.StatusEvent.info(
                        Workflow.currentTimeMillis(),
                        "STAGE_ENTERED",
                        "Entered stage " + group.getStage() + " with state " + group.getState()
                ),
                Workflow.currentTimeMillis()
        );
    }

    /**
     * BLOCKED -> READY when all dependencies have COMPLETED the blocked group's CURRENT stage,
     * or are already beyond that stage.
     */
    private boolean unblockEligibleGroups() {
        boolean changed = false;

        for (Group blocked : sortedGroups()) {
            if (blocked.getState() != GroupState.BLOCKED) continue;

            if (depsSatisfiedForStage(blocked)) {
                blocked.setState(GroupState.READY);
                changed = true;

                statusStore.setGroupState(
                        blocked.getId(),
                        blocked.getState().name(),
                        toStatusStage(blocked.getStage()),
                        ProductOrderStatus.StatusEvent.info(
                                Workflow.currentTimeMillis(),
                                "GROUP_UNBLOCKED",
                                "Dependencies satisfied for stage " + blocked.getStage() + ", moved to READY"
                        ),
                        Workflow.currentTimeMillis()
                );
            }
        }

        return changed;
    }

    /**
     * Dependency satisfaction rule:
     * A dependency "satisfies" current stage if:
     * - dep is COMPLETED in the same stage, OR
     * - dep is already in a later stage (meaning it must have completed earlier stages)
     * <p>
     * If dependency is FAILED/HELD/PAUSED/CANCELLED/etc => not satisfied.
     */
    private boolean depsSatisfiedForStage(Group group) {
        Set<Integer> depIds = Optional.ofNullable(group.getDependentGroups()).orElse(Collections.emptySet());
        if (depIds.isEmpty()) return true;

        GroupStage neededStage = group.getStage();

        for (Integer depId : depIds) {
            Group dep = groupsById.get(depId);
            if (dep == null) return false;

            // terminal/problem states should block dependents
            if (isProblemOrTerminal(dep.getState())) {
                return false;
            }

            // If dependency is still behind in stage, it can't satisfy
            if (dep.getStage().ordinal() < neededStage.ordinal()) {
                return false;
            }

            // If dependency is exactly in same stage, it must be COMPLETED
            if (dep.getStage() == neededStage && dep.getState() != GroupState.COMPLETED) {
                return false;
            }

            // If dep.stage is ahead => satisfied automatically
        }

        return true;
    }

    private boolean isProblemOrTerminal(GroupState state) {
        return state == GroupState.FAILED
                || state == GroupState.HELD
                || state == GroupState.PAUSED
                || state == GroupState.CANCELLED
                || state == GroupState.CANCELLATION_IN_PROGRESS;
    }

    private GroupStage nextStage(GroupStage stage) {
        return switch (stage) {
            case PRODUCT -> GroupStage.RESOURCE;
            case RESOURCE -> GroupStage.SERVICE;
            case SERVICE -> GroupStage.SERVICE; // should not happen
        };
    }

    private GroupStage toStatusStage(GroupStage stage) {
        return switch (stage) {
            case PRODUCT -> GroupStage.PRODUCT;
            case RESOURCE -> GroupStage.RESOURCE;
            case SERVICE -> GroupStage.SERVICE;
        };
    }

    private List<Group> sortedGroups() {
        return groupsById.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }

    private void logStuckGroups() {
        List<Group> stuck = sortedGroups().stream()
                .filter(g ->
                        g.getState() == GroupState.BLOCKED
                                || g.getState() == GroupState.HELD
                                || g.getState() == GroupState.PAUSED
                                || g.getState() == GroupState.FAILED
                                || g.getState() == GroupState.CANCELLED
                                || g.getState() == GroupState.CANCELLATION_IN_PROGRESS
                )
                .toList();

        if (!stuck.isEmpty()) {
            log.warn("Orchestration ended with stuck groups: {}", stuck.stream()
                    .map(g -> "id=" + g.getId() + ", stage=" + g.getStage() + ", state=" + g.getState())
                    .collect(Collectors.joining(" | ")));
        }
    }
}

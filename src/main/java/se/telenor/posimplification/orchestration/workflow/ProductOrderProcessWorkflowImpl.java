package se.telenor.posimplification.orchestration.workflow;

import io.temporal.spring.boot.WorkflowImpl;
import io.temporal.workflow.Workflow;
import org.slf4j.Logger;
import org.springframework.util.CollectionUtils;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;
import se.telenor.posimplification.orchestration.workflow.model.ResourceOrderArg;
import se.telenor.posimplification.service.OrderStatusStore;
import se.telenor.posimplification.service.ProductOrderProcessOrchestrator;
import se.telenor.posimplification.service.client.model.GroupActivitiesModel;
import se.telenor.posimplification.service.client.model.ProductOrderingServiceClientModel;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.records.ProcessContext;
import se.telenor.posimplification.service.dataObjects.records.ProductOrderStatus;
import se.telenor.posimplification.service.dataObjects.records.ResourceExecutionPlan;

import java.util.Map;
import java.util.Objects;

@WorkflowImpl
public class ProductOrderProcessWorkflowImpl extends WorkflowActivityBase {

    private static final int ORDER_EVENTS_MAX = 50;
    private static final int GROUP_EVENTS_MAX = 30;

    private final OrderStatusStore statusStore = new OrderStatusStore();
    private final ProductOrderProcessOrchestrator productOrderProcessOrchestrator;
    private static final Logger log = Workflow.getLogger(ProductOrderProcessWorkflowImpl.class);
    private ProcessContext processContext;

    public ProductOrderProcessWorkflowImpl() {
        super(); // Initialize all activity stubs from WorkflowActivityBase
        this.productOrderProcessOrchestrator = new ProductOrderProcessOrchestrator(this);
    }

    @Override
    public void processProductOrder(ProductOrder productOrder) {
        initialPreparation(productOrder);
        generateGroupsById();

        try {
            updateOrderStateToInProgress();
            setOverallStatusToInProgress();

        } catch (Exception e) {
            log.warn("Failed to patch order state to IN_PROGRESS for orderId={}: {}", processContext.productOrder().getId(),
                    e.getMessage());
            addOrderStateEvent(StateType.FAILED);
        }

        startProcessing();
    }

    private void startProcessing() {
        productOrderProcessOrchestrator.orchestrateProductOrderProcessByGroups(processContext, statusStore);
    }

    private void setOverallStatusToInProgress() {
        statusStore.setOrderTmfState(StateType.IN_PROGRESS.name(), Workflow.currentTimeMillis());
        addOrderStateEvent(StateType.IN_PROGRESS);
    }

    private void addOrderStateEvent(StateType state) {
        statusStore.addOrderEvent(ProductOrderStatus.StatusEvent.info(Workflow.currentTimeMillis(),
                "Order state: " + state.name(), "Product Order #" + processContext.productOrder().getId()
                        + " process started"));
    }

    private void updateOrderStateToInProgress() {
        this.posActivity.patchOrderState(
                new ProductOrderingServiceClientModel
                        .OrderStateReq(processContext.productOrder().getId(), StateType.IN_PROGRESS));
    }

    private void generateGroupsById() {
        //Create group strategy
        Map<Integer, Group> groupsById = this.groupActivities
                .buildGroupingStrategy(new GroupActivitiesModel.GroupingStrategyReq(processContext.itemsById()))
                .groupsById();

        if (CollectionUtils.isEmpty(groupsById)) {
            throw new RuntimeException("Failed to build group strategy for orderId=" + processContext.productOrder().getId());
        }

        updateContextAndStatusWithGroups(groupsById);
    }

    private void updateContextAndStatusWithGroups(Map<Integer, Group> groupsById) {
        processContext = processContext.withGroups(groupsById);
        statusStore.initGroups(groupsById, Workflow.currentTimeMillis());
    }

    private void initialPreparation(ProductOrder productOrder) {
        long nowMillis = Workflow.currentTimeMillis();
        //Create Process Context
        processContext = ProcessContext.from(productOrder, nowMillis);
        //Set order status
        statusStore.initOrder(productOrder.getId(), String.valueOf(productOrder.getState()), nowMillis);
    }

    @Override
    public ProductOrderStatus.OverallStatus getOverallStatus() {
        return statusStore.get();
    }

    @Override
    public void signalResourceOrderCompleted(ResourceOrderArg resourceOrderArg) {

        if (processContext == null || processContext.groupsById() == null) {
            log.warn("Received signalResourceOrderCompleted but processContext is not initialized. resourceOrderId={}",
                    resourceOrderArg.resourceOrder().getId());
            return;
        }

        processContext.groupsById().values().stream()
                .filter(group -> {
                    ResourceExecutionPlan plan = group.getResourceExecutionPlan();
                    return plan != null && Objects.equals(plan.resourceOrderId(), resourceOrderArg.resourceOrder().getId());
                }).findFirst()
                .ifPresentOrElse(group -> {
                            ResourceExecutionPlan existing = group.getResourceExecutionPlan();
                            group.setResourceExecutionPlan(new ResourceExecutionPlan(
                                    existing.batches(),
                                    existing.dependsOnBatches(),
                                    existing.orderItemsToResourceOrderMap(),
                                    existing.orderItemIdToResourceOderItemIdMap(),
                                    existing.resourceOrderId(),
                                    ResourceExecutionPlan.State.COMPLETED
                            ));
                            log.info("Resource order completed signal received. resourceOrderId={}, groupId={}",
                                    resourceOrderArg.resourceOrder().getId(), group.getId());
                        },
                        () -> log.warn("No group found for completed resourceOrderId={}",
                                resourceOrderArg.resourceOrder().getId())
                );

    }
}

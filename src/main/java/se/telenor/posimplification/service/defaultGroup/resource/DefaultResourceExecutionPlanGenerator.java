package se.telenor.posimplification.service.defaultGroup.resource;

import org.springframework.util.CollectionUtils;
import se.telenor.posimplification.domain.components.resourceOrder.ResourceSpecificationHelperComponent;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecRelationship;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.records.ResourceExecutionPlan;

import java.util.*;


/**
 * Analyze all the resource specs for the entire group
 * batch the specs together such that a resource order will be created for each batch
 * Criteria for batching is:
 *    - Identify all the items that has mobile_device type spec
 *    - Create separate batches for each of those items
 *    - For all the other items, batch together the items that has interdependent specs.
 * Final plan should a map that contains an index a key and list of order items as value
 */

public class DefaultResourceExecutionPlanGenerator {

    private final ResourceSpecificationHelperComponent resourceSpecificationHelper = new ResourceSpecificationHelperComponent();


    /**
     *
     * @param group
     * @param resourceSpecificationPerItem
     *
     * First entry point for the algorithm
     * First step is to identify all the order items that has hardware spec.
     * We create an entry in resourceOrderCreationPlan for each of those items as separate Resource Order must be created.
     * Next as we identify, non-hardware items, we batch the items that has dependent resource specs, together.
     */


    public ResourceExecutionPlan buildExecutionPlan(Group group, Map<String, List<ResourceSpecification>> resourceSpecificationPerItem){
        Map<Integer, List<String>> resourceOrderCreationPlan = new HashMap<>();
        List<String> hardwareItems = new ArrayList<>();
        List<String> nonHardwareItems = new ArrayList<>();

        for (String itemId: group.getOrderItemIds()) {
            List<ResourceSpecification> specs = resourceSpecificationPerItem.get(itemId);
            if (hasHardwareSpec(specs)) {
                hardwareItems.add(itemId);
            } else if (!CollectionUtils.isEmpty(specs)) {
                nonHardwareItems.add(itemId);
            }
        }

        int index = 1;
        for (String itemId: hardwareItems) {
            resourceOrderCreationPlan.put(index, List.of(itemId));
            index++;
        }

        Map<Integer, Set<Integer>> dependsOnBatches = new HashMap<>();

        batchRelatedSpecsTogether(nonHardwareItems, resourceSpecificationPerItem, resourceOrderCreationPlan,
                hardwareItems, dependsOnBatches);

        sortBatchIdsByDependencies(resourceOrderCreationPlan.keySet(), dependsOnBatches);

        return new ResourceExecutionPlan(resourceOrderCreationPlan, dependsOnBatches,null,
                null, null, ResourceExecutionPlan.State.PREPARING);
    }

    /**
     *
     * @param resourceSpecificationList
     * @return
     * This method identifies is an order item has hardware resource spec.
     */
    private boolean hasHardwareSpec(List<ResourceSpecification> resourceSpecificationList){
        if(resourceSpecificationList != null) {
            return resourceSpecificationHelper.hasHardwareSpecification(resourceSpecificationList);
        }else {
            return false;
        }
    }

    /**
     *
     * @param nonHardwareItems
     * @param resourceSpecificationPerItem
     * This is second step of the process
     * This method batches the related items based on resource spec relationships and creates an entry in resourceOrderCreationPlan
     */
    private void batchRelatedSpecsTogether(List<String> nonHardwareItems, Map<String, List<ResourceSpecification>> resourceSpecificationPerItem, Map<Integer, List<String>> resourceOrderCreationPlan, List<String> hardwareItems, Map<Integer, Set<Integer>> dependsOnBatches){

        List<String> relatedOrderItems;
        Set<Integer> dependsOnBatchesSet;
        while(!nonHardwareItems.isEmpty()){
            relatedOrderItems = new ArrayList<>();
            dependsOnBatchesSet = new HashSet<>();
            relatedOrderItems.add(nonHardwareItems.get(0));
            identifyOrderItemsForRelatedSpecs(nonHardwareItems.get(0),resourceSpecificationPerItem,relatedOrderItems, hardwareItems, dependsOnBatchesSet,resourceOrderCreationPlan);
            populateResourceCreationPlan(resourceOrderCreationPlan, relatedOrderItems);
            dependsOnBatches.put(resourceOrderCreationPlan.size()+1, dependsOnBatchesSet);
            removeIdentifiedItems(nonHardwareItems, relatedOrderItems);
        }
    }


    //TODO: refactor
    private static void populateResourceCreationPlan(Map<Integer, List<String>> resourceOrderCreationPlan, List<String> relatedOrderItems) {
        Integer existingBatchId = null;

        for (Map.Entry<Integer, List<String>> entry : resourceOrderCreationPlan.entrySet()) {
            List<String> existingItems = entry.getValue();

            for (String item : relatedOrderItems) {
                if (existingItems.contains(item)) {
                    existingBatchId = entry.getKey();
                    break;
                }
            }

            if (existingBatchId != null) {
                break;
            }
        }

        addOrReplaceRelatedOrderItems(resourceOrderCreationPlan, relatedOrderItems, existingBatchId);
    }

    private static void addOrReplaceRelatedOrderItems(Map<Integer, List<String>> resourceOrderCreationPlan, List<String> relatedOrderItems, Integer existingBatchId) {
        if (existingBatchId != null) {
            List<String> existingItems = resourceOrderCreationPlan.get(existingBatchId);
            if (existingItems.size() < relatedOrderItems.size()) {
                resourceOrderCreationPlan.put(existingBatchId, relatedOrderItems);
            }
        } else {
            resourceOrderCreationPlan.put(resourceOrderCreationPlan.size() + 1, relatedOrderItems);
        }
    }

    /**
     *
     * @param orderItemId
     * @param resourceSpecificationPerItem
     * @param relatedOrderItem
     * This is amn iterative method
     * It starts with an order item. If the order item has resource specification, we loop through each resource specification
     * And for each resource specification, we get the resource spec relationships.
     * We loop through each resource spec and identify if the relationship is with in the order item or outside
     * If it is outside, we identify the order item id it is related to and add it to relatedOrderItem list. Which means we are batching them
     * Then we call the same method to follow the same process for the newly identified item in the batch
     */
    private void identifyOrderItemsForRelatedSpecs(String orderItemId, Map<String, List<ResourceSpecification>> resourceSpecificationPerItem, List<String> relatedOrderItem, List<String> hardwareItems, Set<Integer> dependsOnHardwareBatches,  Map<Integer, List<String>> resourceOrderCreationPlan){
        List<ResourceSpecification> resourceSpecifications = resourceSpecificationPerItem.get(orderItemId);
        if(resourceSpecifications == null || resourceSpecifications.isEmpty()){
            return;
        }
        for (ResourceSpecification spec: resourceSpecifications) {
            List<ResourceSpecRelationship> relationships = spec.getResourceSpecRelationshipList();
            if (relationships == null || relationships.isEmpty()) continue;
            for (ResourceSpecRelationship relationship: relationships) {
                if(isInternalRelation(resourceSpecifications,relationship.getId())){
                    continue;
                }else{
                    String relatedItemId = getRelatedOrderItemId(relationship.getId(),resourceSpecificationPerItem);
                    if(!relatedItemId.isEmpty() && !relatedOrderItem.contains(relatedItemId)){
                        relatedOrderItem.add(relatedItemId);
                        identifyOrderItemsForRelatedSpecs(relatedItemId, resourceSpecificationPerItem, relatedOrderItem,
                                hardwareItems, dependsOnHardwareBatches,resourceOrderCreationPlan);
                    }
                    Integer hwBatchId = getRelatedHardwareBatch(resourceSpecificationPerItem,hardwareItems,relationship.getId(),resourceOrderCreationPlan);
                    if(hwBatchId!=-1) dependsOnHardwareBatches.add(hwBatchId);
                }
            }
        }
    }

    private void removeIdentifiedItems(List<String> nonHardwareItems, List<String> identifiedItems) {
        nonHardwareItems.removeAll(identifiedItems);
    }

    /**
     *
     * @param resourceSpecifications
     * @param specId
     * @return
     *
     * This method helps us understand if the relationship is internal
     */
    private boolean isInternalRelation(List<ResourceSpecification> resourceSpecifications, String specId){
        boolean isInternalRelation = false;
        for (ResourceSpecification spec: resourceSpecifications) {
            if(specId.equals(spec.getId())){
                isInternalRelation = true;
                break;
            }
        }

        return isInternalRelation;
    }


    /**
     *
     * @param relatedSpecId
     * @param resourceSpecificationPerItem
     * @return
     * This method helps us get the order item that the related resource spec belongs to.
     */
    private String getRelatedOrderItemId(String relatedSpecId, Map<String, List<ResourceSpecification>> resourceSpecificationPerItem){
        String relatedItemId = "";
        for(String id:
        resourceSpecificationPerItem.keySet()){
            if(isInternalRelation(resourceSpecificationPerItem.get(id),relatedSpecId)){
                relatedItemId = id;
                break;
            }
        }

        return relatedItemId;
    }

    private Integer getRelatedHardwareBatch(Map<String, List<ResourceSpecification>> resourceSpecificationPerItem, List<String> hardwareItems, String relatedSpecId,  Map<Integer, List<String>> resourceOrderCreationPlan){
        Integer batchId = -1;
        for(String hardwareItem:
        hardwareItems){
            List<ResourceSpecification> specs = resourceSpecificationPerItem.get(hardwareItem);
            for (ResourceSpecification spec:
                 specs) {
                if(relatedSpecId.equals(spec.getId())){
                    batchId = getBatchIdForOrderItem(resourceOrderCreationPlan,hardwareItem);
                    break;
                }
            }
        }

        return batchId;
    }

    private Integer getBatchIdForOrderItem( Map<Integer, List<String>> resourceOrderCreationPlan, String orderItemId){
        for (Map.Entry<Integer, List<String>> entry : resourceOrderCreationPlan.entrySet()) {
            List<String> orderItems = entry.getValue();
            if (orderItems != null && orderItems.contains(orderItemId)) {
                return entry.getKey();
            }
        }

        return -1;
    }


    /**
     * Sorts resource-order batches based on their dependencies BEFORE execution.
     *
     *
     * The goal is:
     *   - Independent batches appear first
     *   - Dependent batches appear later
     *   - The returned order already respects all dependencies
     *
     * Dependency meaning:
     * -------------------
     * dependsOnBatches.get(batchId) = batches that MUST be completed
     * BEFORE this batch can be executed.
     *
     * Example:
     *   batches = {1, 2, 3}
     *   dependsOnBatches = { 3 -> [1, 2] }
     *
     * Result:
     *   sorted = [1, 2, 3]
     *
     * This ordering is then used to build a LinkedHashMap so iteration
     * order is guaranteed and deterministic.
     */
    private List<Integer> sortBatchIdsByDependencies(
            Set<Integer> allBatchIds,
            Map<Integer, Set<Integer>> dependsOnBatches) {

        /*
         * remaining:
         *   Batches that have NOT yet been placed in the final sorted order.
         *   Initially, all batches are remaining.
         */
        Set<Integer> remaining = new LinkedHashSet<>(allBatchIds);

        /*
         * done:
         *   Batches that are already placed in the sorted order.
         *   A batch can be placed only if ALL its dependencies are in this set.
         */
        Set<Integer> done = new HashSet<>();

        /*
         * sorted:
         *   Final sorted list of batchIds.
         *   Order respects all declared dependencies.
         */
        List<Integer> sorted = new ArrayList<>();

        /*
         * We repeatedly identify batches that are "ready":
         *   - all their dependencies are already in 'done'
         * Then we move them to the sorted list.
         *
         * Each loop iteration represents ONE dependency-resolution round.
         */
        while (!remaining.isEmpty()) {

            /*
             * readyNow:
             *   Batches that can be safely placed in the sorted order
             *   during this iteration.
             */
            List<Integer> readyNow = new ArrayList<>();

            for (Integer batchId : remaining) {

                /*
                 * Get the dependency list for this batch.
                 * If a batch has no entry in dependsOnBatches,
                 * it means it has NO dependencies.
                 */
                Set<Integer> dependencies =
                        dependsOnBatches.getOrDefault(batchId, Set.of());

                /*
                 * Check whether all dependencies of this batch
                 * are already processed (i.e., present in 'done').
                 *
                 * We explicitly ignore dependencies that are not
                 * part of the current plan to avoid accidental blocking
                 * due to bad input.
                 */
                boolean allDependenciesDone = true;

                for (Integer dependency : dependencies) {
                    if (allBatchIds.contains(dependency) && !done.contains(dependency)) {
                        allDependenciesDone = false;
                        break;
                    }
                }

                /*
                 * If all dependencies are satisfied,
                 * this batch is ready to be placed.
                 */
                if (allDependenciesDone) {
                    readyNow.add(batchId);
                }
            }

            /*
             * SAFETY CHECK:
             * -------------
             * If no batch is ready in this iteration, it means:
             *   - There is a cyclic dependency (A -> B, B -> A), OR
             *   - dependsOnBatches references invalid batchIds
             *
             * In either case, execution order cannot be resolved safely.
             */
            if (readyNow.isEmpty()) {
                throw new IllegalStateException(
                        "Unable to sort resource batches due to cyclic or invalid dependencies. " +
                                "Dependencies: " + dependsOnBatches
                );
            }

            /*
             * OPTIONAL BUT RECOMMENDED:
             * Sort ready batches to keep execution order deterministic.
             * This helps with debugging, tests, and Temporal history readability.
             */
            Collections.sort(readyNow);

        /*
         * Move all ready batches into the final sorted list,
         * and mark them as completed.
         */
            sorted.addAll(readyNow);
            done.addAll(readyNow);
            remaining.removeAll(readyNow);
        }

        /*
         * At this point:
         *   - All batchIds are sorted
         *   - All dependencies are respected
         *   - Independent batches appear first
         */
        return sorted;
    }

}

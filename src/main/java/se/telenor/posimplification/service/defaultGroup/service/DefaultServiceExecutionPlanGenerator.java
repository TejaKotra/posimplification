package se.telenor.posimplification.service.defaultGroup.service;

import se.telenor.posimplification.domain.model.service.catalog.model.ServiceSpecRelationship;
import se.telenor.posimplification.domain.model.service.catalog.model.ServiceSpecification;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.records.ServiceExecutionPlan;

import java.util.*;


/**
 * Analyze all the Service specs for the entire group
 * batch the specs together such that a Service order will be created for each batch
 * Criteria for batching is:
 *    - Identify all the items that has mobile_device type spec
 *    - Create separate batches for each of those items
 *    - For all the other items, batch together the items that has interdependent specs.
 * Final plan should a map that contains an index a key and list of order items as value
 */

public class DefaultServiceExecutionPlanGenerator {


    /**
     *
     * @param group
     * @param ServiceSpecificationPerItem
     *
     * First entry point for the algorithm
     * For each order item in the group, we batch together the items that has interdependent service specs
     */


    public ServiceExecutionPlan buildExecutionPlan(Group group, Map<String, List<ServiceSpecification>> ServiceSpecificationPerItem){
        List<String> orderItemIds = new ArrayList<>(group.getOrderItemIds());

        Map<Integer, List<String>> ServiceOrderCreationPlan = new HashMap<>();

        Map<String, Set<Integer>> dependsOnResourceOrders = new HashMap<>();

        batchRelatedSpecsTogether(orderItemIds,ServiceSpecificationPerItem,ServiceOrderCreationPlan);

        //sortBatchIdsByDependencies(ServiceOrderCreationPlan.keySet(),dependsOnBatches);

        return new ServiceExecutionPlan(ServiceOrderCreationPlan,null);
    }

    /**
     *
     * @param orderItemIds
     * @param ServiceSpecificationPerItem
     * This is second step of the process
     * This method batches the related items based on Service spec relationships and creates an entry in ServiceOrderCreationPlan
     */
    private void batchRelatedSpecsTogether(List<String> orderItemIds, Map<String, List<ServiceSpecification>> ServiceSpecificationPerItem, Map<Integer, List<String>> ServiceOrderCreationPlan){

        List<String> relatedOrderItems;
        Set<Integer> dependsOnBatchesSet;
        while(!orderItemIds.isEmpty()){
            relatedOrderItems = new ArrayList<>();
            relatedOrderItems.add(orderItemIds.get(0));
            identifyOrderItemsForRelatedSpecs(orderItemIds.get(0),ServiceSpecificationPerItem,relatedOrderItems,ServiceOrderCreationPlan);
            ServiceOrderCreationPlan.put(ServiceOrderCreationPlan.size()+1,relatedOrderItems);
            removeIdentifiedItems(orderItemIds, relatedOrderItems);
        }
    }

    /**
     *
     * @param orderItemId
     * @param ServiceSpecificationPerItem
     * @param relatedOrderItem
     * This is amn iterative method
     * It starts with an order item. If the order item has Service specification, we loop through each Service specification
     * And for each Service specification, we get the Service spec relationships.
     * We loop through each Service spec and identify if the relationship is with in the order item or outside
     * If it is outside, we identify the order item id it is related to and add it to relatedOrderItem list. Which means we are batching them
     * Then we call the same method to follow the same process for the newly identified item in the batch
     */
    private void identifyOrderItemsForRelatedSpecs(String orderItemId, Map<String, List<ServiceSpecification>> ServiceSpecificationPerItem, List<String> relatedOrderItem,  Map<Integer, List<String>> ServiceOrderCreationPlan){
        List<ServiceSpecification> ServiceSpecifications = ServiceSpecificationPerItem.get(orderItemId);
        if(ServiceSpecifications==null || ServiceSpecifications.isEmpty()){
            return;
        }
        for (ServiceSpecification spec:
             ServiceSpecifications) {
            List<ServiceSpecRelationship> relationships = spec.getServiceSpecRelationship();
            if (relationships == null || relationships.isEmpty()) continue;
            for (ServiceSpecRelationship relationship:
                 relationships) {
                if(isInternalRelation(ServiceSpecifications,relationship.getId())){
                    continue;
                }else{
                    String relatedItemId = getRelatedOrderItemId(relationship.getId(),ServiceSpecificationPerItem);
                    if(!relatedItemId.isEmpty() && !relatedOrderItem.contains(relatedItemId)){
                        relatedOrderItem.add(relatedItemId);
                        identifyOrderItemsForRelatedSpecs(relatedItemId,ServiceSpecificationPerItem,relatedOrderItem,ServiceOrderCreationPlan);
                    }
                }
            }
        }

    }

    private void removeIdentifiedItems(List<String> orderItemIds, List<String> identifiedItems) {
        orderItemIds.removeAll(identifiedItems);
    }

    /**
     *
     * @param ServiceSpecifications
     * @param specId
     * @return
     *
     * This method helps us understand if the relationship is internal
     */
    private boolean isInternalRelation(List<ServiceSpecification> ServiceSpecifications, String specId){
        boolean isInternalRelation = false;
        for (ServiceSpecification spec:
             ServiceSpecifications) {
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
     * @param ServiceSpecificationPerItem
     * @return
     * This method helps us get the order item that the related Service spec belongs to.
     */
    private String getRelatedOrderItemId(String relatedSpecId, Map<String, List<ServiceSpecification>> ServiceSpecificationPerItem){
        String relatedItemId = "";
        for(String id:
        ServiceSpecificationPerItem.keySet()){
            if(isInternalRelation(ServiceSpecificationPerItem.get(id),relatedSpecId)){
                relatedItemId = id;
                break;
            }
        }

        return relatedItemId;
    }

    private Integer getBatchIdForOrderItem( Map<Integer, List<String>> ServiceOrderCreationPlan, String orderItemId){
        for (Map.Entry<Integer, List<String>> entry : ServiceOrderCreationPlan.entrySet()) {
            List<String> orderItems = entry.getValue();
            if (orderItems != null && orderItems.contains(orderItemId)) {
                return entry.getKey();
            }
        }

        return -1;
    }

    private void identifyResourceDependencies(Group group, Map<String, List<ServiceSpecification>> serviceSpecificationPerItem){
        Map<Integer, List<String>> dependsOnResourceOrders = new HashMap<>();

        for (String orderItemId:
             serviceSpecificationPerItem.keySet()) {
            
        }
    }

}

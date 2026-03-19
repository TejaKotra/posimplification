package se.telenor.posimplification.service.defaultGroup.resource;

import io.temporal.workflow.Workflow;
import se.telenor.posimplification.domain.model.ProductCatalog.ProductSpecification;
import se.telenor.posimplification.domain.model.ProductCatalog.ResourceSpecificationRef;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;
import se.telenor.posimplification.orchestration.workflow.WorkflowActivityBase;
import se.telenor.posimplification.service.GroupProcessor;
import se.telenor.posimplification.service.OrderStatusStore;
import se.telenor.posimplification.service.client.model.ProductCatalogClientModel;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.records.ResourceExecutionPlan;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.CreateResourceOrderForDefaultGroupReq;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.CreateResourceOrderForDefaultGroupRes;

import java.time.Duration;
import java.util.*;

public class DefaultGroupResourceHandler implements GroupProcessor {
    private final DefaultResourceExecutionPlanGenerator defaultResourceExecutionPlanGenerator;
    private final WorkflowActivityBase activities;
    private static final org.slf4j.Logger log = Workflow.getLogger(DefaultGroupResourceHandler.class);

    public DefaultGroupResourceHandler(WorkflowActivityBase activities) {
        this.activities = activities;
        this.defaultResourceExecutionPlanGenerator = new DefaultResourceExecutionPlanGenerator();
    }

    @Override
    public void processGroup(ProductOrder productOrder, Map<String, OrderItem> itemsById, Group group,
                             OrderStatusStore statusStore) {

        Map<String, List<ResourceSpecification>> resourceSpecificationPerItem = generateExecutionPlan(itemsById, group);
        executeThePlan(group, productOrder, itemsById, resourceSpecificationPerItem);

        //TODO: add check if service needs to be created
        waitForCallback(group);
        log.debug("Completed processing resource orders for groupId: {}", group.getId());
    }

    private static void waitForCallback(Group group) {
        Workflow.await(Duration.ofDays(30), () -> {
            ResourceExecutionPlan plan = group.getResourceExecutionPlan();
            return plan != null && ResourceExecutionPlan.State.COMPLETED.equals(plan.state());
        });
    }

    public Map<String, List<ResourceSpecification>> generateExecutionPlan(Map<String, OrderItem> itemsById, Group group) {
        Map<String, List<ResourceSpecification>> resourceSpecificationPerItem =
                getResourceSpecificationsPerItem(itemsById, group);
        ResourceExecutionPlan resourceExecutionPlan =
                defaultResourceExecutionPlanGenerator.buildExecutionPlan(group, resourceSpecificationPerItem);
        group.setResourceExecutionPlan(resourceExecutionPlan);
        return resourceSpecificationPerItem;
    }

    private void executeThePlan(Group group, ProductOrder productOrder, Map<String, OrderItem> itemsById,
                                Map<String, List<ResourceSpecification>> resourceSpecificationPerItem) {
        Map<String, List<String>> orderItemsToResourceOrderMap = new LinkedHashMap<>();
        Map<String, List<String>> orderItemIdToResourceOrderItemIdMap = new LinkedHashMap<>();
        String resourceOrderId = null;

        Map<Integer, List<String>> batches = group.getResourceExecutionPlan().batches();
        Map<Integer, Set<Integer>> dependsOnBatches = group.getResourceExecutionPlan().dependsOnBatches();
        Set<Integer> failedBatchIds = new HashSet<>();
        for (Integer batchId : batches.keySet()) {

            if (hasDependencyFailure(batchId, dependsOnBatches, failedBatchIds)) {
                continue; // Skip this batch, but keep going for other independent batches
            }

            try {
                CreateResourceOrderForDefaultGroupRes res = activities.defaultResourceOrderHandlerActivity
                        .createResourceOrderForDefaultGroup(new CreateResourceOrderForDefaultGroupReq(group,
                                batchId,
                                itemsById,
                                resourceSpecificationPerItem,
                                productOrder));

                ResourceOrder resourceOrder = res.resourceOrder();

                if (null != resourceOrder) {

                    resourceOrderId = resourceOrder.getId();
                    orderItemsToResourceOrderMap.put(resourceOrder.getId(), batches.get(batchId));
                    orderItemIdToResourceOrderItemIdMap.putAll(res.orderItemsToResourceOrderItemId());
                }
            } catch (Exception e) {
                failedBatchIds.add(batchId);
            }
        }
        ResourceExecutionPlan resourceExecutionPlan =
                new ResourceExecutionPlan(batches, dependsOnBatches, orderItemsToResourceOrderMap,
                        orderItemIdToResourceOrderItemIdMap, resourceOrderId, ResourceExecutionPlan.State.IN_PROGRESS);

        group.setResourceExecutionPlan(resourceExecutionPlan);
    }

    private boolean hasDependencyFailure(Integer batchId, Map<Integer, Set<Integer>> dependsOnBatches,
                                         Set<Integer> failedBatchIds) {

        return dependsOnBatches.getOrDefault(batchId, Set.of()).stream().anyMatch(failedBatchIds::contains);
    }

    private ProductSpecification getProductSpecification(String productSpecificationId) {
        return activities.catalogActivity
                .getProductSpecification(new ProductCatalogClientModel.ProductSpecificationReq(productSpecificationId))
                .productSpecification();
    }

    public Map<String, List<ResourceSpecification>> getResourceSpecificationsPerItem(Map<String, OrderItem> itemsById,
                                                                                     Group group) {
        Map<String, List<ResourceSpecification>> resourceSpecificationPerItem = new HashMap<>();
        for (String orderItemId : group.getOrderItemIds()) {
            try {
                OrderItem orderItem = itemsById.get(orderItemId);
                if (isNotValidOrderItem(orderItem) || null == orderItem.getProduct().getProductSpecification()) {
                    continue;
                }

                String productSpecificationId = itemsById.get(orderItemId).getProduct().getProductSpecification().getId();
                if (productSpecificationId == null) {
                    resourceSpecificationPerItem.put(orderItemId, List.of());
                    continue;
                }

                ProductSpecification productSpecification = getProductSpecification(productSpecificationId);
                if (productSpecification == null) {
                    resourceSpecificationPerItem.put(orderItemId, List.of());
                    continue;
                }
                List<ResourceSpecificationRef> resourceSpecificationRefList = productSpecification.getResourceSpecifications();
                if (resourceSpecificationRefList == null) {
                    resourceSpecificationPerItem.put(orderItemId, List.of());
                    continue;
                }
                List<ResourceSpecification> resourceSpecifications = resourceSpecificationRefList.stream()
                        .map(ResourceSpecificationRef::getId)
                        .map(id -> activities.resourceCatalogActivity
                                .getResourceSpecification(new ResourceCatalogClientModel.ResourceSpecificationGetReq(id))
                                .resourceSpecification())
                        .toList();

                resourceSpecificationPerItem.put(orderItemId, resourceSpecifications);
            } catch (Exception e) {
                log.error("Failed to get resource specifications for orderItemId: {}", orderItemId, e);
            }
        }
        return resourceSpecificationPerItem;
    }

    private static boolean isNotValidOrderItem(OrderItem orderItem) {
        return null == orderItem || null == orderItem.getProduct();
    }
}
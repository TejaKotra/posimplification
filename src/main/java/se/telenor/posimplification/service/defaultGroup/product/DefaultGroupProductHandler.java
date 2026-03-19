package se.telenor.posimplification.service.defaultGroup.product;

import io.temporal.workflow.Workflow;
import se.telenor.posimplification.domain.model.ProductInventory.Product;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;
import se.telenor.posimplification.orchestration.workflow.WorkflowActivityBase;
import se.telenor.posimplification.service.GroupProcessor;
import se.telenor.posimplification.service.OrderStatusStore;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel.ProductCreateReq;
import se.telenor.posimplification.service.client.model.ProductOrderingServiceClientModel;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.PlannedOrderItem;
import se.telenor.posimplification.service.dataObjects.records.ProductOrderStatus;
import se.telenor.posimplification.service.enums.GroupState;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DefaultGroupProductHandler implements GroupProcessor {

    private final DefaultAddProductExecutionPlanGenerator defaultAddProductExecutionPlanGenerator;
    private final WorkflowActivityBase activities;

    enum FailurePolicy {
        CONTINUE,
        ROLLBACK_ALL
    }

    static class Compensation {
        final String orderItemId;
        final String productId;

        Compensation(String orderItemId, String productId) {
            this.orderItemId = orderItemId;
            this.productId = productId;
        }
    }

    public DefaultGroupProductHandler(WorkflowActivityBase activities) {
        this.defaultAddProductExecutionPlanGenerator = new DefaultAddProductExecutionPlanGenerator();
        this.activities = activities;
    }


    @Override
    public void processGroup(ProductOrder productOrder, Map<String, OrderItem> itemsById, Group group,
                             OrderStatusStore statusStore) {
        processAddItems(productOrder, itemsById, group, statusStore);

    }

    private void processAddItems(ProductOrder productOrder, Map<String, OrderItem> itemsById, Group group,
                                 OrderStatusStore statusStore) {

        FailurePolicy policy = FailurePolicy.ROLLBACK_ALL;

        List<PlannedOrderItem> plannedOrderItems =
                defaultAddProductExecutionPlanGenerator.buildExecutionPlan(getAddActionItems(itemsById, group), itemsById);

        for (PlannedOrderItem plannedOrderItem : plannedOrderItems) {

            updatePlannedOrderItemState(group, statusStore, plannedOrderItem);
            patchOrderItemState(productOrder.getId(), plannedOrderItem.getOrderItemId(), StateType.IN_PROGRESS, itemsById);

            try {
                Product product = createProductForOrderItem(productOrder, itemsById, group, plannedOrderItem);
                if (product == null) continue;

                String productId = product.getId();
                updateStatusStore(group, statusStore, plannedOrderItem);

                plannedOrderItem.setProductId(productId);
                updateOrderItemInProductOrder(productOrder, plannedOrderItem, productId);

                patchOrderItemWithProductId(productOrder.getId(), plannedOrderItem.getOrderItemId(), productId, itemsById);
                plannedOrderItem.setState(GroupState.COMPLETED);

            } catch (Exception e) {
                statusStore.addGroupEvent(group.getId(),
                        ProductOrderStatus.StatusEvent.error(Workflow.currentTimeMillis(),
                                "ORDER_ITEM_PRODUCT_CREATION_FAILED", "Product creation for Order item #"
                                        + plannedOrderItem.getOrderItemId() + " failed."),
                        Workflow.currentTimeMillis());
                plannedOrderItem.setState(GroupState.FAILED);
                patchOrderItemState(productOrder.getId(), plannedOrderItem.getOrderItemId(), StateType.FAILED,
                        itemsById);

                if (policy == FailurePolicy.CONTINUE) {
                    // swallow and proceed with next item
                    continue;
                }

                // Stop further work in this scope and fail upward
                // (You can also return a result object instead of throwing)
                throw e;
            }
        }
    }

    private static void updateStatusStore(Group group, OrderStatusStore statusStore, PlannedOrderItem plannedOrderItem) {
        statusStore.addGroupEvent(group.getId(),
                ProductOrderStatus.StatusEvent.info(Workflow.currentTimeMillis(),
                        "ORDER_ITEM_PRODUCT_CREATION", "Product successfully created for Order item #"
                                + plannedOrderItem.getOrderItemId()), Workflow.currentTimeMillis());
    }

    private static void updatePlannedOrderItemState(Group group, OrderStatusStore statusStore, PlannedOrderItem plannedOrderItem) {
        plannedOrderItem.setState(GroupState.READY);
        statusStore.addGroupEvent(group.getId(),
                ProductOrderStatus.StatusEvent.info(Workflow.currentTimeMillis(),
                        "ORDER_ITEM_STATE_CHANGE", "Order item #" + plannedOrderItem.getOrderItemId()
                                + " is in progress"), Workflow.currentTimeMillis());
    }

    private Product createProductForOrderItem(ProductOrder productOrder, Map<String, OrderItem> itemsById, Group group,
                               PlannedOrderItem plannedOrderItem) {

        return activities.inventoryActivity.createProduct(new ProductCreateReq(productOrder,
                        new ArrayList<>(itemsById.keySet()), plannedOrderItem)).product();
    }

    private static List<String> getAddActionItems(Map<String, OrderItem> itemsById, Group group) {
        return group.getOrderItemIds().stream()
                .filter(groupItem -> itemsById.get(groupItem).getAction() == ActionType.ADD)
                .collect(Collectors.toList());
    }

    private static void updateOrderItemInProductOrder(ProductOrder productOrder, PlannedOrderItem plannedOrderItem,
                                                      String productId) {
        productOrder.getOrderItemList().stream()
                .filter(item -> item.getId().equals(plannedOrderItem.getOrderItemId()))
                .findFirst()
                .ifPresent(item -> item.getProduct().setId(productId));
    }

    private void patchOrderItemState(String productOrderId, String orderItemId, StateType newState,
                                     Map<String, OrderItem> itemsById) {
        this.activities.posActivity.patchOrderItemState(new ProductOrderingServiceClientModel
                .OrderItemStateReq(productOrderId, orderItemId, newState));

        itemsById.get(orderItemId).setState(newState);
    }

    private void patchOrderItemWithProductId(String productOrderId, String orderItemId, String productId,
                                             Map<String, OrderItem> itemsById) {

        if (productId != null) {
            OrderItem orderItem = itemsById.get(orderItemId);
            orderItem.getProduct().setId(productId);
            this.activities.posActivity.patchOrderItemWithProductId(
                    new ProductOrderingServiceClientModel.OrderItemReq(productOrderId, orderItem));
        }
    }
}

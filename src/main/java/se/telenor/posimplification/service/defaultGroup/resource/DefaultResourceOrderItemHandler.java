package se.telenor.posimplification.service.defaultGroup.resource;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.components.resourceOrder.ResourceOrderItemBuilder;
import se.telenor.posimplification.domain.model.ProductInventory.Product;
import se.telenor.posimplification.domain.model.ProductInventory.RealizingResource;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItemRelationship;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;
import se.telenor.posimplification.domain.model.ProductOrder.enums.RelationshipType;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrderItem;
import se.telenor.posimplification.integration.client.ProductInventoryClient;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.ResourceOrderItemWithMapRes;

import java.util.*;

@Component
@RequiredArgsConstructor
public class DefaultResourceOrderItemHandler {

    private final ResourceOrderItemBuilder resourceOrderItemBuilder;
    private final ProductInventoryClient productInventoryClient;

    public ResourceOrderItemWithMapRes buildResourceOrderItems(Group group, Integer batchId,
                                                               Map<String, OrderItem> itemsById,
                                                               Map<String, List<ResourceSpecification>> resourceSpecificationPerItem,
                                                               ProductOrder productOrder) {

        List<String> batchItems = group.getResourceExecutionPlan().batches().get(batchId);
        List<ResourceOrderItem> resourceOrderItems = new ArrayList<>();
        Map<String, List<String>> orderItemIdToResourceOrderItemIdMap = new LinkedHashMap<>();

        for (String orderItemId : batchItems) {
            OrderItem orderItem = itemsById.get(orderItemId);
            List<ResourceSpecification> resourceSpecs = resourceSpecificationPerItem.get(orderItemId);

            List<ResourceOrderItem> builtItems = orderItem.getAction() == ActionType.NO_CHANGE
                    ? buildNoChangeResourceOrderItem(orderItem, resourceSpecs)
                    : buildResourceOrderItem(productOrder, orderItem, itemsById, resourceSpecs);

            resourceOrderItems.addAll(builtItems);

            if (shouldPopulateMap(orderItem)) {
                orderItemIdToResourceOrderItemIdMap.put(orderItemId, builtItems.stream()
                        .map(ResourceOrderItem::getId)
                        .toList());
            }
        }

        return new ResourceOrderItemWithMapRes(resourceOrderItems, orderItemIdToResourceOrderItemIdMap);
    }

    private boolean shouldPopulateMap(OrderItem orderItem) {
        return null != orderItem.getProduct() && null != orderItem.getProduct().getId();
    }


    public List<ResourceOrderItem> buildNoChangeResourceOrderItem(OrderItem orderItem,
                                                                  List<ResourceSpecification> resourceSpecs) {

        List<ResourceOrderItem> noChangeResourceOrderItems = new ArrayList<>();

        if (orderItem.getProduct() == null) return List.of();
        Product product = productInventoryClient.getProductFromInventory(orderItem.getProduct().getId()).orElse(null);

        for (ResourceSpecification resourceSpec : resourceSpecs) {

            if (null == product) {
                throw new IllegalStateException("Product with id " + orderItem.getProduct().getId() + " not found in inventory");
            }

            Optional<RealizingResource> optionalRealizingResource =
                    product.getRealizingResourceList().stream().filter((realizingResource)
                            -> resourceSpec.getType().equals(realizingResource.getReferredType())).findFirst();

            if (optionalRealizingResource.isPresent()) {
                RealizingResource realizingResource = optionalRealizingResource.get();
                ResourceOrderItem noChangeResourceOrderItem =
                        resourceOrderItemBuilder.createNoChangeResourceOrderItem(realizingResource);

                noChangeResourceOrderItems.add(noChangeResourceOrderItem);
            }
        }

        return noChangeResourceOrderItems;
    }

    public List<ResourceOrderItem> buildResourceOrderItem(ProductOrder productOrder, OrderItem orderItem,
                                                          Map<String, OrderItem> itemsById,
                                                          List<ResourceSpecification> resourceSpecs) {

        List<ResourceOrderItem> resourceOrderItems = new ArrayList<>();

        for (ResourceSpecification resourceSpec : resourceSpecs) {

            ResourceOrderItem resourceOrderItem =
                    resourceOrderItemBuilder.createResourceOrderItem(productOrder, orderItem, itemsById,
                            fetchParentItem(orderItem, itemsById), resourceSpec, ActionType.ADD);

            resourceOrderItems.add(resourceOrderItem);
        }

        return resourceOrderItems;
    }

    private OrderItem fetchParentItem(OrderItem orderItem, Map<String, OrderItem> itemsById){
        List<OrderItemRelationship> relationships = orderItem.getOrderItemRelationshipList();
        String parentOrderItem = "";
        if(relationships==null || relationships.isEmpty()){
            return orderItem;
        } else if (relationships.size()==1 && relationships.get(0).getType().equals(RelationshipType.BUNDLED_OFFERING)) {
            return orderItem;
        } else {
            for (OrderItemRelationship itemRelationship :
                    orderItem.getOrderItemRelationshipList()) {
                if(itemRelationship.getType().equals(RelationshipType.ADDON_OFFER)){
                    parentOrderItem = itemRelationship.getId();
                }
            }
        }

        if(!parentOrderItem.isEmpty()){
            return itemsById.get(parentOrderItem);
        }

        return null;
    }
}

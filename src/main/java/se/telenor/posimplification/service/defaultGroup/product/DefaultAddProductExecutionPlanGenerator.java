package se.telenor.posimplification.service.defaultGroup.product;

import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItemRelationship;
import se.telenor.posimplification.domain.model.ProductOrder.enums.RelationshipType;
import se.telenor.posimplification.service.dataObjects.PlannedOrderItem;
import se.telenor.posimplification.service.defaultGroup.OrderItemTypePrio;
import se.telenor.posimplification.service.enums.GroupState;

import java.util.*;
import java.util.stream.Collectors;

public class DefaultAddProductExecutionPlanGenerator {

    List<PlannedOrderItem> plannedOrderItems = new ArrayList<>();

    public List<PlannedOrderItem> buildExecutionPlan(List<String> items, Map<String, OrderItem> itemsById) {
        PlannedOrderItem plannedOrderItem;
        for (String item: items
             ) {
            plannedOrderItem = PlannedOrderItem.builder()
                    .orderItemId(item)
                    .orderItemTypePrio(classifyPrio(itemsById.get(item)))
                    .state(GroupState.READY)
                    .build();

            plannedOrderItems.add(plannedOrderItem);
        }

        plannedOrderItems.sort(Comparator.comparingInt(p -> p.getOrderItemTypePrio().getPriority()));

        this.setMainItemId();


        return plannedOrderItems;
    }

    //make acitivity?
    private OrderItemTypePrio classifyPrio(OrderItem orderItem){
        List<OrderItemRelationship> relationships = Optional.ofNullable(orderItem.getOrderItemRelationshipList()).
                                                             orElse(Collections.emptyList());

        Set<RelationshipType> types = relationships.stream()
                .filter(Objects::nonNull)
                .map(OrderItemRelationship::getType)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        boolean hasBundled  = types.contains(RelationshipType.BUNDLED_OFFERING);
        boolean hasAddon    = types.contains(RelationshipType.ADDON_OFFER);
        boolean hasDiscount = types.contains(RelationshipType.DISCOUNTS);
        boolean hasRequires = types.contains(RelationshipType.REQUIRES);

        if(types.isEmpty()){
            return OrderItemTypePrio.MAIN;
        } else if (hasBundled && !hasAddon) {
            return OrderItemTypePrio.BUNDLED_ONLY;
        } else if (hasBundled && hasAddon) {
            return OrderItemTypePrio.BUNDLED_WITH_ADDON;
        } else if (hasAddon && (!hasRequires && !hasDiscount)) {
            return OrderItemTypePrio.ADDON_ONLY;
        }else if(hasAddon && hasRequires || hasDiscount){
            return OrderItemTypePrio.ADDON_WITH_REQUIRES;
        }else return OrderItemTypePrio.OTHER;
    }

    private void setMainItemId(){
        PlannedOrderItem mainItem = plannedOrderItems.get(0);
        String mainItemId = mainItem.getOrderItemTypePrio().equals(OrderItemTypePrio.MAIN)?mainItem.getOrderItemId():"";
        for(PlannedOrderItem plannedOrderItem : plannedOrderItems){
            plannedOrderItem.setMainItemId(mainItemId);
        }

    }

}

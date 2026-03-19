package se.telenor.posimplification.domain.components.productInventory;

import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;
import se.telenor.posimplification.domain.model.ProductInventory.ProductRef;
import se.telenor.posimplification.domain.model.ProductInventory.ProductRelationship;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItemRelationship;
import se.telenor.posimplification.domain.model.ProductOrder.enums.RelationshipType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
public class OrderItemToProductRelationshipMapper {

    public List<ProductRelationship> createProductRelationship(Map<String, OrderItem> itemsById, OrderItem orderItem){
        List<ProductRelationship> productRelationships = new ArrayList<>();
            List<OrderItemRelationship> orderItemRelationships = orderItem.getOrderItemRelationshipList();
            for (OrderItemRelationship orderItemRelationship : orderItemRelationships) {
                OrderItem relatedItem = itemsById.get(orderItemRelationship.getId());

                relatedItem = getProductIdFromMainParentOrderItem(itemsById, relatedItem);
                ProductRef productRef = ProductRef.builder().id(relatedItem.getProduct().getId()).build();
                RelationshipType relationshipType = orderItemRelationship.getType();

                switch (relationshipType) {
                    case ADDON_OFFER -> {
                        String type = "mainProduct";

                        if(relatedItem.getProduct() != null
                                && relatedItem.getProduct().getId() != null
                                && relatedItem.getProduct().getId().contains("co_")) type = "contract";

                        productRelationships.add(ProductRelationship.builder().product(productRef).type(type).build());
                    }

                    case BUNDLED_OFFERING ->
                            log.debug("Bundled offering relationshop ignoring");
                            //productRelationships.add(ProductRelationship.builder().product(productRef).type("BUNDLED_OFFERING").build());
                    case DISCOUNTS, REQUIRES ->
                            productRelationships.stream().filter(
                            relation ->
                                    RelationshipType.REQUIRES.equals(RelationshipType.fromString(relation.getType())))
                            .findFirst()
                            .orElseGet(() -> {
                                ProductRelationship newRelation = ProductRelationship.builder().product(productRef).type("REQUIRES").build();
                                productRelationships.add(newRelation);
                                return newRelation;
                            });
                }

        }
        return productRelationships;

    }

    private static OrderItem getProductIdFromMainParentOrderItem(Map<String, OrderItem> itemsById,
                                                                 OrderItem relatedItem) {

        if (hasNoValidProduct(relatedItem) && CollectionUtils.isEmpty(relatedItem.getOrderItemRelationshipList())) {
            return itemsById.values().stream()
                    .filter(item ->
                            !CollectionUtils.isEmpty(item.getOrderItemRelationshipList())
                                    && item.getOrderItemRelationshipList().size() == 1
                                    && item.getOrderItemRelationshipList().stream().anyMatch(
                                    r -> r.getType() == RelationshipType.BUNDLED_OFFERING
                                            && relatedItem.getId().equals(r.getId())))
                    .findFirst()
                    .orElse(relatedItem);
        }

        return relatedItem;
    }

    private static boolean hasNoValidProduct(OrderItem relatedItem) {
        return null == relatedItem.getProduct() || null == relatedItem.getProduct().getId();
    }
}

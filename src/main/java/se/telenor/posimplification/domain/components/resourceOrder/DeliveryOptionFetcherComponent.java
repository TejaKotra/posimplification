package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItemRelationship;
import se.telenor.posimplification.domain.model.ProductOrder.ProductCharacteristic;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class DeliveryOptionFetcherComponent {

    private static final String DELIVERY_OPTION = "deliveryOption";

    public String getDeliveryOption(OrderItem orderItem, Map<String, OrderItem> itemsById) {
        if (orderItem == null || itemsById == null) {
            return null;
        }

        // 1) First try: get deliveryOption from any related item of THIS item
        Optional<String> fromRelated = getDeliveryOptionFromRelatedItems(orderItem, itemsById);
        if (fromRelated.isPresent()) {
            return fromRelated.get();
        }

        return null;
    }

    private Optional<String> getDeliveryOptionFromRelatedItems(OrderItem orderItem, Map<String, OrderItem> itemsById) {
        List<OrderItemRelationship> relationships = orderItem.getOrderItemRelationshipList();
        if (relationships == null || relationships.isEmpty()) {
            return Optional.empty();
        }

        for (OrderItemRelationship rel : relationships) {
            if (rel == null || rel.getId() == null) {
                continue;
            }

            OrderItem related = itemsById.get(rel.getId());
            if (related == null) {
                continue;
            }

            Optional<String> option = getDeliveryOptionCharacteristicValue(related);
            if (option.isPresent()) {
                return option;
            }
        }

        return Optional.empty();
    }

    private Optional<String> getDeliveryOptionCharacteristicValue(OrderItem orderItem) {
        List<ProductCharacteristic> characteristics = orderItem.getProduct().getProductCharacteristicList();
        if (characteristics == null || characteristics.isEmpty()) {
            return Optional.empty();
        }

        for (ProductCharacteristic c : characteristics) {
            if (c == null) continue;
            if (!DELIVERY_OPTION.equals(c.getName())) continue;

            String value = c.getValue();
            if (value != null) {
                return Optional.of(value);
            }
        }

        return Optional.empty();
    }
}

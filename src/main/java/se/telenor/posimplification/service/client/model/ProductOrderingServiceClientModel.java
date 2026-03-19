package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;

public interface ProductOrderingServiceClientModel {

    record OrderItemReq(String productOrderId, OrderItem orderItem) {}
    record OrderItemRes(String productOrderId, OrderItem orderItem, boolean isGenerated) {}
    record OrderItemStateReq(String productOrderId, String orderItemId, StateType stateType) {}
    record OrderStateReq(String productOrderId, StateType stateType) {}
    record OrderStateRes(Long productOrderId, StateType state) {}
    record ProductOrderReq(String orderId) {}
    record ProductOrderRes(ProductOrder productOrder){}
    record ProductOrderRelationshipReq(String productOrderId, String realizedOrderId, String relationshipType,
                                       String referredType) {}
}

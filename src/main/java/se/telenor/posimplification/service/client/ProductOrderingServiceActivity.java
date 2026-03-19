package se.telenor.posimplification.service.client;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ProductOrderingServiceClientModel.*;

@ActivityInterface
public interface ProductOrderingServiceActivity {

    @ActivityMethod
    OrderStateRes patchOrderState(OrderStateReq orderStateReq);

    @ActivityMethod
    OrderItemRes patchOrderItemState(OrderItemStateReq orderItemStateReq);

    @ActivityMethod
    OrderItemRes patchOrderItemWithProductId(OrderItemReq orderItemReq);

    @ActivityMethod
    ProductOrderRes getProductOrder(ProductOrderReq productOrderReq);

    @ActivityMethod
    ProductOrderRes patchProductOrderExternalRelationship(ProductOrderRelationshipReq productOrderRelationshipReq);


}
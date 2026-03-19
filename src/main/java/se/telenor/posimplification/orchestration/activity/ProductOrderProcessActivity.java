package se.telenor.posimplification.orchestration.activity;

import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;

//@ActivityInterface
public interface ProductOrderProcessActivity {

    //@ActivityMethod
    void processAdd(ProductOrder productOrder);
}

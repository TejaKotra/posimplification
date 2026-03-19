package se.telenor.posimplification.orchestration.activity.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.orchestration.activity.ProductOrderProcessActivity;

public class ProductOrderProcessActivityImpl implements ProductOrderProcessActivity {

    private static final Logger logger = LoggerFactory.getLogger(ProductOrderProcessActivityImpl.class);

    @Override
    public void processAdd(ProductOrder productOrder) {
        logger.info("processing add flow for {}", productOrder.getId());
    }
}

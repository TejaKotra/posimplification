package se.telenor.posimplification.service;

import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.service.dataObjects.Group;

import java.util.Map;

public interface GroupProcessor {
    void processGroup(ProductOrder productOrder, Map<String, OrderItem> itemsById, Group group, OrderStatusStore statusStore);
}

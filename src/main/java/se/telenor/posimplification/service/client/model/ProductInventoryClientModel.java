package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.ProductInventory.Product;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.service.dataObjects.PlannedOrderItem;

import java.util.List;

public interface ProductInventoryClientModel {

    record ProductGetReq(String productId) {}
    record ProductRes(Product product) {}
    record ProductCreateReq(ProductOrder productOrder, List<String> itemIds, PlannedOrderItem plannedOrderItem) {}
    record ProductPatchReq(Product product) {}

}

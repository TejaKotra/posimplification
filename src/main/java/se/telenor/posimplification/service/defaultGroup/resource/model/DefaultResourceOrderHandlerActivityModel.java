package se.telenor.posimplification.service.defaultGroup.resource.model;

import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrderItem;
import se.telenor.posimplification.service.dataObjects.Group;

import java.util.List;
import java.util.Map;

public interface DefaultResourceOrderHandlerActivityModel {

    record CreateResourceOrderForDefaultGroupReq(Group group,
                                                 Integer batchId,
                                                 Map<String, OrderItem> itemsById,
                                                 Map<String, List<ResourceSpecification>> resourceSpecificationPerItem,
                                                 ProductOrder productOrder) {
    }

    record CreateResourceOrderForDefaultGroupRes(ResourceOrder resourceOrder,
                                                 Map<String, List<String>> orderItemsToResourceOrderItemId) {
    }

    record ResourceOrderItemWithMapRes(List<ResourceOrderItem> resourceOrderItemList,
                                                 Map<String, List<String>> orderItemsToResourceOrderItemId) {
    }
}

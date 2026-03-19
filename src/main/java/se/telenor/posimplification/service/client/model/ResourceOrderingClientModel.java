package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;

public interface ResourceOrderingClientModel {

    record ResourceOrderCreateReq(ResourceOrder resourceOrder) {}
    record ResourceOrderCreateRes(ResourceOrder resourceOrder) {}
    record ResourceOrderGetByIdReq(String resourceOrderId) {}
    record ResourceOrderGetByIdRes(ResourceOrder resourceOrder) {}
}

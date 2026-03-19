package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.resource.inventory.Resource;

public interface ResourceInventoryClientModel {

        record ResourceGetReq(String resourceId) {}
        record ResourceGetRes(Resource resource) {}
}

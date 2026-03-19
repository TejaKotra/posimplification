package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.service.inventory.Service;

public interface ServiceInventoryClientModel {

    record ServiceGetReq(String serviceId) {}
    record ServiceGetRes(Service service) {}
}

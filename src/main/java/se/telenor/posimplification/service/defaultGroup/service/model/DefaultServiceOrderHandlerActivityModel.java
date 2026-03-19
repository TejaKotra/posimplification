package se.telenor.posimplification.service.defaultGroup.service.model;

import se.telenor.posimplification.domain.model.service.ordering.ServiceOrder;

public interface DefaultServiceOrderHandlerActivityModel {

    record CreateServiceOrderForDefaultGroupReq(String args) {}
    record CreateServiceOrderForDefaultGroupRes(ServiceOrder serviceOrder) {}
}

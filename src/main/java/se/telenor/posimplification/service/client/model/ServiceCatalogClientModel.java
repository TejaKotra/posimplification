package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.service.catalog.model.ServiceSpecification;

public interface ServiceCatalogClientModel {

     record ServiceSpecificationGetReq(String serviceSpecificationId) {}
     record ServiceSpecificationGetRes(ServiceSpecification serviceSpecification) {}
}

package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;

import java.util.List;

public interface ResourceCatalogClientModel {

    record ResourceSpecificationGetReq(String specificationId) {}
    record ResourceSpecificationGetRes(ResourceSpecification resourceSpecification) {}
    record ResourceSpecificationListReq(String queryKey, String queryValue) {}
    record ResourceSpecificationListRes(List<ResourceSpecification> resourceSpecificationList) {}
}

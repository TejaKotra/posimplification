package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.ProductCatalog.ProductOffering;
import se.telenor.posimplification.domain.model.ProductCatalog.ProductSpecification;

import java.util.List;
import java.util.Set;

public interface ProductCatalogClientModel {

    record ProductOfferingReq(String offeringId) {}
    record ProductOfferingRes(ProductOffering productOffering) {}
    record ProductOfferingsReq(Set<String> offeringIds) {}
    record ProductOfferingsRes(List<ProductOffering> productOfferings) {}
    record ProductSpecificationReq(String specificationId) {}
    record ProductSpecificationRes(ProductSpecification productSpecification) {}
}

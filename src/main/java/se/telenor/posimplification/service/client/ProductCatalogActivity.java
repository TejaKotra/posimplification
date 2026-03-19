package se.telenor.posimplification.service.client;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ProductCatalogClientModel.*;

@ActivityInterface
public interface ProductCatalogActivity {

    @ActivityMethod
    ProductOfferingRes getProductOffering(ProductOfferingReq productOfferingReq);

    @ActivityMethod
    ProductOfferingsRes getProductOfferings(ProductOfferingsReq productOfferingsReq);

    @ActivityMethod
    ProductSpecificationRes getProductSpecification(ProductSpecificationReq productSpecificationReq);

}
package se.telenor.posimplification.service.client;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationGetReq;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationGetRes;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationListReq;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationListRes;

@ActivityInterface
public interface ResourceCatalogActivity {

    @ActivityMethod
    ResourceSpecificationGetRes getResourceSpecification(ResourceSpecificationGetReq resourceSpecificationGetReq);

    @ActivityMethod
    ResourceSpecificationListRes getResourceSpecificationByQueryParam(ResourceSpecificationListReq resourceSpecificationListReq);

}

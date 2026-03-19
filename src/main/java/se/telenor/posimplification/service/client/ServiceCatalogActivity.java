package se.telenor.posimplification.service.client;


import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ServiceCatalogClientModel;

@ActivityInterface
public interface ServiceCatalogActivity {

  @ActivityMethod
  ServiceCatalogClientModel.ServiceSpecificationGetRes getServiceSpecification(ServiceCatalogClientModel.ServiceSpecificationGetReq serviceSpecificationGetReq);
}

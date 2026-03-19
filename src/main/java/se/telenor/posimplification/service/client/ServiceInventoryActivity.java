package se.telenor.posimplification.service.client;


import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ServiceInventoryClientModel;

@ActivityInterface
public interface ServiceInventoryActivity {

  @ActivityMethod
  ServiceInventoryClientModel.ServiceGetRes getService(ServiceInventoryClientModel.ServiceGetReq serviceGetReq);

}

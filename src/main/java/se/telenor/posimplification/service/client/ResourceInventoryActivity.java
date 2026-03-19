package se.telenor.posimplification.service.client;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ResourceInventoryClientModel;

@ActivityInterface
public interface ResourceInventoryActivity {

  @ActivityMethod
  ResourceInventoryClientModel.ResourceGetRes getResource(ResourceInventoryClientModel.ResourceGetReq resourceGetReq);

}

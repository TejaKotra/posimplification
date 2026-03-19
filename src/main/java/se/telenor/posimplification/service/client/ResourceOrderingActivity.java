package se.telenor.posimplification.service.client;


import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ResourceOrderingClientModel;

@ActivityInterface
public interface ResourceOrderingActivity {

  @ActivityMethod
  ResourceOrderingClientModel.ResourceOrderCreateRes createResourceOrder(ResourceOrderingClientModel.ResourceOrderCreateReq resourceOrderCreateReq);

  @ActivityMethod
  ResourceOrderingClientModel.ResourceOrderGetByIdRes getResourceOrderById(ResourceOrderingClientModel.ResourceOrderGetByIdReq resourceOrderGetByIdReq);

}

package se.telenor.posimplification.service.client;


import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.ServiceOrderClientModel.*;

@ActivityInterface
public interface ServiceOrderActivity {

  @ActivityMethod
  ServiceOrderCreateRes createServiceOrder(ServiceOrderCreateReq serviceOrderCreateReq);

  @ActivityMethod
  ServiceOrderGetRes getServiceOrderById(ServiceOrderGetReq serviceOrderGetReq);

  @ActivityMethod
  ServiceOrderCreateFixedRes createServiceOrderForFixed(ServiceOrderCreateFixedReq serviceOrderCreateFixedReq);
}

package se.telenor.posimplification.service.client.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;
import se.telenor.posimplification.integration.client.ResourceOrderingClient;
import se.telenor.posimplification.service.client.ResourceOrderingActivity;
import se.telenor.posimplification.service.client.model.ResourceOrderingClientModel.ResourceOrderCreateReq;
import se.telenor.posimplification.service.client.model.ResourceOrderingClientModel.ResourceOrderCreateRes;
import se.telenor.posimplification.service.client.model.ResourceOrderingClientModel.ResourceOrderGetByIdReq;
import se.telenor.posimplification.service.client.model.ResourceOrderingClientModel.ResourceOrderGetByIdRes;

@Slf4j
@Component
@AllArgsConstructor
public class ResourceOrderingActivityImpl implements ResourceOrderingActivity {

  private final ResourceOrderingClient resourceOrderingClient;

  @Override
  public ResourceOrderCreateRes createResourceOrder(ResourceOrderCreateReq resourceOrderCreateReq) {

    ResourceOrder resourceOrder = resourceOrderCreateReq.resourceOrder();

    if (null == resourceOrder) {
      log.error("ResourceOrder cannot be null");
      throw new IllegalArgumentException("ResourceOrder cannot be null");
    }
    return callResourceInventoryCreate(resourceOrder);
  }

  @Override
  public ResourceOrderGetByIdRes getResourceOrderById(ResourceOrderGetByIdReq resourceOrderGetByIdReq) {
    String resourceOrderId = resourceOrderGetByIdReq.resourceOrderId();

    if (null == resourceOrderId) {
      throw new IllegalArgumentException("ResourceOrderId cannot be null");
    }

    return callGetResourceOrderGetById(resourceOrderId);
  }

  private ResourceOrderCreateRes callResourceInventoryCreate(ResourceOrder requestPayload) {

    log.info("Calling resource ordering inventory to create resource order: [{}]", requestPayload);
    var resourceOrder = resourceOrderingClient.createResourceOrderInResourceInventory(requestPayload).orElseGet(() -> {
      log.warn("Failed to create resource order in resource ordering inventory for resource order: [{}]", requestPayload);
      return null;
    });

    return new ResourceOrderCreateRes(resourceOrder);
  }

  private ResourceOrderGetByIdRes callGetResourceOrderGetById(String resourceOrderId) {

    log.info("Calling resource ordering inventory to get resource order by id: [{}]", resourceOrderId);
    var resourceOrder = resourceOrderingClient.getResourceOrderInInventoryById(resourceOrderId).orElseGet(() -> {
      log.warn("Failed to get resource order in resource ordering inventory for resource order id: [{}]", resourceOrderId);
      return null;
    });
    return new ResourceOrderGetByIdRes(resourceOrder);
  }
}

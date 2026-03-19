package se.telenor.posimplification.service.client.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.service.inventory.Service;
import se.telenor.posimplification.service.client.ServiceInventoryActivity;
import se.telenor.posimplification.service.client.model.ServiceInventoryClientModel;

@Component
public class ServiceInventoryActivityImpl implements ServiceInventoryActivity {

  private final RestTemplate restTemplate;

  private String serviceInventoryEndpointUrl;

  public ServiceInventoryActivityImpl(RestTemplate restTemplate,
                                      @Value("${service.inventory.endpoint.url}") String serviceInventoryEndpointUrl) {
    this.restTemplate = restTemplate;
    this.serviceInventoryEndpointUrl = serviceInventoryEndpointUrl;
  }

  @Override
  public ServiceInventoryClientModel.ServiceGetRes getService(ServiceInventoryClientModel.ServiceGetReq serviceGetReq) {
    String serviceId = serviceGetReq.serviceId();

    if (null == serviceId) {
      throw new IllegalArgumentException("ServiceId cannot be null");
    }

    var requestUri = UriComponentsBuilder.
        fromUriString(serviceInventoryEndpointUrl).path("/" + serviceId).build().toUri();

    RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();

    ResponseEntity<Service> responseEntity = restTemplate
        .exchange(requestEntity, Service.class);

    return new ServiceInventoryClientModel.ServiceGetRes(responseEntity.getBody());
  }
}

package se.telenor.posimplification.service.client.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.resource.inventory.Resource;
import se.telenor.posimplification.service.client.ResourceInventoryActivity;
import se.telenor.posimplification.service.client.model.ResourceInventoryClientModel;

@Component
public class ResourceInventoryActivityImpl implements ResourceInventoryActivity {

  private final RestTemplate restTemplate;
  private final String resourceInventoryAPIUrl;

  public ResourceInventoryActivityImpl(RestTemplate restTemplate, @Value("${service.resource.inventory.endpoint.url}") String resourceInventoryAPIUrl) {
    this.restTemplate = restTemplate;
    this.resourceInventoryAPIUrl = resourceInventoryAPIUrl;
  }

  @Override
  public ResourceInventoryClientModel.ResourceGetRes getResource(ResourceInventoryClientModel.ResourceGetReq resourceGetReq) {
    String id = resourceGetReq.resourceId();

    if (null == id) {
      throw new IllegalArgumentException("ResourceId cannot be null");
    }

    var requestUri = UriComponentsBuilder.fromUriString(resourceInventoryAPIUrl)
        .path("resource/").path(id).build()
        .toUri();

    RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();

    ResponseEntity<Resource> responseEntity = restTemplate.exchange(requestEntity, Resource.class);

    return new ResourceInventoryClientModel.ResourceGetRes(responseEntity.getBody());
  }
}

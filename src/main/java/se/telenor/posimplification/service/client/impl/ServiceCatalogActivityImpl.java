package se.telenor.posimplification.service.client.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.ProductCatalog.ProductSpecification;
import se.telenor.posimplification.domain.model.ProductCatalog.ServiceSpecificationRef;
import se.telenor.posimplification.domain.model.service.catalog.model.ServiceSpecification;
import se.telenor.posimplification.service.client.ServiceCatalogActivity;
import se.telenor.posimplification.service.client.model.ServiceCatalogClientModel;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ServiceCatalogActivityImpl implements ServiceCatalogActivity {

  private final RestTemplate restTemplate;

  private String serviceCatalogSpecificationUrl;

  public ServiceCatalogActivityImpl(RestTemplate restTemplate,
                                    @Value("${service.service.catalog.specification.endpoint.url}") String serviceCatalogSpecificationUrl) {
    this.restTemplate = restTemplate;
    this.serviceCatalogSpecificationUrl = serviceCatalogSpecificationUrl;
  }

  @Override
  public ServiceCatalogClientModel.ServiceSpecificationGetRes getServiceSpecification(
          ServiceCatalogClientModel.ServiceSpecificationGetReq serviceSpecificationGetReq) {
    String serviceSpecificationId = serviceSpecificationGetReq.serviceSpecificationId();

    if (null == serviceSpecificationId) {
      throw new IllegalArgumentException("ServiceSpecificationId cannot be null");
    }

    var requestUri = UriComponentsBuilder.
        fromUriString(serviceCatalogSpecificationUrl).path("/" + serviceSpecificationId).build().toUri();

    RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();

    ResponseEntity<ServiceSpecification> responseEntity = restTemplate
        .exchange(requestEntity, ServiceSpecification.class);

    return new ServiceCatalogClientModel.ServiceSpecificationGetRes(responseEntity.getBody());
  }

  public List<ServiceSpecification> getServiceSpecifications (ProductSpecification productSpecification) {
    return productSpecification.getServiceSpecifications().stream()
            .map(ServiceSpecificationRef::getId)
            .map(id -> this.getServiceSpecification(new ServiceCatalogClientModel.ServiceSpecificationGetReq(id))
                    .serviceSpecification())
            .collect(Collectors.toList());
  }
}




package se.telenor.posimplification.service.client.impl;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.service.client.ResourceCatalogActivity;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationGetReq;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationGetRes;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationListReq;
import se.telenor.posimplification.service.client.model.ResourceCatalogClientModel.ResourceSpecificationListRes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

@Component
public class ResourceCatalogActivityImpl implements ResourceCatalogActivity {

    private final RestTemplate restTemplate;

    private String resourceCatalogSpecificationUrl;

    public ResourceCatalogActivityImpl(RestTemplate restTemplate,
                                       @Value("${service.resource.catalog.specification.endpoint.url}") String resourceCatalogSpecificationUrl) {
        this.restTemplate = restTemplate;
        this.resourceCatalogSpecificationUrl = resourceCatalogSpecificationUrl;
    }

    @Override
    public ResourceSpecificationGetRes getResourceSpecification(ResourceSpecificationGetReq resourceSpecificationGetReq) {
        String resourceSpecificationId = resourceSpecificationGetReq.specificationId();

        if (null == resourceSpecificationId) {
            throw new IllegalArgumentException("ResourceSpecificationId cannot be null");
        }

        var requestUri = UriComponentsBuilder.
                fromUriString(resourceCatalogSpecificationUrl).path("/" + resourceSpecificationId).build().toUri();

        RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();

        ResponseEntity<ResourceSpecification> responseEntity = restTemplate
                .exchange(requestEntity, ResourceSpecification.class);

        return new ResourceSpecificationGetRes(responseEntity.getBody());
    }


    @Override
    public ResourceSpecificationListRes getResourceSpecificationByQueryParam(
            ResourceSpecificationListReq resourceSpecificationListReq) {

        String queryKey = resourceSpecificationListReq.queryKey();
        String queryValue = resourceSpecificationListReq.queryValue();

        if (ObjectUtils.anyNull(queryKey, queryValue)) {
            throw new IllegalArgumentException("QueryKey and QueryValue cannot be null");
        }

        var requestUri = UriComponentsBuilder.fromUriString(resourceCatalogSpecificationUrl)
                .queryParam(queryKey, queryValue)
                .build().toUri();

        RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();

        ResponseEntity<ResourceSpecification[]> responseEntity = restTemplate
                .exchange(requestEntity, ResourceSpecification[].class);
        ResourceSpecification[] responseEntityBody = responseEntity.getBody();
        return new ResourceSpecificationListRes(Optional.ofNullable(responseEntityBody).map(Arrays::asList)
                .orElseGet(ArrayList::new));
    }
}

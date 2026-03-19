package se.telenor.posimplification.service.client.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.ProductCatalog.ProductOffering;
import se.telenor.posimplification.domain.model.ProductCatalog.ProductSpecification;
import se.telenor.posimplification.service.client.ProductCatalogActivity;
import se.telenor.posimplification.service.client.model.ProductCatalogClientModel.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.Set;

@Component
public class ProductCatalogActivityImpl implements ProductCatalogActivity {

    private final RestTemplate restTemplate;
    private final String productCatalogOfferingUrl;
    private final String productCatalogSpecificationUrl;

    public ProductCatalogActivityImpl(RestTemplate restTemplate,
                                      @Value("${service.product.catalog.offering.endpoint.url}") String productCatalogOfferingUrl,
                                      @Value("${service.product.catalog.specification.endpoint.url}") String productCatalogSpecificationUrl) {
        this.restTemplate = restTemplate;
        this.productCatalogOfferingUrl = productCatalogOfferingUrl;
        this.productCatalogSpecificationUrl = productCatalogSpecificationUrl;
    }

    @Override
    public ProductOfferingRes getProductOffering(ProductOfferingReq productOfferingReq) {
        URI requestUri = UriComponentsBuilder.fromUriString(this.productCatalogOfferingUrl)
                .path("/" + productOfferingReq.offeringId()).build().toUri();
        RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();
        ResponseEntity<ProductOffering> response = this.restTemplate.exchange(requestEntity, ProductOffering.class);
        return new ProductOfferingRes(response.getBody());
    }

    @Override
    public ProductOfferingsRes getProductOfferings(ProductOfferingsReq productOfferingsReq) {
        Set<String> offeringIds = productOfferingsReq.offeringIds();
        if (offeringIds.isEmpty()) {
            return new ProductOfferingsRes(new ArrayList<>());
        } else {
            String idListCommaSeparated = String.join(",", offeringIds);
            URI requestUri = UriComponentsBuilder.fromUriString(this.productCatalogOfferingUrl).queryParam("id",
                    new Object[]{idListCommaSeparated}).build().toUri();
            RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();
            ResponseEntity<ProductOffering[]> response = this.restTemplate.exchange(requestEntity, ProductOffering[].class);
            ProductOffering[] productOfferingArray = response.getBody();
            return new ProductOfferingsRes(Optional.ofNullable(productOfferingArray).map(Arrays::asList)
                    .orElseGet(ArrayList::new));
        }
    }

    @Override
    public ProductSpecificationRes getProductSpecification(ProductSpecificationReq productSpecificationReq) {
        URI requestUri = UriComponentsBuilder.fromUriString(this.productCatalogSpecificationUrl).path("/"
                + productSpecificationReq.specificationId()).build().toUri();

        RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();
        ResponseEntity<ProductSpecification> response = this.restTemplate.exchange(requestEntity, ProductSpecification.class);
        return new ProductSpecificationRes(response.getBody());
    }
}
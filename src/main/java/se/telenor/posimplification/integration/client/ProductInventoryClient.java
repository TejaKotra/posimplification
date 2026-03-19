package se.telenor.posimplification.integration.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.ProductInventory.Product;
import se.telenor.posimplification.util.EnumeratedConstants;

import java.net.URI;
import java.util.Optional;

@Component
public class ProductInventoryClient {


    private static final String CONTENT_TYPE = "Content-Type";
    private static final String CONTENT_TYPE_PATCH = "application/merge-patch+json";
    private final RestTemplate restTemplate;
    private final String productInventoryUrl;

    public ProductInventoryClient(RestTemplate restTemplate,
                                  @Value("${service.product.inventory.endpoint.url}") String productInventoryUrl) {
        this.restTemplate = restTemplate;
        this.productInventoryUrl = productInventoryUrl;
    }

    public Optional<Product> getProductFromInventory(String productId) {
        URI requestUri = UriComponentsBuilder.fromUriString(this.productInventoryUrl)
                .path("/" + productId).build().toUri();

        RequestEntity<Void> requestEntity = RequestEntity.get(requestUri)
                .header(EnumeratedConstants.CommonHeaders.X_CLIENT.key(), EnumeratedConstants.CommonHeaders.X_CLIENT.value())
                .header(EnumeratedConstants.CommonHeaders.X_INTERNAL_CLIENT.key(), EnumeratedConstants.CommonHeaders.X_INTERNAL_CLIENT.value())
                .build();

        ResponseEntity<Product> response = this.restTemplate.exchange(requestEntity, Product.class);
        return Optional.ofNullable(response.getBody());
    }

    public Optional<Product> createProduct(Product product) {
        URI requestUri = UriComponentsBuilder.fromUriString(this.productInventoryUrl).build().toUri();
        RequestEntity<Product> requestEntity = RequestEntity.post(requestUri)
                .header(EnumeratedConstants.CommonHeaders.X_CLIENT.key(), EnumeratedConstants.CommonHeaders.X_CLIENT.value())
                .header(EnumeratedConstants.CommonHeaders.X_INTERNAL_CLIENT.key(), EnumeratedConstants.CommonHeaders.X_INTERNAL_CLIENT.value())
                .body(product);

        ResponseEntity<Product> response = this.restTemplate.exchange(requestEntity, Product.class);
        return Optional.ofNullable(response.getBody());
    }

    public Optional<Product> patchProduct(Product product) {
        URI requestUri = UriComponentsBuilder.fromUriString(this.productInventoryUrl).path("/" + product.getId()).build().toUri();
        RequestEntity<?> requestEntity = RequestEntity.patch(requestUri)
                .header(CONTENT_TYPE, CONTENT_TYPE_PATCH)
                .header(EnumeratedConstants.CommonHeaders.X_CLIENT.key(), EnumeratedConstants.CommonHeaders.X_CLIENT.value())
                .header(EnumeratedConstants.CommonHeaders.X_INTERNAL_CLIENT.key(), EnumeratedConstants.CommonHeaders.X_INTERNAL_CLIENT.value())
                .body(product);
        ResponseEntity<Product> response = this.restTemplate.exchange(requestEntity, Product.class);
        return Optional.ofNullable(response.getBody());
    }
}

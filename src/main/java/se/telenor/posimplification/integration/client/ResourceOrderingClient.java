package se.telenor.posimplification.integration.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ResourceOrderingClient {

    private final RestTemplate restTemplate;

    @Value("${service.resource.ordering.endpoint.url}")
    private String resourceOrderingUrl;

    public Optional<ResourceOrder> createResourceOrderInResourceInventory(ResourceOrder resourceOrder) {
        var requestUri = UriComponentsBuilder.fromUriString(resourceOrderingUrl).build().toUri();
        RequestEntity<ResourceOrder> requestEntity = RequestEntity.post(requestUri).body(resourceOrder);

        ResponseEntity<ResourceOrder> responseEntity = restTemplate.exchange(requestEntity, ResourceOrder.class);
        return Optional.ofNullable(responseEntity.getBody());
    }

    public Optional<ResourceOrder> getResourceOrderInInventoryById(String resourceOrderId) {
        var requestUri = UriComponentsBuilder.fromUriString(resourceOrderingUrl).path("/" + resourceOrderId)
                .build().toUri();
        RequestEntity<?> requestEntity = RequestEntity.get(requestUri).build();

        ResponseEntity<ResourceOrder> responseEntity = restTemplate.exchange(requestEntity, ResourceOrder.class);
        return Optional.ofNullable(responseEntity.getBody());
    }
}

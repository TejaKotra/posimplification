package se.telenor.posimplification.service.client.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.service.client.ProductOrderingServiceActivity;
import se.telenor.posimplification.service.client.model.ProductOrderingServiceClientModel.*;
import se.telenor.posimplification.util.EnumeratedConstants.CommonHeaders;

import java.net.URI;

@Slf4j
@Component
public class ProductOrderingServiceActivityImpl implements ProductOrderingServiceActivity {

    private final RestTemplate restTemplate;
    private final String productOrderServiceUrl;
    private final String productOrderServiceUrlV2;

    private static final String ORDER_STATE_PATH = "/orderState";
    private static final String ORDER_ITEM_STATE_PATH = "/orderItemState";
    private static final String ORDER_ITEM_PATH = "/orderItem";
    private static final String EXTERNAL_RELATIONSHIP_PATH = "/externalRelationship";

    public ProductOrderingServiceActivityImpl(RestTemplate restTemplate,
                                              @Value("${service.product.ordering.service.endpoint.url}")
                                            String productOrderServiceUrl,
                                              @Value("${service.product.ordering.service.endpoint.url.v2}")
                                            String productOrderServiceUrlV2) {
        this.restTemplate = restTemplate;
        this.productOrderServiceUrl = productOrderServiceUrl;
        this.productOrderServiceUrlV2 = productOrderServiceUrlV2;
    }
    @Override
    public OrderStateRes patchOrderState(OrderStateReq orderStateReq) {

        try {
            URI requestUri = buildUri(productOrderServiceUrlV2, ORDER_STATE_PATH);
            RequestEntity<OrderStateReq> requestEntity = RequestEntity.patch(requestUri)
                    .header(CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.key(),
                            CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.value())
                    .header(CommonHeaders.X_CLIENT.key(), CommonHeaders.X_CLIENT.value())
                    .header(CommonHeaders.X_INTERNAL_CLIENT.key(), CommonHeaders.X_INTERNAL_CLIENT.value())
                    .body(orderStateReq);

            ResponseEntity<OrderStateRes> responseEntity = restTemplate.exchange(requestEntity, OrderStateRes.class);

            if (!responseEntity.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Failed to patch order state for order: " + orderStateReq.productOrderId());
            }

            log.debug("Successfully patched state for order: {}", orderStateReq.productOrderId());
            return responseEntity.getBody();

        } catch (RestClientException e) {
            log.error("Failed to patch order with id: {}, and state: {}", orderStateReq.productOrderId(),
                    orderStateReq.stateType(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public OrderItemRes patchOrderItemState(OrderItemStateReq orderItemStateReq) {

        try {
            URI requestUri = buildUri(productOrderServiceUrlV2, ORDER_ITEM_STATE_PATH);
            RequestEntity<OrderItemStateReq> requestEntity = RequestEntity.patch(requestUri)
                    .header(CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.key(),
                            CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.value())
                    .header(CommonHeaders.X_CLIENT.key(), CommonHeaders.X_CLIENT.value())
                    .header(CommonHeaders.X_INTERNAL_CLIENT.key(), CommonHeaders.X_INTERNAL_CLIENT.value())
                    .body(orderItemStateReq);

            ResponseEntity<OrderItemRes> responseEntity = restTemplate.exchange(requestEntity, OrderItemRes.class);

            if (!responseEntity.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Failed to patch order item state for order item: " + orderItemStateReq.orderItemId());
            }

            log.debug("Successfully patched state for order item: {}", orderItemStateReq.orderItemId());
            return responseEntity.getBody();

        } catch (RestClientException e) {
            log.error("Failed to patch orderItem with id: {}, and state: {}", orderItemStateReq.orderItemId(),
                    orderItemStateReq.stateType(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public OrderItemRes patchOrderItemWithProductId(OrderItemReq orderItemReq) {

        try {
            URI requestUri = buildUri(productOrderServiceUrlV2, ORDER_ITEM_PATH);
            RequestEntity<OrderItemReq> requestEntity = RequestEntity.patch(requestUri)
                    .header(CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.key(),
                            CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.value())
                    .header(CommonHeaders.X_CLIENT.key(), CommonHeaders.X_CLIENT.value())
                    .header(CommonHeaders.X_INTERNAL_CLIENT.key(), CommonHeaders.X_INTERNAL_CLIENT.value())
                    .body(orderItemReq);

            ResponseEntity<OrderItemRes> responseEntity = restTemplate.exchange(requestEntity, OrderItemRes.class);
            if (!responseEntity.getStatusCode().is2xxSuccessful()) {
                throw new RuntimeException("Failed to patch order Item with productId, orderItemID: " + orderItemReq.orderItem());

            }

            log.debug("Successfully patched order item: {}", orderItemReq.orderItem().getId());
            return responseEntity.getBody();

        } catch (RestClientException e) {
            log.error("Failed to patch orderItem with id: {}", orderItemReq.orderItem().getId(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderRes getProductOrder(ProductOrderReq productOrderReq) {

        if (null == productOrderReq.orderId()) {
            log.error("Order id is required to fetch the order details");
            throw new IllegalArgumentException("Order id cannot be null");
        }
        URI uri = buildUri(productOrderServiceUrl, "/" + productOrderReq.orderId());
        RequestEntity<Void> requestEntity = RequestEntity.get(uri)
                .header(CommonHeaders.X_CLIENT.key(), CommonHeaders.X_CLIENT.value())
                .header(CommonHeaders.X_INTERNAL_CLIENT.key(), CommonHeaders.X_INTERNAL_CLIENT.value())
                .build();

        ResponseEntity<ProductOrder> responseEntity = restTemplate.exchange(requestEntity, ProductOrder.class);

        if (!responseEntity.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Failed to fetch product order: {}" + productOrderReq.orderId());
        }

        return new ProductOrderRes(responseEntity.getBody());
    }

    @Override public ProductOrderRes patchProductOrderExternalRelationship(ProductOrderRelationshipReq productOrderRelationshipReq) {
        URI requestUri = buildUri(productOrderServiceUrlV2, EXTERNAL_RELATIONSHIP_PATH);
        RequestEntity<ProductOrderRelationshipReq> requestEntity = RequestEntity.patch(requestUri)
                .header(CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.key(),
                        CommonHeaders.CONTENT_TYPE_APPLICATION_JSON.value())
                .header(CommonHeaders.X_CLIENT.key(), CommonHeaders.X_CLIENT.value())
                .header(CommonHeaders.X_INTERNAL_CLIENT.key(), CommonHeaders.X_INTERNAL_CLIENT.value())
                .body(productOrderRelationshipReq);

        ResponseEntity<ProductOrder> responseEntity = restTemplate.exchange(requestEntity, ProductOrder.class);

        if (!responseEntity.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Failed to patch external relationship for order: " +
                    productOrderRelationshipReq.productOrderId());
        }

        log.debug("Successfully patched external relationship for order: {}", productOrderRelationshipReq.productOrderId());
        return new ProductOrderRes(responseEntity.getBody());
    }

    private URI buildUri(String url, String path) {
        return UriComponentsBuilder
                .fromUriString(url + path)
                .build()
                .toUri();
    }
}

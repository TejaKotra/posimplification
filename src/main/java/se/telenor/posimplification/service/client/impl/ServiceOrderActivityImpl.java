package se.telenor.posimplification.service.client.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import se.telenor.posimplification.domain.model.service.ordering.ServiceOrder;
import se.telenor.posimplification.domain.model.service.ordering.ServiceOrderIdResponse;
import se.telenor.posimplification.domain.model.service.ordering.ServiceOrderResponseForFixed;
import se.telenor.posimplification.service.client.ServiceOrderActivity;
import se.telenor.posimplification.service.client.model.ServiceOrderClientModel.*;

import java.net.URI;

@Component
@Slf4j
public class ServiceOrderActivityImpl implements ServiceOrderActivity {

  private final RestTemplate restTemplate;

  private String serviceOrderingUrl;

  private String spdServiceOrderingUrl;

  private String spdProc;

  public ServiceOrderActivityImpl(RestTemplate restTemplate,
                                  @Value("${service.service.ordering.endpoint.url}") String serviceOrderingUrl,
                                  @Value("${service.spd.service.ordering.endpoint.url}") String spdServiceOrderingUrl,
                                  @Value("${spd.poc}") String spdProc) {
    this.restTemplate = restTemplate;
    this.serviceOrderingUrl = serviceOrderingUrl;
    this.spdServiceOrderingUrl = spdServiceOrderingUrl;
  }

  @Override
  public ServiceOrderCreateRes createServiceOrder(ServiceOrderCreateReq serviceOrderCreateReq) {
    ServiceOrder serviceOrder = serviceOrderCreateReq.serviceOrder();

    if (null == serviceOrder) {
        throw new IllegalArgumentException("ServiceOrder cannot be null");
    }
    URI requestUri;

    boolean isSPDPocRequest = isSPDPocRequest(serviceOrder);
    log.info("Spd Order to send {} {} {}", serviceOrder, spdProc, isSPDPocRequest);
    if ("true".equals(spdProc) && isSPDPocRequest) {
      log.info("Sending request to: [{}]", spdServiceOrderingUrl);
      requestUri = UriComponentsBuilder.fromUriString(spdServiceOrderingUrl).build().toUri();
    } else {
      log.info("Sending request to: [{}]", serviceOrderingUrl);
      requestUri = UriComponentsBuilder.fromUriString(serviceOrderingUrl).build().toUri();
    }

    RequestEntity<ServiceOrder> requestEntity = RequestEntity.post(requestUri).body(serviceOrder);
    ResponseEntity<ServiceOrderIdResponse> responseEntity = restTemplate.exchange(requestEntity,
        ServiceOrderIdResponse.class);

    return new ServiceOrderCreateRes(responseEntity.getBody());
  }

  private boolean isSPDPocRequest(ServiceOrder serviceOrder) {
    return !serviceOrder.getRelatedPartyList().isEmpty() &&
        serviceOrder.getRelatedPartyList().stream()
            .anyMatch(party -> "2838077".equals(party.getId()) || "3142411".equals(party.getId()));
  }

  @Override
  @Retryable(value = ResourceAccessException.class, maxAttemptsExpression = "${service.rest.retry.attempts}",
      backoff = @Backoff(delayExpression = "${service.rest.retry.backoff.delay}",
          multiplierExpression = "${service.rest.retry.backoff.multiplier}"))
  public ServiceOrderGetRes getServiceOrderById(ServiceOrderGetReq serviceOrderGetReq) {

    String serviceOrderId = serviceOrderGetReq.serviceOrderId();
    if (null == serviceOrderId) {
        throw new IllegalArgumentException("ServiceOrderId cannot be null");
    }

    var requestUri = UriComponentsBuilder.fromUriString(serviceOrderingUrl).path("/" + serviceOrderId)
        .build().toUri();
    RequestEntity<Void> requestEntity = RequestEntity.get(requestUri).build();

    ResponseEntity<ServiceOrder> responseEntity = restTemplate.exchange(requestEntity, ServiceOrder.class);
    return new ServiceOrderGetRes(responseEntity.getBody());
  }

  @Override
  public ServiceOrderCreateFixedRes createServiceOrderForFixed(ServiceOrderCreateFixedReq serviceOrderCreateFixedReq) {
    URI requestUri;

    ServiceOrder serviceOrder = serviceOrderCreateFixedReq.serviceOrder();

    if (null == serviceOrder) {
        throw new IllegalArgumentException("ServiceOrder cannot be null");
    }

    log.info("Sending request to: [{}]", serviceOrderingUrl);
    requestUri = UriComponentsBuilder.fromUriString(serviceOrderingUrl).build().toUri();

    RequestEntity<ServiceOrder> requestEntity = RequestEntity.post(requestUri).body(serviceOrder);
    ResponseEntity<ServiceOrderResponseForFixed> responseEntity = restTemplate.exchange(requestEntity,
            ServiceOrderResponseForFixed.class);

    return new ServiceOrderCreateFixedRes(responseEntity.getBody());
  }

}

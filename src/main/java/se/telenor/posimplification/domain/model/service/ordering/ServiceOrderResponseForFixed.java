package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
public class ServiceOrderResponseForFixed {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("serviceOrderId")
  private String serviceOrderId;

  @JsonProperty("status")
  private String status;

  @JsonProperty("orderItems")
  private List<OrderItem> orderItems;

}

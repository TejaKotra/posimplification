package se.telenor.posimplification.domain.model.ProductOrder.events;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductOrderItemEvent {

  @JsonProperty("orderItemId")
  private String orderItemId;

  @JsonProperty("productOrder")
  private ProductOrder productOrder;
}
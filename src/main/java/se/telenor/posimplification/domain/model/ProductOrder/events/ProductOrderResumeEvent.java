package se.telenor.posimplification.domain.model.ProductOrder.events;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductOrderResumeEvent {

  @JsonProperty("productOrderId")
  private Long productOrderId;

  @JsonProperty("orderItemIds")
  private List<String> orderItemIds;

}
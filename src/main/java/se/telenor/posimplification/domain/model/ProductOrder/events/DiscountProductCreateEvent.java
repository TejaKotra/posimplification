package se.telenor.posimplification.domain.model.ProductOrder.events;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class DiscountProductCreateEvent {

  @JsonProperty("productId")
  private String productId;

  @JsonProperty("productOfferingId")
  private String productOfferingId;

}

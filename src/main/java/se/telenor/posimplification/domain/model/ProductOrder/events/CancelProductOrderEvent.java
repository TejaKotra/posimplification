package se.telenor.posimplification.domain.model.ProductOrder.events;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.CancelProductOrder;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class CancelProductOrderEvent {

  @JsonProperty("cancelProductOrder")
  private CancelProductOrder cancelProductOrder;
}
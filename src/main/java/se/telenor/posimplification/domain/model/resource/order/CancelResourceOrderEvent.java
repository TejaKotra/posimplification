package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class CancelResourceOrderEvent {

  @JsonProperty("cancelResourceOrder")
  private CancelResourceOrder cancelResourceOrder;
}
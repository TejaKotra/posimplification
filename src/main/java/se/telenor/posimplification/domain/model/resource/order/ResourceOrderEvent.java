package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ResourceOrderEvent {

  @JsonProperty("resourceOrder")
  private ResourceOrder resourceOrder;
}
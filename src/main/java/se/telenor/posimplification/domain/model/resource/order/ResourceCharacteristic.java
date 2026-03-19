package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceCharacteristic {

  @JsonProperty("name")
  private String name;

  @JsonProperty("value")
  private Object value;
}

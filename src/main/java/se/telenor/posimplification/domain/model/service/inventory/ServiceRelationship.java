package se.telenor.posimplification.domain.model.service.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceRelationship {

  @JsonProperty("type")
  private String type;

  @JsonProperty("service")
  private ServiceReference serviceReference;
}

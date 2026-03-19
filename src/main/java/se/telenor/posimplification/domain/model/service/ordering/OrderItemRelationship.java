package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderItemRelationship {

  @JsonProperty("@type")
  private String type;

  @JsonProperty("role")
  private String role;

  @JsonProperty("id")
  private String reliesOnId;
}

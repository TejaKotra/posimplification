package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceOrderRelationship {

  @JsonProperty("id")
  private String productOrderId;

  @JsonProperty("relationshipType")
  private String relationshipType;

  @JsonProperty("@referredType")
  private String referredType;

}

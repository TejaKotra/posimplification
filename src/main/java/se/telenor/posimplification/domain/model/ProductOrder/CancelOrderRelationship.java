package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class CancelOrderRelationship {

  @NotBlank
  private String id;

  @NotBlank
  @JsonProperty("@referredType")
  private String referredType;

  @JsonProperty("relationshipType")
  private String relationshipType;
}

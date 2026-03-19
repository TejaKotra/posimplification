package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ExternalOrderItemRelationship {

  private String itemId;
  private String orderId;
  @JsonProperty("@referredType")
  private String referredType;

}

package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PaymentRef {


  private String paymentId;
  private String href;
  private String name;
  @JsonProperty("@type")
  private PaymentType type;
  @JsonProperty("@referredType")
  private String referredType;
  private String tradeInRef;
}

package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PaymentType;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PaymentRef {

  @JsonProperty("paymentId")
  private String id;
  private String href;
  private String name;
  @JsonProperty("@type")
  private PaymentType type;
  @JsonProperty("@referredType")
  private String referredType;
  private String tradeInRef;

}

package se.telenor.posimplification.domain.model.ProductOrder;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.VoucherState;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Voucher {

  @JsonProperty("code")
  private String voucherCode;
  private Boolean isUnique;
  private VoucherState state;
}

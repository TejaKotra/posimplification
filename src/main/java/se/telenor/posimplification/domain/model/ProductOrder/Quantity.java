package se.telenor.posimplification.domain.model.ProductOrder;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Quantity {

  private BigDecimal value;
  private String unit;
}

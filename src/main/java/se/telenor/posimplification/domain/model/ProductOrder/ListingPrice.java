package se.telenor.posimplification.domain.model.ProductOrder;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ListingPrice {

  private String priceType;
  private String unitOfMeasure;
  private Money taxIncludedAmount;
  private Money dutyFreeAmount;
  private BigDecimal taxRate;
  private BigDecimal percentage;
  
}

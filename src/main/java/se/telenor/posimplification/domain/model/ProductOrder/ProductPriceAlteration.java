package se.telenor.posimplification.domain.model.ProductOrder;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductPriceAlteration {

  private String id;
  private ValidFor validFor;
}

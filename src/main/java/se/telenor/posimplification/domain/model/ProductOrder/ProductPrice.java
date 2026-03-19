package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductPrice {

  private String name;

  @Builder.Default
  @JsonProperty("productPriceAlteration")
  private final List<ProductPriceAlteration> productPriceAlterationList = new ArrayList<>();
}

package se.telenor.posimplification.domain.model.ProductCatalog;


import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductOfferingPriceCondition {

  private String id;
  private String name;
  private Long priority;
  private Boolean isVisible;
  private ValidFor validFor;
  private String description;
  private Long applicationDuration;
  private Price price;

}

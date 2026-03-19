package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class BundledProdOfferOption {

  @JsonProperty("numberRelOfferDefault")
  private Long numberRelOfferDefault;

  @JsonProperty("numberRelOfferLowerLimit")
  private Long numberRelOfferLowerLimit;

  @JsonProperty("numberRelOfferUpperLimit")
  private Long numberRelOfferUpperLimit;
}
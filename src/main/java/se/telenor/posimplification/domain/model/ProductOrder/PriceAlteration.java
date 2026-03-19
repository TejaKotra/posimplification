package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PriceAlteration {

  private String id;
  private String name;
  private String description;
  private String priceType;
  private String unitOfMeasure;
  private String recurringChargePeriod;
  private Long applicationDuration;
  private Long priority;
  private Price price;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  private ProductOfferingPrice productOfferingPrice;
  private ValidFor validFor;

}

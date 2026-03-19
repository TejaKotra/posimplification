package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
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
  private String priceCondition;
  private ValidFor validFor;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;

}


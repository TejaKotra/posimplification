package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.ZonedDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class PriceAlteration {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("priceType")
  private String priceType;

  @JsonProperty("unitOfMeasure")
  private String unitOfMeasure;

  @JsonProperty("recurringChargePeriod")
  private String recurringChargePeriod;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("priority")
  private Integer priority;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("lastBilledDate")
  private ZonedDateTime lastBilledDate;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("price")
  private Price price;

}


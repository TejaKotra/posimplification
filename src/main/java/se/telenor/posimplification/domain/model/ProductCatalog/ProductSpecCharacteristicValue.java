package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Value;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductSpecCharacteristicValue {

  @JsonProperty("isDefault")
  private Boolean isDefault;

  @JsonProperty("rangeInterval")
  private String rangeInterval;

  @JsonProperty("regex")
  private String regex;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("unitOfMeasure")
  private String unitOfMeasure;

  @JsonProperty("validFor")
  private ValidFor validFor;

  @JsonProperty("value")
  private Value value;

  @JsonProperty("valueFrom")
  private String valueFrom;

  @JsonProperty("valueTo")
  private String valueTo;

  @JsonProperty("valueType")
  private String valueType;
}

package se.telenor.posimplification.domain.model.resource.catalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceSpecCharacteristicValue {

  @JsonProperty("valueType")
  private String valueType;

  @JsonProperty("isDefault")
  private Boolean isDefault;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("value")
  private String value;

  @JsonProperty("unitOfMeasure")
  private String unitOfMeasure;

  @JsonProperty("valueFrom")
  private Integer valueFrom;

  @JsonProperty("valueTo")
  private Integer valueTo;

  @JsonProperty("regex")
  private String regex;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;
}

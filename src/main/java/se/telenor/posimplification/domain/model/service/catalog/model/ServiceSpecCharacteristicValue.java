package se.telenor.posimplification.domain.model.service.catalog.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceSpecCharacteristicValue {

  @JsonProperty("valueType")
  private String valueType;

  @JsonProperty("isDefault")
  private Boolean isDefault;

  @JsonProperty("value")
  private Object value;

  @JsonProperty("unitOfMeasure")
  private String unitOfMeasure;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("valueFrom")
  private Integer valueFrom;

  @JsonProperty("valueTo")
  private Integer valueTo;

  @JsonProperty("rangeInterval")
  private String rangeInterval;

  @JsonProperty("regex")
  private String regex;
}


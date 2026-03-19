package se.telenor.posimplification.domain.model.service.catalog.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
public class ServiceSpecCharacteristic {

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("valueType")
  private String valueType;

  @JsonProperty("configurable")
  private Boolean configurable;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("minCardinality")
  private Integer minCardinality;

  @JsonProperty("maxCardinality")
  private Integer maxCardinality;

  @JsonProperty("isUnique")
  private Boolean isUnique;

  @JsonProperty("regex")
  private String regex;

  @JsonProperty("extensible")
  private Boolean extensible;

  @Builder.Default
  @JsonProperty("serviceSpecCharacteristicValue")
  private List<ServiceSpecCharacteristicValue> serviceSpecCharacteristicValue = new ArrayList<>();

  @Builder.Default
  @JsonProperty("serviceSpecCharRelationship")
  private List<ServiceSpecCharRelationship> serviceSpecCharRelationship = new ArrayList<>();
}


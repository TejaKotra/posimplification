package se.telenor.posimplification.domain.model.resource.catalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceSpecCharacteristic {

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

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@valueSchemaLocation")
  private String valueSchemaLocation;

  @JsonProperty("minCardinality")
  private String minCardinality;

  @JsonProperty("maxCardinality")
  private String maxCardinality;

  @JsonProperty("isUnique")
  private Boolean isUnique;

  @JsonProperty("regex")
  private String regex;

  @JsonProperty("extensible")
  private Boolean extensible;

  @Builder.Default
  @JsonProperty("resourceSpecCharRelationship")
  private List<ResourceSpecCharRelationship> resourceSpecCharRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("resourceSpecCharacteristicValue")
  private List<ResourceSpecCharacteristicValue> resourceSpecCharacteristicValueList = new ArrayList<>();
}

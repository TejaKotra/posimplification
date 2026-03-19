package se.telenor.posimplification.domain.model.resource.catalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceSpecification {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@baseType")
  private String baseType;

  @JsonProperty("version")
  private String version;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("lastUpdate")
  private ZonedDateTime lastUpdate;

  @JsonProperty("lifecycleStatus")
  private String lifecycleStatus;

  @JsonProperty("category")
  private String category;

  @JsonProperty("isBundle")
  private Boolean isBundle;

  @JsonProperty("targetResourceSchema")
  private TargetResourceSchemaRef targetResourceSchema;

  @Builder.Default
  @JsonProperty("attachment")
  private List<Attachment> attachmentList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("resourceSpecCharacteristic")
  private List<ResourceSpecCharacteristic> resourceSpecCharacteristicList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("feature")
  private List<Feature> featureList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("resourceSpecRelationship")
  private List<ResourceSpecRelationship> resourceSpecRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyList = new ArrayList<>();
}

package se.telenor.posimplification.domain.model.resource.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class LogicalResource {
  @JsonProperty("@baseType")
  private String baseType;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@type")
  private String type;

  @Builder.Default
  @JsonProperty("attachment")
  private List<ResourceAttachmentRef> attachment = new ArrayList<>();

  @JsonProperty("category")
  private String category;

  @Builder.Default
  @JsonProperty("characteristic")
  private List<ResourceCharacteristic> characteristic = new ArrayList<>();

  @JsonProperty("description")
  private String description;

  @JsonProperty("href")
  private String href;

  @JsonProperty("id")
  private String id;

  @JsonProperty("lifecycleState")
  private String lifecycleState;

  @JsonProperty("name")
  private String name;

  @Builder.Default
  @JsonProperty("note")
  private List<Note> note = new ArrayList<>();

  @JsonProperty("place")
  private PlaceRef place;

  @JsonProperty("publicIdentifier")
  private String publicIdentifier;

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedParty = new ArrayList<>();

  @Builder.Default
  @JsonProperty("resourceRelationship")
  private List<ResourceRelationship> resourceRelationship = new ArrayList<>();

  @JsonProperty("resourceSpecification")
  private ResourceSpecificationRef resourceSpecification;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("value")
  private String value;

  @JsonProperty("version")
  private String version;
}


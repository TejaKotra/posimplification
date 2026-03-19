package se.telenor.posimplification.domain.model.service.catalog.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceSpecification {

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
  private LocalDateTime lastUpdate;

  @JsonProperty("lifecycleStatus")
  private String lifecycleStatus;

  @JsonProperty("isBundle")
  private Boolean isBundle;

  @Builder.Default
  @JsonProperty("resourceSpecification")
  private List<ResourceSpecificationRef> resourceSpecification = new ArrayList<>();

  @Builder.Default
  @JsonProperty("attachment")
  private List<Attachment> attachment = new ArrayList<>();

  @Builder.Default
  @JsonProperty("serviceSpecCharacteristic")
  private List<ServiceSpecCharacteristic> serviceSpecCharacteristic = new ArrayList<>();

  @Builder.Default
  @JsonProperty("serviceSpecRelationship")
  private List<ServiceSpecRelationship> serviceSpecRelationship = new ArrayList<>();

  @Builder.Default
  @JsonProperty("serviceSpecCharRelationship")
  private List<ServiceSpecCharRelationship> serviceSpecCharRelationship = new ArrayList<>();

  @JsonProperty("targetServiceSchema")
  private TargetServiceSchemaRef targetServiceSchema;
}


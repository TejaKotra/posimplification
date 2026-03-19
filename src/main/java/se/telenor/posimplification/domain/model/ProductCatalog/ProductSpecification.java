package se.telenor.posimplification.domain.model.ProductCatalog;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductInventory.RelatedParty;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductSpecification {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("brand")
  private String brand;

  @JsonProperty("isBundle")
  private String isBundle;

  @JsonProperty("lastUpdate")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime lastUpdate;

  @JsonProperty("lifecycleStatus")
  private String lifecycleStatus;

  @JsonProperty("productNumber")
  private String productNumber;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("version")
  private String version;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@baseType")
  private String baseType;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("attachment")
  @Builder.Default
  private List<Attachment> attachments = new ArrayList<>();

  @JsonProperty("relatedParty")
  @Builder.Default
  private List<RelatedParty> relatedParties = new ArrayList<>();

  @JsonProperty("bundledProductSpecification")
  @Builder.Default
  private List<BundledProductRef> bundledProductSpecifications = new ArrayList<>();

  @JsonProperty("productSpecificationRelationship")
  @Builder.Default
  private List<SpecificationRelationship> productSpecificationRelationships = new ArrayList<>();

  @JsonProperty("serviceSpecification")
  @Builder.Default
  private List<ServiceSpecificationRef> serviceSpecifications = new ArrayList<>();

  @JsonProperty("resourceSpecification")
  @Builder.Default
  private List<ResourceSpecificationRef> resourceSpecifications = new ArrayList<>();

  @JsonProperty("productSpecCharacteristic")
  @Builder.Default
  private List<ProductSpecCharacteristic> productSpecCharacteristic = new ArrayList<>();
}

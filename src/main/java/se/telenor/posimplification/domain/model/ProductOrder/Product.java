package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Product {

  private String id;
  private String href;
  private String name;
  @Builder.Default
  @JsonProperty("characteristic")
  private List<ProductCharacteristic> productCharacteristicList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("place")
  private List<Place> placeList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyRefList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("productRelationship")
  private List<ProductRelationship> productRelationshipList = new ArrayList<>();
  private ProductSpecificationRef productSpecification;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;
  @JsonProperty("description")
  private String description;
  private String status;

  @Builder.Default
  @JsonProperty("realizingService")
  private List<RealizingService> realizingServicesList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("realizingResource")
  private List<RealizingResource> realizingResourcesList = new ArrayList<>();

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime startDate;

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime contractStartDate;

  @Builder.Default
  @JsonProperty("productPrice")
  private List<ProductPrice> productPriceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("productTerm")
  private List<ProductTerm> productTermList = new ArrayList<>();
}

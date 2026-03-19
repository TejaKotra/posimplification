package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class Product {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("description")
  private String description;

  @JsonProperty("isBundle")
  private Boolean isBundle;

  @JsonProperty("isCustomerVisible")
  private Boolean isCustomerVisible;

  @JsonProperty("name")
  private String name;

  @JsonProperty("productSerialNumber")
  private String productSerialNumber;

  @JsonProperty("startDate")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime startDate;

  @JsonProperty("contractStartDate")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime contractStartDate;

  @JsonProperty("status")
  @Setter
  private ProductStatus status;

  @JsonProperty("terminationDate")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime terminationDate;

  @JsonProperty("activated")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime activated;

  @JsonProperty("@baseType")
  private String baseType;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("billMode")
  private String billMode;

  @JsonProperty("terminationCode")
  private String terminationCode;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @Builder.Default
  @JsonProperty("place")
  private List<Place> placeList = new ArrayList<>();

  @JsonProperty("productOffering")
  private ProductOfferingRef productOffering;

  @JsonProperty("productSpecification")
  private ProductSpecification productSpecification;

  @JsonProperty("payment")
  private List<PaymentRef> payment = new ArrayList<>();

  @Builder.Default
  @JsonProperty("characteristic")
  private List<ProductCharacteristic> productCharacteristicList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("productRelationship")
  private List<ProductRelationship> productRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("billingAccount")
  private List<BillingAccountRef> billingAccountRefList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedParty> relatedPartyList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("realizingResource")
  private List<RealizingResource> realizingResourceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("realizingService")
  private List<RealizingService> realizingServiceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("productPrice")
  private List<ProductPrice> productPriceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("productOrder")
  private List<ProductOrderRef> productOrderRefList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("productTerm")
  private List<ProductTerm> productTermList = new ArrayList<>();
}
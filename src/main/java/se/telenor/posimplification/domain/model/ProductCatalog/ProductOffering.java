package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductOffering {

  @JsonProperty("@baseType")
  private String baseType;

  @JsonProperty("bundledProductOffering")
  @Builder.Default
  private List<BundledProductOffering> bundledProductOfferingList = new ArrayList<>();

  @JsonProperty("category")
  @Builder.Default
  private List<Category> categoryList = new ArrayList<>();

  @JsonProperty("channel")
  private List<Channel> channel;

  @JsonProperty("description")
  private String description;

  @JsonProperty("href")
  private String href;

  @JsonProperty("id")
  private String id;

  @JsonProperty("isBundle")
  private Boolean isBundle;

  @JsonProperty("isSellable")
  private Boolean isSellable;

  @JsonProperty("lifecycleStatus")
  private String lifecycleStatus;

  @JsonProperty("marketSegment")
  @Builder.Default
  private List<MarketSegment> marketSegmentList = new ArrayList<>();

  @JsonProperty("name")
  private String name;

  @JsonProperty("productOfferingPrice")
  @Builder.Default
  private List<ProductOfferingPrice> productOfferingPriceList = new ArrayList<>();

  @JsonProperty("prodSpecCharValueUse")
  @Builder.Default
  private List<ProdSpecCharValueUse> prodSpecCharValueUse = new ArrayList<>();

  @JsonProperty("productSpecification")
  private ProductSpecificationRef productSpecificationRef;

  @JsonProperty("productOfferingTerm")
  @Builder.Default
  private List<ProductOfferingTerm> productOfferingTermList = new ArrayList<>();

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("serviceCandidate")
  private ServiceCandidate serviceCandidate;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("validFor")
  private ValidFor validFor;

  @JsonProperty("version")
  private String version;

}
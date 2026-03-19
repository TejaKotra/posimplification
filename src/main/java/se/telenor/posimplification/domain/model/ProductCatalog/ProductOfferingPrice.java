package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductOfferingPrice {

  @JsonProperty("@baseType")
  private String baseType;

  @JsonProperty("description")
  private String description;

  @JsonProperty("href")
  private String href;

  @JsonProperty("id")
  private String id;

  @JsonProperty("isBundle")
  private Boolean isBundle;

  @JsonProperty("name")
  private String name;

  @JsonProperty("price")
  private Price price;

  @JsonProperty("priceType")
  private String priceType;

  @JsonProperty("prodSpecCharValueUse")
  private ProdSpecCharValueUse prodSpecCharValueUse;

  @JsonProperty("recurringChargePeriod")
  private String recurringChargePeriod;

  @JsonProperty("recurringChargePeriodLength")
  private Long recurringChargePeriodLength;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("unitOfMeasure")
  private String unitOfMeasure;

  @JsonProperty("validFor")
  private ValidFor validFor;

  @JsonProperty("version")
  private String version;

  @JsonProperty("applicationDuration")
  private Long applicationDuration;

  @JsonProperty("productOfferingPriceRelationship")
  private List<ProductOfferingPriceRelationship> productOfferingPriceRelationship;

  @Builder.Default
  @JsonProperty("priceAlteration")
  private List<PriceAlteration> priceAlterationList = new ArrayList<>();

  @Setter
  @JsonProperty("productOfferingPriceCondition")
  private List<ProductOfferingPriceCondition> productOfferingPriceConditionList;
}

package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ProductPrice {
  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("priceType")
  private String priceType;

  @JsonProperty("recurringChargePeriod")
  private String recurringChargePeriod;

  @JsonProperty("unitOfMeasure")
  private String unitOfMeasure;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("price")
  private Price price;

  @JsonProperty("stdPriceId")
  private String stdPriceId;

  @JsonProperty("validFor")
  private ValidFor validFor;

  @Builder.Default
  @JsonProperty("priceAlteration")
  private List<PriceAlteration> priceAlteration = new ArrayList<>();

  @JsonProperty("billingAccount")
  private BillingAccountRef billingAccount;
  
  @JsonProperty("conditionalPrice")
  private ConditionalPrice conditionalPrice;
}
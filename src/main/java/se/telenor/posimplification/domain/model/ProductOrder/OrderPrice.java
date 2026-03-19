package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderPrice {

  private String name;
  private String description;
  private String priceType;
  private String unitOfMeasure;
  private String recurringChargePeriod;
  private Long recurringChargePeriodLength;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;
  private Price price;
  @Builder.Default
  @JsonProperty("priceAlteration")
  private List<PriceAlteration> priceAlterationList = new ArrayList<>();
  private BillingAccountRef billingAccount;
  private ProductOfferingPrice productOfferingPrice;
  private ValidFor validFor;
  private ListingPrice listingPrice;
  private ConditionalOrderPrice conditionalPrice;
}

package se.telenor.posimplification.integration.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.validation.annotation.Validated;
import se.telenor.posimplification.domain.model.ProductOrder.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
@Builder
@Validated
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PostReqOrderItem {

  @NotNull
  private String id;
  @NotNull
  private ActionType action;
  private Long quantity;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  private AppointmentRef appointment;
  @Valid
  private BillingAccountRef billingAccount;
  @Builder.Default
  @JsonProperty("itemPrice")
  private List<@NotNull OrderPrice> itemPriceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("promotion")
  private List<@NotNull Promotion> promotion = new ArrayList<>();
  @Builder.Default
  @JsonProperty("itemTotalPrice")
  private List<@NotNull OrderPrice> itemTotalPriceList = new ArrayList<>();
  private ProductOfferingRef productOffering;
  private Product product;
  @Builder.Default
  @JsonProperty("orderItemRelationship")
  private List<@NotNull OrderItemRelationship> orderItemRelationshipList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("qualification")
  private List<@NotNull QualificationRef> qualificationRefList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("payment")
  private List<@NotNull PaymentRef> paymentRefList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("itemTerm")
  private List<@NotNull OrderTerm> itemTermList = new ArrayList<>();
  @Valid
  @Builder.Default
  @JsonProperty("orderItem")
  private List<@NotNull PostReqOrderItem> orderItemList = new ArrayList<>();

  @JsonProperty("skipProvisioning")
  private boolean skipProvisioning;

  @JsonProperty("terminationCode")
  private String terminationCode;

  @Builder.Default
  @JsonProperty("externalOrderItemRelationship")
  private List<ExternalOrderItemRelationship> externalOrderItemRelationshipList = new ArrayList<>();

  public Optional<ProductOfferingRef> getProductOffering() {
    return Optional.ofNullable(productOffering);
  }

  @JsonIgnore
  public Optional<Product> getOptionalProduct() {
    return Optional.ofNullable(product);
  }
}

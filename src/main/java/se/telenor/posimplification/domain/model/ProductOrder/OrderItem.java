package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderItem {

  private String id;
  private ActionType action;
  private StateType state;
  private String name;
  private Long quantity;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("skipProvisioning")
  private boolean skipProvisioning;

  @JsonProperty("terminationCode")
  private String terminationCode;

  private AppointmentRef appointment;
  private BillingAccountRef billingAccount;
  @Builder.Default
  @JsonProperty("itemPrice")
  private List<OrderPrice> itemPriceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("promotion")
  private List<Promotion> promotions = new ArrayList<>();


  @Builder.Default
  @JsonProperty("itemTotalPrice")
  private List<OrderPrice> itemTotalPriceList = new ArrayList<>();
  private ProductOfferingRef productOffering;
  private Product product;
  @Builder.Default
  @JsonProperty("orderItemRelationship")
  private List<OrderItemRelationship> orderItemRelationshipList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("qualification")
  private List<QualificationRef> qualificationRefList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("payment")
  private List<PaymentRef> paymentRefList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("itemTerm")
  private List<OrderTerm> itemTermList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("orderItem")
  private List<OrderItem> orderItemList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("externalOrderItemRelationship")
  private List<ExternalOrderItemRelationship> externalOrderItemRelationshipList = new ArrayList<>();

}

package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PriorityType;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductOrder {

  private String id;
  private String href;
  private String externalId;
  private PriorityType priority;
  private String description;
  private String category;
  private StateType state;
  @JsonProperty("xTransactionId")
  private String transactionId;

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime orderDate;
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime completionDate;
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime requestedStartDate;
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime requestedCompletionDate;
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime expectedCompletionDate;

  private String notificationContact;

  @JsonProperty("@baseType")
  private String baseType;
  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("note")
  private Note note;
  @Builder.Default
  @JsonProperty("reference")
  private List<Reference> referenceList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyRefList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("payment")
  private List<PaymentRef> paymentRefList = new ArrayList<>();
  private BillingAccountRef billingAccountRef;
  @Builder.Default
  @JsonProperty("orderTotalPrice")
  private List<OrderPrice> orderTotalPriceList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("orderItem")
  private List<OrderItem> orderItemList = new ArrayList<>();
  @Builder.Default
  @JsonProperty("agreement")
  private List<AgreementRef> agreementRefList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("channel")
  private List<RelatedChannel> relatedChannelList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("orderRelationship")
  private List<OrderRelationship> orderRelationshipList = new ArrayList<>();

  @ApiModelProperty(value = "A list of product order error messages")
  @JsonProperty("errorMessage")
  private List<ProductOrderErrorMessage> errorMessage;
}

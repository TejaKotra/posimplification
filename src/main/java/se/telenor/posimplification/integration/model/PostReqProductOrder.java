package se.telenor.posimplification.integration.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.validation.annotation.Validated;
import se.telenor.posimplification.domain.model.ProductOrder.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PriorityType;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@Validated
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PostReqProductOrder {

  private String externalId;
  private PriorityType priority;
  private String description;
  private String category;

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime requestedStartDate;

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime requestedCompletionDate;

  private String notificationContact;

  @JsonProperty("@baseType")
  private String baseType;
  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("note")
  private Note note;

  @NotNull
  @NotEmpty
  @Builder.Default
  @Valid
  @JsonProperty("relatedParty")
  private List<@NotNull RelatedPartyRef> relatedPartyRefList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("agreement")
  private List<@NotNull AgreementRef> agreementRefList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("channel")
  @NotNull
  @NotEmpty
  @Valid
  private List<@NotNull RelatedChannel> relatedChannelList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("payment")
  private List<PaymentRef> paymentRefList = new ArrayList<>();

  @JsonProperty("billingAccount")
  private BillingAccountRef billingAccountRef;

  @Builder.Default
  @JsonProperty("orderTotalPrice")
  private List<OrderPrice> orderTotalPriceList = new ArrayList<>();

  @NotNull
  @NotEmpty
  @Builder.Default
  @Valid
  @JsonProperty("orderItem")
  private List<@NotNull PostReqOrderItem> orderItemList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("orderRelationship")
  private List<@Valid OrderRelationship> orderRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("reference")
  private List<Reference> referenceList = new ArrayList<>();
}

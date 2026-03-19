package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.validation.annotation.Validated;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder(toBuilder = true)
@Validated
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class CancelProductOrder {

  private String id;
  private String href;
  private String cancellationReason;

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime requestedCancellationDate;

  @NotNull
  @Valid
  @JsonProperty("productOrder")
  private ProductOrderRef productOrderRef;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("creationDate")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime creationDate;

  @Builder.Default
  @JsonProperty("orderRelationship")
  private List<CancelOrderRelationship> cancelOrderRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyRefList = new ArrayList<>();

}

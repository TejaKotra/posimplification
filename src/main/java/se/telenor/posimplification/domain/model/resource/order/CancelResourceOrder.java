package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class CancelResourceOrder {

  private String id;
  private String href;
  private String cancellationReason;

  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime requestedCancellationDate;

  @NotNull
  @Valid
  @JsonProperty("resourceOrder")
  private ResourceOrderRef resourceOrderRef;

  private String state;

  @JsonProperty("@type")
  private String type;

  @Builder.Default
  @JsonProperty("orderRelationship")
  private List<CancelResourceOrderRelationship> cancelResourceOrderRelationshipList = new ArrayList<>();

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyRefList = new ArrayList<>();
}

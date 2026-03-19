package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ServiceOrder {

  @JsonProperty("id")
  private long id;

  @JsonProperty("description")
  private String description;

  @JsonProperty("state")
  private StateType state;

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyList = new ArrayList<>();

  @JsonProperty("orderItem")
  private List<ServiceOrderItem> serviceOrderItems;

  @Builder.Default
  @JsonProperty("orderRelationship")
  private List<ServiceOrderRelationship> serviceOrderRelationships = new ArrayList<>();
}

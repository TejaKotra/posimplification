package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;
import se.telenor.posimplification.domain.model.ProductOrder.enums.StateType;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ServiceOrderItem {

  @JsonProperty("id")
  private String id;

  @JsonProperty("action")
  private ActionType action;

  @JsonProperty("state")
  private StateType state;

  @Builder.Default
  @JsonProperty("orderItemRelationship")
  private List<OrderItemRelationship> orderItemRelationship = new ArrayList<>();

  @JsonProperty("service")
  private Service service;
}

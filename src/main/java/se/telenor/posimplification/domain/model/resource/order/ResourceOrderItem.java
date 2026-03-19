package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class ResourceOrderItem {

  @JsonProperty("id")
  private String id;

  @JsonProperty("action")
  private String action;

  @JsonProperty("state")
  private String state;

  @JsonProperty("quantity")
  private Integer quantity;

  @JsonProperty("resource")
  private Resource resource;

  @Builder.Default
  @JsonProperty("orderItemRelationship")
  private List<ResourceOrderItemRelationship> orderItemRelationshipList = new ArrayList<>();

  @JsonProperty("appointment")
  private AppointmentRef appointment;

  @JsonProperty("resourceSpecification")
  private ResourceSpecificationRef resourceSpecification;

  @JsonProperty("requestedDeliveryOption")
  private String requestedDeliveryOption;

  @JsonProperty("terminationCode")
  private String terminationCode;
}

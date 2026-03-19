package se.telenor.posimplification.domain.model.service.ordering;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ServiceOrderRelationshipHolder {
  private OrderItemRelationship orderItemRelationship;
  private ServiceRelationship serviceRelationship;
}

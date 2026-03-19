package se.telenor.posimplification.domain.model.service.ordering;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ServiceOrderingRelationships {

  private List<OrderItemRelationship> orderItemRelationship;
  private List<ServiceRelationship> serviceRelationship;

}


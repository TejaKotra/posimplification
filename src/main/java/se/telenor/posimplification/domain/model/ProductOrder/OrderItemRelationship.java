package se.telenor.posimplification.domain.model.ProductOrder;

import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.RelationshipType;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderItemRelationship {

  private String id;
  private RelationshipType type;


}

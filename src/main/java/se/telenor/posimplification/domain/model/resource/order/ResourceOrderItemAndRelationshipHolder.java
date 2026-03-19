package se.telenor.posimplification.domain.model.resource.order;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceOrderItemAndRelationshipHolder {

  @Builder.Default
  private List<ResourceOrderItem> resourceOrderItemList = new ArrayList<>();
  @Builder.Default
  private List<ResourceOrderItemRelationship> resourceOrderItemRelationshipList = new ArrayList<>();

}

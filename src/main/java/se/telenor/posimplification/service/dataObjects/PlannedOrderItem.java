package se.telenor.posimplification.service.dataObjects;

import lombok.*;
import se.telenor.posimplification.service.defaultGroup.OrderItemTypePrio;
import se.telenor.posimplification.service.enums.GroupState;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlannedOrderItem {
    private String orderItemId;
    private OrderItemTypePrio orderItemTypePrio;
    private GroupState state;
    private String mainItemId;
    private String productId;

}

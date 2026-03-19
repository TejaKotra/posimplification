package se.telenor.posimplification.domain.model.ProductOrder.events;

import lombok.*;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@ToString
public class HardwareItemClaimEvent {

  private Long productOrderId;
  private List<HardwareItemClaimProduct> products;
}

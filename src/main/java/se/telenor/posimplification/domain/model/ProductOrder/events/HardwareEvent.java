package se.telenor.posimplification.domain.model.ProductOrder.events;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@ToString
public class HardwareEvent {
  private HardwareItemClaimEvent hardwareClaim;
}

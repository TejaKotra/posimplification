package se.telenor.posimplification.domain.model.ProductOrder.events;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@ToString
public class HardwareItemClaimProduct {

  private String partyId;
  private String productId;
  private Long claimPeriodDays;
  private String productSpecificationId;
  private String productOfferingId;
}

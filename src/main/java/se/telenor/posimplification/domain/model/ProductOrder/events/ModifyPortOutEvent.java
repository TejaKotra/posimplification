package se.telenor.posimplification.domain.model.ProductOrder.events;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ModifyPortOutEvent {
  private String resourceId;
  private String contractId;
}

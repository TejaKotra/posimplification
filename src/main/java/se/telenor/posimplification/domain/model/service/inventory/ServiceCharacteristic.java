package se.telenor.posimplification.domain.model.service.inventory;

import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceCharacteristic {

  private String name;

  private String valueType;

  private String value;
}

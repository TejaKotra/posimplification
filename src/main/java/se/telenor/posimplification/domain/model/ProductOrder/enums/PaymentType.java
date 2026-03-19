package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum PaymentType {
  UPFRONT(new String[]{"upFront", "UP FRONT", "UP_FRONT"}),
  FINANCE(new String[]{"finance", "FINANCE"}),
  INSTALLMENT(new String[]{"Installment", "INSTALLMENT", "installment"}),
  ;

  private final String[] names;

  PaymentType(String[] names) {
    this.names = names;
  }

  @JsonCreator
  public static PaymentType fromString(String key) {
    for (PaymentType stateType : PaymentType.values()) {
      for (String name : stateType.names) {
        if (name.equalsIgnoreCase(key)) {
          return stateType;
        }
      }
    }
    throw new IllegalArgumentException("Unknown PaymentType: " + key);
  }
}

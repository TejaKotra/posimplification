package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum StateType {
  ACKNOWLEDGED(new String[]{"ACKNOWLEDGED"}),
  IN_PROGRESS(new String[]{"IN_PROGRESS", "INPROGRESS", "IN PROGRESS"}),
  COMPLETED(new String[]{"COMPLETED"}),
  REJECTED(new String[]{"REJECTED"}),
  FAILED(new String[]{"FAILED"}),
  PARTIAL(new String[]{"PARTIAL"}),
  PENDING(new String[]{"PENDING"}),
  CANCELED(new String[]{"CANCELED", "CANCELLED"}),
  ;

  private String[] names;

  public boolean isNotEndState() {
    return this == IN_PROGRESS || this == ACKNOWLEDGED || this == PENDING;
  }

  public boolean isEndState() {
    return !isNotEndState();
  }

  StateType(String[] names) {
    this.names = names;
  }

  @JsonCreator
  public static StateType fromString(String key) {
    for (StateType stateType : StateType.values()) {
      for (String name : stateType.names) {
        if (name.equalsIgnoreCase(key)) {
          return stateType;
        }
      }
    }
    throw new IllegalArgumentException("Unknown StateType: " + key);
  }
}

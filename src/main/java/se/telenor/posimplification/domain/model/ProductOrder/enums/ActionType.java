package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum ActionType {
  ADD(new String[]{"ADD"}),
  NO_CHANGE(new String[]{"NO_CHANGE", "NO-CHANGE", "NOCHANGE", "NO CHANGE"}),
  MODIFY(new String[]{"MODIFY"}),
  DELETE(new String[]{"DELETE"})
  ;

  private String[] names;

  ActionType(String[] names) {
    this.names = names;
  }

  @JsonCreator
  public static ActionType fromString(String key) {
    for (ActionType actionType : ActionType.values()) {
      for (String name : actionType.names) {
        if (name.equalsIgnoreCase(key)) {
          return actionType;
        }
      }
    }
    throw new IllegalArgumentException("Unknown ActionType: " + key);
  }

}

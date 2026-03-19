package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum ServiceOrderStateChangeEventType {
  SERVICE_ORDER_STATE_CHANGE_NOTIFICATION_EVENT("ServiceOrderStateChangeNotificationEvent");
  private final String[] names;

  ServiceOrderStateChangeEventType(String... names) {
    this.names = names;
  }

  @JsonCreator
  public static ServiceOrderStateChangeEventType fromString(String key) {
    for (ServiceOrderStateChangeEventType eventType : ServiceOrderStateChangeEventType.values()) {
      for (String name : eventType.names) {
        if (name.equalsIgnoreCase(key)) {
          return eventType;
        }
      }
    }
    throw new IllegalArgumentException("Unknown ServiceOrderStateChangeEventType: " + key);
  }
}
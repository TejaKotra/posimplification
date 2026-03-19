package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum PartyRole {

  OWNER,
  USER,
  SUPPORT_FIRST_LINE,
  SUPPORT_SECOND_LINE,
  AGENT,
  SALES_AGENT,
  ;

  @JsonCreator
  public static PartyRole fromString(String key) {
    for (PartyRole partyRole : PartyRole.values()) {
      if (partyRole.name().equalsIgnoreCase(key)) {
        return partyRole;
      }
    }
    throw new IllegalArgumentException("Unknown PartyRole: " + key);
  }
}

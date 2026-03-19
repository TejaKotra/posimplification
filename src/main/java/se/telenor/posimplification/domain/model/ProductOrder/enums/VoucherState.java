package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum VoucherState {
  @JsonProperty(Constants.ACTIVE)
  ACTIVE(Constants.ACTIVE),
  @JsonProperty(Constants.LOCKED)
  LOCKED(Constants.LOCKED),
  @JsonProperty(Constants.CONSUMED)
  CONSUMED(Constants.CONSUMED),
  @JsonProperty(Constants.PENDING_ORDER)
  PENDING_ORDER(Constants.PENDING_ORDER),

  ;

  private final String value;

  VoucherState(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  public static VoucherState fromString(String state) {
    for (VoucherState voucherState : VoucherState.values()) {
        if (voucherState.getValue().equalsIgnoreCase(state)) {
          return voucherState;
        }
      }
    throw new IllegalArgumentException("Unknown Voucher state: " + state);
  }

  private static class Constants {
    private static final String ACTIVE = "active";
    private static final String LOCKED = "locked";
    private static final String CONSUMED = "consumed";
    private static final String PENDING_ORDER = "pending_order";

  }
}

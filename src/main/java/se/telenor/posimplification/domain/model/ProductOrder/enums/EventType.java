package se.telenor.posimplification.domain.model.ProductOrder.enums;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum EventType {
  @JsonProperty(Constants.PRODUCT_ORDER_STATE_CHANGE_EVENT)
  PRODUCT_ORDER_STATE_CHANGE_EVENT(Constants.PRODUCT_ORDER_STATE_CHANGE_EVENT),
  @JsonProperty(Constants.PRODUCT_ORDER_CREATE_EVENT)
  PRODUCT_ORDER_CREATE_EVENT(Constants.PRODUCT_ORDER_CREATE_EVENT),
  @JsonProperty(Constants.PRODUCT_ORDER_CANCEL_EVENT)
  PRODUCT_ORDER_CANCEL_EVENT(Constants.PRODUCT_ORDER_CANCEL_EVENT),
  @JsonProperty(Constants.PRODUCT_ORDER_CANCEL_STATE_CHANGE_EVENT)
  PRODUCT_ORDER_CANCEL_STATE_CHANGE_EVENT(Constants.PRODUCT_ORDER_CANCEL_STATE_CHANGE_EVENT),
  @JsonProperty(Constants.PRODUCT_ORDER_ITEM_STATE_UPDATE_EVENT)
  PRODUCT_ORDER_ITEM_STATE_UPDATE_EVENT(Constants.PRODUCT_ORDER_ITEM_STATE_UPDATE_EVENT),
  @JsonProperty(Constants.HARDWARE_ITEM_CLAIM_EVENT)
  HARDWARE_ITEM_CLAIM_EVENT(Constants.HARDWARE_ITEM_CLAIM_EVENT),
  @JsonProperty(Constants.DISCOUNT_PRODUCT_CREATE_EVENT)
  DISCOUNT_PRODUCT_CREATE_EVENT(Constants.DISCOUNT_PRODUCT_CREATE_EVENT),
  @JsonProperty(Constants.PORT_OUT_MODIFICATION_EVENT)
  PORT_OUT_MODIFICATION_EVENT(Constants.PORT_OUT_MODIFICATION_EVENT)
  ;

  private String value;

  EventType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  private static class Constants {

    private static final String PRODUCT_ORDER_STATE_CHANGE_EVENT = "productOrderStateChangeEvent";
    private static final String PRODUCT_ORDER_CREATE_EVENT = "productOrderCreateEvent";
    private static final String PRODUCT_ORDER_CANCEL_EVENT = "productOrderCancelEvent";
    private static final String PRODUCT_ORDER_CANCEL_STATE_CHANGE_EVENT = "productOrderCancelStateChangeEvent";
    private static final String PRODUCT_ORDER_ITEM_STATE_UPDATE_EVENT = "productOrderItemStateUpdateEvent";
    private static final String HARDWARE_ITEM_CLAIM_EVENT = "hardwareItemClaimEvent";
    private static final String DISCOUNT_PRODUCT_CREATE_EVENT = "discountProductCreateEvent";
    private static final String PORT_OUT_MODIFICATION_EVENT = "portOutModificationEvent";
  }
}

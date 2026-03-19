package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ProductStatus {
  @JsonProperty(Constants.CREATED)
  CREATED(Constants.CREATED),
  @JsonProperty(Constants.UNKNOWN)
  UNKNOWN(Constants.UNKNOWN),
  @JsonProperty(Constants.ACTIVE)
  ACTIVE(Constants.ACTIVE),
  @JsonProperty(Constants.PENDING)
  PENDING(Constants.PENDING),
  @JsonProperty(Constants.PENDING_TERMINATE)
  PENDING_TERMINATE(Constants.PENDING_TERMINATE),
  @JsonProperty(Constants.PENDING_ACTIVE)
  PENDING_ACTIVE(Constants.PENDING_ACTIVE),
  @JsonProperty(Constants.TERMINATED)
  TERMINATED(Constants.TERMINATED),
  @JsonProperty(Constants.CANCELLED)
  CANCELLED(Constants.CANCELLED),
  @JsonProperty(Constants.ABORTED)
  ABORTED(Constants.ABORTED),
  @JsonProperty(Constants.SUSPENDED)
  SUSPENDED(Constants.SUSPENDED),
  @JsonProperty(Constants.ONETIME)
  ONETIME(Constants.ONETIME),
  ;

  private final String value;

  ProductStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
  public static ProductStatus fromString(String productStatus) {
    for (ProductStatus status : ProductStatus.values()) {
        if (status.getValue().equalsIgnoreCase(productStatus)) {
          return status;
        }
      }
    throw new IllegalArgumentException("Unknown ProductStatus: " + productStatus);
  }

  private static class Constants {
    private static final String CREATED = "created";
    private static final String ABORTED = "aborted";
    private static final String ACTIVE = "active";
    private static final String TERMINATED = "terminated";
    private static final String SUSPENDED = "suspended";
    private static final String PENDING = "pending";
    private static final String PENDING_ACTIVE = "pending active";
    private static final String PENDING_TERMINATE = "pending terminate";
    private static final String CANCELLED = "cancelled";
    private static final String UNKNOWN = "unknown";
    private static final String ONETIME = "onetime";
  }
}

package se.telenor.posimplification.domain.model.resource.order;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CancelResourceOrderStateConstants {

  public static final String ACKNOWLEDGED = "ACKNOWLEDGED";
  public static final String IN_PROGRESS = "IN_PROGRESS";
  public static final String PENDING = "PENDING";
  public static final String FAILED = "FAILED";
  public static final String REJECTED = "REJECTED";
  public static final String TERMINATED_WITH_ERROR = "TERMINATED_WITH_ERROR";
  public static final String TERMINATED_WITH_ORDER_COMPLETED = "TERMINATED_WITH_ORDER_COMPLETED";
  public static final String DONE = "DONE";

  public static boolean isError(String cancelResourceOrderState) {
    return FAILED.equals(cancelResourceOrderState) || TERMINATED_WITH_ERROR.equals(cancelResourceOrderState)
        || REJECTED.equals(cancelResourceOrderState);
  }
}

package se.telenor.posimplification.constants;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class WorkflowConstants {

  public static final String DEFAULT_TASK_QUEUE = "termination-handler-tasks";
  public static final String PRODUCT_TASK_QUEUE = "ProductPersistWorkflow";
  public static final String PRODUCT_TERMINATION_TASK_QUEUE = "ProductTerminationSchedulerWorkflow";
  public static final String DATA_SYNC_TASK_QUEUE = "DataSyncSchedulerWorkflow";
  public static final String POSTFIX_WORKFLOW_ID_PRODUCT_PROCESS = "_PROCESS";
  public static final String POSTFIX_WORKFLOW_ID_PRODUCT_TERMINATION = "_TERMINATION";
  public static final String POSTFIX_WORKFLOW_ID_CHURN_NOTIFICATION = "_CHURN_NOTIFICATION";
  public static final String POSTFIX_WORKFLOW_ID_ADDON_TERMINATION = "_PO_ID_TERMINATION_ADDON";
  public static final String POSTFIX_WORKFLOW_ID_CONTRACT_TERMINATION = "_CONTRACT_TERMINATION_ID_NON_ADDON";
  public static final String PREFIX_WORKFLOW_ID_ON_DEMAND_PRODUCT_TERMINATION = "ON_DEMAND_PRODUCT_TERMINATION-";
  public static final String PREFIX_WORKFLOW_ID_ON_DEMAND_DATA_SYNC = "ON_DEMAND_DATA_SYNC-";
  public static final String PRODUCT_ORDER_COMPLETED_EVENT_SIGNAL = "signalProductOrderCompleteEvent";
  public static final String PRODUCT_ORDER_FAILED_EVENT_SIGNAL = "signalProductOrderFailedEvent";
  public static final String PRODUCT_ORDER_PARTIAL_EVENT_SIGNAL = "signalProductOrderPartialEvent";
  public static final String PRODUCT_ORDER_CANCELED_EVENT_SIGNAL = "signalProductOrderCanceledEvent";
  public static final String APPLICATION_NAME = "termination-handler";

  @Getter
  public enum WorkFlowErrorType {
    TERMINATION_DATE_NOT_FOUND("Cannot generate termination date from the product"),
    PRODUCT_PRICES_NOT_FOUND("Product prices does not exist for the product"),
    PRODUCT_OFFERING_ID_MISMATCH("Product offering id mismatch"),
    PRODUCT_OFFERING_REF_NOT_FOUND("Product offering not found for given product"),
    PRODUCT_ORDER_RESUMPTION_FAILURE("Product order resumption failure"),
    PRODUCT_ORDER_FAILED_EVENT_RECEIVED("Product order failed event received");

    private final String message;

    WorkFlowErrorType(final String message) {
      this.message = message;
    }

    public static Optional<WorkFlowErrorType> fromName(final String name) {
      return Optional.ofNullable(name)
          .flatMap(n -> Arrays.stream(values())
              .filter(errorType -> errorType.name().equalsIgnoreCase(n))
              .findFirst());
    }
  }

}

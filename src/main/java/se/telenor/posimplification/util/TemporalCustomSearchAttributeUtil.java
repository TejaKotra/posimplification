package se.telenor.posimplification.util;

import io.temporal.common.SearchAttributeKey;
import io.temporal.workflow.Workflow;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import static se.telenor.posimplification.constants.WorkflowConstants.APPLICATION_NAME;

@Slf4j
@UtilityClass
public class TemporalCustomSearchAttributeUtil {

  public static final String TRACE_ID = "TraceId";
  public static final String PRODUCT_ID = "ProductId";
  public static final String CONTRACT_ID = "ContractId";
  public static final String APPLICATION_NAME_ATTRIBUTE = "ApplicationName";

  public static void updateCustomSearchAttribute(String searchAttribute, String value) {

    if (StringUtils.isBlank(searchAttribute) || StringUtils.isBlank(value)) {
      log.warn("Search attribute name or value cannot be null to populate the search attribute.");
      return;
    }

    log.info("Adding the search attribute: {} to the workflow with value: {}", searchAttribute, value);
    SearchAttributeKey<String> searchAttributeKey = SearchAttributeKey.forText(searchAttribute);
    Workflow.upsertTypedSearchAttributes(searchAttributeKey.valueSet(value));
  }

  public static void updateTraceIdSearchAttribute(String traceId) {
    updateCustomSearchAttribute(TRACE_ID, traceId);
  }

  public static void updateProductIdSearchAttribute(String productId) {
    updateCustomSearchAttribute(PRODUCT_ID, productId);
  }

  public static void updateApplicationNameSearchAttribute() {
    updateCustomSearchAttribute(APPLICATION_NAME_ATTRIBUTE, APPLICATION_NAME);
  }

  public static void updateContractIdSearchAttribute(String contractId) {
    updateCustomSearchAttribute(CONTRACT_ID, contractId);
  }

  public static void initializeMainSearchAttributes(String productId, String traceId) {
    updateApplicationNameSearchAttribute();
    updateTraceIdSearchAttribute(traceId);
    updateProductIdSearchAttribute(productId);
  }
}
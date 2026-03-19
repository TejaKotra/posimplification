package se.telenor.posimplification.util;

import lombok.experimental.UtilityClass;
import org.springframework.util.CollectionUtils;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;

@UtilityClass
public class ResourceOrderWorkflowUtil {
    public static final String PRODUCT_ORDER_PREFIX = "PO-%s";
    private static final String COMPLETED_STATE = "COMPLETED";

    public static String getWorkflowIdFromResourceOrder(ResourceOrder resourceOrder) {

        var productOrderId = resourceOrder.getOrderRelationshipList().get(0).getId();
        return getWorkflowId(productOrderId);
    }

    public static String getWorkflowId(String productOrderId) {
        if (null == productOrderId) {
            throw new IllegalArgumentException("productOrderId is null");
        }
        return String.format(PRODUCT_ORDER_PREFIX, productOrderId);
    }

    public static boolean isNotCompleted(ResourceOrder resourceOrder) {
        return !COMPLETED_STATE.equalsIgnoreCase(resourceOrder.getState());
    }

    public static boolean isInvalidResourceOrder(ResourceOrder resourceOrder) {
        return null == resourceOrder || null == resourceOrder.getId()
                || CollectionUtils.isEmpty(resourceOrder.getOrderRelationshipList());
    }
}

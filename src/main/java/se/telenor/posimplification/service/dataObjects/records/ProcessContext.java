package se.telenor.posimplification.service.dataObjects.records;

import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;
import se.telenor.posimplification.service.dataObjects.Group;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public record ProcessContext(
    ZonedDateTime workflowNow,
    ProductOrder productOrder,
    Map<String, OrderItem> itemsById,
    Map<Integer, Group> groupsById
) {
    public static ProcessContext from(
            ProductOrder productOrder,
            long workflowNowMillis
    ) {
        ZonedDateTime workflowNow =
            ZonedDateTime.ofInstant(
                Instant.ofEpochMilli(workflowNowMillis),
                OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID
            );

        Map<String, OrderItem> itemsById = new LinkedHashMap<>();
        if (productOrder.getOrderItemList() != null) {
            productOrder.getOrderItemList()
                .forEach(item -> itemsById.put(item.getId(), item));
        }

        return new ProcessContext(
            workflowNow,
            productOrder,
            Map.copyOf(itemsById),
            Map.of()
        );
    }

    public static ProcessContext from(
            ProductOrder productOrder,
            ZonedDateTime workflowNow,
            Map<Integer, Group> newGroups
    ) {

        Map<String, OrderItem> itemsById = new LinkedHashMap<>();
        if (productOrder.getOrderItemList() != null) {
            productOrder.getOrderItemList()
                    .forEach(item -> itemsById.put(item.getId(), item));
        }

        return new ProcessContext(
                workflowNow,
                productOrder,
                Map.copyOf(itemsById),
                Map.copyOf(newGroups)
        );
    }

    /**
     * "Updater" helpers (records are immutable)
     */
    public ProcessContext withGroups(Map<Integer, Group> newGroups) {
        return new ProcessContext(
            workflowNow,
            productOrder,
            itemsById,
            Map.copyOf(newGroups)
        );
    }

    public ProcessContext withProductOrder(ProductOrder newOrder) {
        return new ProcessContext(
            workflowNow,
            newOrder,
            itemsById,
            groupsById
        );
    }
}

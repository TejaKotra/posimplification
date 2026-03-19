package se.telenor.posimplification.service.dataObjects;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class ProcessContextDataModel {

    private ZonedDateTime workflowNow;

    private ProductOrder productOrder;
    private Map<String, OrderItem> itemsById;
    private Map<Integer, Group> groupsById;

    public ProcessContextDataModel(ProductOrder productOrder, long workflowNowMillis){

        this.workflowNow = ZonedDateTime.ofInstant(Instant.ofEpochMilli(workflowNowMillis), OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID);

        this.productOrder = productOrder;

        itemsById = new LinkedHashMap<>();
        if (productOrder.getOrderItemList() != null) {
            productOrder.getOrderItemList().forEach(orderItem -> itemsById.put(orderItem.getId(), orderItem));
        }
    }

    public ZonedDateTime getWorkflowNow() {
        return workflowNow;
    }

    public ProductOrder getProductOrder() {
        return productOrder;
    }

    public void setProductOrder(ProductOrder productOrder) {
        this.productOrder = productOrder;
    }

    public Map<String, OrderItem> getItemsById() {
        return itemsById;
    }

    public void setItemsById(Map<String, OrderItem> itemsById) {
        this.itemsById = itemsById;
    }

    public Map<Integer, Group> getGroupsById() {
        return groupsById;
    }

    public void setGroupsById(Map<Integer, Group> groupsById) {
        this.groupsById = groupsById;
    }
}

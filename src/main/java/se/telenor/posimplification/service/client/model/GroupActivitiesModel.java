package se.telenor.posimplification.service.client.model;

import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.service.dataObjects.Group;

import java.util.Map;

public interface GroupActivitiesModel {
    record GroupingStrategyReq(Map<String, OrderItem> itemsById) {}
    record GroupingStrategyRes(Map<Integer, Group> groupsById) {}
}

package se.telenor.posimplification.service;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItemRelationship;
import se.telenor.posimplification.domain.model.ProductOrder.enums.RelationshipType;
import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.enums.GroupStage;
import se.telenor.posimplification.service.enums.GroupState;
import se.telenor.posimplification.service.enums.GroupType;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class GroupStrategyBuilder {

    // -----------------------------------------------------------
    // Relationship classification
    // -----------------------------------------------------------

    private static final Set<RelationshipType> HIGH_LEVEL_RELATIONS =
            EnumSet.of(
                    RelationshipType.REPLACE,
                    RelationshipType.OFFER_CHANGE,
                    RelationshipType.PORTFOLIO_CHANGE,
                    RelationshipType.TELENOR_CHANGE,
                    RelationshipType.UPGRADES,
                    RelationshipType.DOWNGRADES
            );

    private static final Set<RelationshipType> LOW_LEVEL_RELATIONS =
            EnumSet.of(
                    RelationshipType.ADDON_OFFER,
                    RelationshipType.BUNDLED_OFFERING,
                    RelationshipType.REQUIRES,
                    RelationshipType.DISCOUNTS,
                    RelationshipType.CONTRACT
            );

    private static final Set<RelationshipType> CONJUNCTION_RELATIONS =
            EnumSet.of(
                    RelationshipType.FAMILY_MASTER,
                    RelationshipType.UPGRADES,
                    RelationshipType.DOWNGRADES
            );


    Map<Integer, Group> groups = new LinkedHashMap<>();

    // -----------------------------------------------------------
    // Entry point
    // -----------------------------------------------------------

    /**
     * Creates grouping strategy for the given product order.
     * 1. Identify high-level order items (UPGRADE, DOWNGRADE, REPLACE, OFFER_CHANGE, etc.)
     * 2. For each high level order item, build a group with associated low-level items
     * 3. Handle remaining items: standalone + conjunction-based and create DEFAULT group for each of them
     */
    public Map<Integer, Group> createGroupStrategy(Map<String, OrderItem> itemsById) {

        List<OrderItem> highLevelOrderItems = extractHighLevelOrderItems(itemsById);

        buildGroupsForHighLevelOrderItems(itemsById, highLevelOrderItems);

        handleRemainingItems(itemsById);

        return groups;

    }

    // -----------------------------------------------------------
    // Step 1: High-level Order Items
    // -----------------------------------------------------------

    /**
     * Finds high-level order items that has one of the high-level relationship types.
     *
     * Assumption:
     * - an order item will have only one of the HIGH_LEVEL_RELATIONS at a time.
     */
    private List<OrderItem> extractHighLevelOrderItems(Map<String, OrderItem> itemsById) {
        List<OrderItem> orderItems = new ArrayList<>();

        List<String> sortedIds = new ArrayList<>(itemsById.keySet());
        Collections.sort(sortedIds);

        for (String itemId : sortedIds) {
            OrderItem orderItem = itemsById.get(itemId);
            for (OrderItemRelationship relation : safeRelationships(orderItem)) {
                RelationshipType type = relation.getType();
                if (type != null && HIGH_LEVEL_RELATIONS.contains(type)) {
                    orderItems.add(orderItem);
                }
            }
        }

        return orderItems;
    }

    // -----------------------------------------------------------
    // Step 2: Build groups for high-level order items
    // -----------------------------------------------------------

    private void buildGroupsForHighLevelOrderItems(Map<String, OrderItem> itemsById,
                                                   List<OrderItem> orderItems) {
        int groupId = 1;

        List<OrderItem> sorted = new ArrayList<>(orderItems);
        sorted.sort(Comparator.comparing(OrderItem::getId, Comparator.nullsLast(String::compareTo)));

        for (OrderItem orderItem : sorted) {

            Group group = buildGroupForHighLevelOrderItems(groupId++, orderItem, itemsById);
            groups.put(group.getId(),group);
        }

    }

    private Group buildGroupForHighLevelOrderItems(int groupId,
                                               OrderItem orderItem,
                                                   Map<String, OrderItem> itemsById) {

        RelationshipType relationType = safeRelationships(orderItem).stream()
                .map(OrderItemRelationship::getType)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null);

        Group group = new Group();
        group.setId(groupId);
        group.setState(GroupState.READY);
        group.setStage(GroupStage.PRODUCT);

        group.setType(Group.relationTypeToGroupTypeMapper(relationType));

        List<String> memberItemIds = new ArrayList<>();
        memberItemIds.add(orderItem.getId());

        extractLowLevelItems(itemsById, orderItem, memberItemIds);

        memberItemIds.sort(Comparator.comparingInt(Integer::parseInt));

        group.setOrderItemIds(memberItemIds);

        return group;
    }

    /**
     * Adds low-level items (ADDON_OFFER, BUNDLED_OFFERING, REQUIRES, etc.)
     * that depend on the given high-level order item.
     *
     */
    private void extractLowLevelItems(Map<String, OrderItem> itemsById,
                                      OrderItem orderItem,
                                      List<String> memberItemIds) {

        String orderItemId = orderItem.getId();

        OrderItem candidate;

        List<String> sortedIds = new ArrayList<>(itemsById.keySet());
        Collections.sort(sortedIds);

        for (String itemId : sortedIds) {
            if (memberItemIds.contains(itemId)) {
                continue; // already added
            }

            candidate = itemsById.get(itemId);

            boolean isLowLevelForOrderItem = safeRelationships(candidate).stream()
                    .anyMatch(relation ->
                            relation != null &&
                                    relation.getType() != null &&
                                    LOW_LEVEL_RELATIONS.contains(relation.getType()) &&
                                    orderItemId.equals(relation.getId())
                    );

            if (isLowLevelForOrderItem) {
                memberItemIds.add(candidate.getId());
                extractLowLevelItems(itemsById,candidate,memberItemIds);
            }
        }

    }

    // -----------------------------------------------------------
    // Step 3: Handle remaining items
    // -----------------------------------------------------------

    private void handleRemainingItems(Map<String, OrderItem> itemsById) {

        // First: main items
        List<OrderItem> remaining = getRemainingOrderItems(itemsById);

        for (OrderItem item : remaining) {
            if (safeRelationships(item).isEmpty()) {
                createDefaultGroupForItem(itemsById, item, false);
            }
        }

        // Re-evaluate remaining after adding extra sim items
        remaining = getRemainingOrderItems(itemsById);

        // Second: items with conjunction relations (e.g. FAMILY_MASTER)
        for (OrderItem item : remaining) {
            boolean hasConjunctionRelation = hasConjunctionRelation(item);
            if (hasConjunctionRelation) {
                createDefaultGroupForItem(itemsById, item, hasConjunctionRelation);
            }
        }
    }

    private boolean hasConjunctionRelation(OrderItem orderItem) {
        return safeRelationships(orderItem).stream()
                .map(OrderItemRelationship::getType)
                .filter(Objects::nonNull)
                .anyMatch(CONJUNCTION_RELATIONS::contains);
    }

    private void createDefaultGroupForItem(Map<String, OrderItem> itemsById, OrderItem item, boolean hasConjunctionRelation) {

        int nextId = groups.size() + 1;

        Group group = new Group();
        group.setId(nextId);
        if(hasConjunctionRelation){
            group.setState(GroupState.BLOCKED);
        }else {
        group.setState(GroupState.READY);
        }
        group.setStage(GroupStage.PRODUCT);
        group.setType(GroupType.DEFAULT); //

        List<String> itemIds = new ArrayList<>();
        itemIds.add(item.getId());
        extractLowLevelItems(itemsById,item,itemIds);
        itemIds.sort(Comparator.comparingInt(Integer::parseInt));
        group.setOrderItemIds(itemIds);

        if(hasConjunctionRelation){
            setDependentGroupIds(item,group);
        }

        groups.put(nextId,group);
    }

    // -----------------------------------------------------------
    // Remaining items helper
    // -----------------------------------------------------------

    /**
     * Returns all OrderItems in productOrder that are not present in
     * any group's plannedOrderItems.
     */
    private List<OrderItem> getRemainingOrderItems(Map<String, OrderItem> itemsById) {

        Set<String> includedIds = groups.values().stream()
                        .flatMap(group -> group.getOrderItemIds().stream())
                        .collect(Collectors.toSet());

        // Deterministic ordering of remaining items by id
        return itemsById.values().stream()
                .filter(orderItem -> !includedIds.contains(orderItem.getId()))
                .sorted(Comparator.comparing(OrderItem::getId, Comparator.nullsLast(String::compareTo)))
                .collect(Collectors.toList());
    }

    private List<OrderItemRelationship> safeRelationships(OrderItem item) {
        List<OrderItemRelationship> rels = item.getOrderItemRelationshipList();
        return rels != null ? rels : Collections.emptyList();
    }

    private void setDependentGroupIds(OrderItem item, Group group){
        List<OrderItemRelationship> orderItemRelationships = safeRelationships(item);
        Set<Integer> dependentGroupIds = new LinkedHashSet<>();
        for(OrderItemRelationship relationship : orderItemRelationships){
            if(CONJUNCTION_RELATIONS.contains(relationship.getType())){
               Group dependentGroup =  groups.get(relationship.getId());
               if(dependentGroup != null){
                   dependentGroupIds.add(dependentGroup.getId());
               }
            }
        }

        group.setDependentGroups(dependentGroupIds);
    }
}

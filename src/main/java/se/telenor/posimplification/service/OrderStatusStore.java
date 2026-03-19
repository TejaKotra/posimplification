package se.telenor.posimplification.service;

import se.telenor.posimplification.service.dataObjects.Group;
import se.telenor.posimplification.service.dataObjects.records.ProductOrderStatus;
import se.telenor.posimplification.service.enums.GroupStage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;


public final class OrderStatusStore {

    private static final int ORDER_EVENTS_MAX = 50;
    private static final int GROUP_EVENTS_MAX = 30;

    private ProductOrderStatus.OverallStatus overall; // current status

    public ProductOrderStatus.OverallStatus get() {
        return overall;
    }

    /*
       Init
        */

    public void initOrder(String orderId, String tmfOrderState, long nowEpochMillis) {
        ProductOrderStatus.OrderStatus order = new ProductOrderStatus.OrderStatus(
                orderId,
                tmfOrderState,
                ProductOrderStatus.WorkflowMetaPhase.GROUPING,
                null,
                List.of()
        );
        overall = new ProductOrderStatus.OverallStatus(order, Map.of());
        addOrderEvent(ProductOrderStatus.StatusEvent.info(nowEpochMillis, "WORKFLOW_STARTED", "Workflow started for orderId=" + orderId));
    }

    public void initGroups(Map<Integer, Group> groupsById, long nowEpochMillis) {
        requireOverall();

        Map<Integer, ProductOrderStatus.GroupStatus> map = new LinkedHashMap<>();
        groupsById.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> {
                    Group g = e.getValue();
                    map.put(e.getKey(), new ProductOrderStatus.GroupStatus(
                            g.getId(),
                            g.getState() != null ? g.getState().name() : "UNKNOWN",
                            GroupStage.PRODUCT,
                            g.getOrderItemIds() != null ? List.copyOf(g.getOrderItemIds()) : List.of(),
                            g.getDependentGroups() != null ? Set.copyOf(g.getDependentGroups()) : Set.of(),
                            null,
                            List.of()
                    ));
                });

        overall = new ProductOrderStatus.OverallStatus(overall.order(), Map.copyOf(map));
        addOrderEvent(ProductOrderStatus.StatusEvent.info(nowEpochMillis, "GROUPING_BUILT", "Grouping built. groups=" + map.size()));
        setMetaPhase(ProductOrderStatus.WorkflowMetaPhase.EXECUTING, nowEpochMillis);
    }

    /*
       Order updates
        */

    public void setMetaPhase(ProductOrderStatus.WorkflowMetaPhase phase, long nowEpochMillis) {
        requireOverall();
        ProductOrderStatus.OrderStatus o = overall.order();
        overall = new ProductOrderStatus.OverallStatus(new ProductOrderStatus.OrderStatus(
                o.orderId(), o.tmfOrderState(), phase, o.waitingReason(), o.events()
        ), overall.groupsById());

        addOrderEvent(ProductOrderStatus.StatusEvent.info(nowEpochMillis, "META_PHASE_CHANGED", "Meta phase -> " + phase));
    }

    public void setOrderTmfState(String tmfState, long nowEpochMillis) {
        requireOverall();
        ProductOrderStatus.OrderStatus o = overall.order();
        overall = new ProductOrderStatus.OverallStatus(new ProductOrderStatus.OrderStatus(
                o.orderId(), tmfState, o.metaPhase(), o.waitingReason(), o.events()
        ), overall.groupsById());

        addOrderEvent(ProductOrderStatus.StatusEvent.info(nowEpochMillis, "ORDER_STATE_UPDATED", "Order TMF state -> " + tmfState));
    }

    public void setWaiting(String reason, long nowEpochMillis) {
        requireOverall();
        ProductOrderStatus.OrderStatus o = overall.order();
        overall = new ProductOrderStatus.OverallStatus(new ProductOrderStatus.OrderStatus(
                o.orderId(), o.tmfOrderState(), ProductOrderStatus.WorkflowMetaPhase.WAITING_SIGNAL, reason, o.events()
        ), overall.groupsById());

        addOrderEvent(new ProductOrderStatus.StatusEvent(nowEpochMillis, "ORDER_WAITING", ProductOrderStatus.EventSeverity.WARN,
                "Waiting: " + reason, null, Map.of()));
    }

    public void addOrderEvent(ProductOrderStatus.StatusEvent event) {
        requireOverall();
        ProductOrderStatus.OrderStatus o = overall.order();
        List<ProductOrderStatus.StatusEvent> events = ProductOrderStatus.Events.appendCapped(o.events(), event, ORDER_EVENTS_MAX);
        overall = new ProductOrderStatus.OverallStatus(new ProductOrderStatus.OrderStatus(
                o.orderId(), o.tmfOrderState(), o.metaPhase(), o.waitingReason(), events
        ), overall.groupsById());
    }

    /*
       Group updates
        */

    public void setGroupState(int groupId, String groupState, GroupStage stage, ProductOrderStatus.StatusEvent event, long nowEpochMillis) {
        requireOverall();
        ProductOrderStatus.GroupStatus g = overall.groupsById().get(groupId);
        if (g == null) return;

        List<ProductOrderStatus.StatusEvent> evs = g.events();
        if (event != null) {
            ProductOrderStatus.StatusEvent e2 = event.stage() == null ? event.withStage(stage) : event;
            evs = ProductOrderStatus.Events.appendCapped(evs, e2, GROUP_EVENTS_MAX);
        }

        ProductOrderStatus.GroupStatus updated = new ProductOrderStatus.GroupStatus(
                g.groupId(),
                groupState,
                stage != null ? stage : g.stage(),
                g.orderItemIds(),
                g.dependsOnGroupIds(),
                g.blockedReason(),
                evs
        );

        Map<Integer, ProductOrderStatus.GroupStatus> newMap = new LinkedHashMap<>(overall.groupsById());
        newMap.put(groupId, updated);
        overall = new ProductOrderStatus.OverallStatus(overall.order(), Map.copyOf(newMap));
    }

    public void setGroupBlockedReason(int groupId, String reason, long nowEpochMillis) {
        requireOverall();
        ProductOrderStatus.GroupStatus g = overall.groupsById().get(groupId);
        if (g == null) return;

        ProductOrderStatus.StatusEvent ev = new ProductOrderStatus.StatusEvent(nowEpochMillis, "GROUP_BLOCKED_REASON", ProductOrderStatus.EventSeverity.INFO,
                reason, g.stage(), Map.of());

        List<ProductOrderStatus.StatusEvent> evs = ProductOrderStatus.Events.appendCapped(g.events(), ev, GROUP_EVENTS_MAX);

        ProductOrderStatus.GroupStatus updated = new ProductOrderStatus.GroupStatus(
                g.groupId(), g.groupState(), g.stage(),
                g.orderItemIds(), g.dependsOnGroupIds(),
                reason, evs
        );

        Map<Integer, ProductOrderStatus.GroupStatus> newMap = new LinkedHashMap<>(overall.groupsById());
        newMap.put(groupId, updated);
        overall = new ProductOrderStatus.OverallStatus(overall.order(), Map.copyOf(newMap));
    }

    public void addGroupEvent(int groupId, ProductOrderStatus.StatusEvent event, long nowEpochMillis) {
        requireOverall();
        if (event == null) return;

        ProductOrderStatus.GroupStatus g = overall.groupsById().get(groupId);
        if (g == null) return;

        ProductOrderStatus.StatusEvent e2 = event.stage() == null ? event.withStage(g.stage()) : event;
        List<ProductOrderStatus.StatusEvent> evs = ProductOrderStatus.Events.appendCapped(g.events(), e2, GROUP_EVENTS_MAX);

        ProductOrderStatus.GroupStatus updated = new ProductOrderStatus.GroupStatus(
                g.groupId(),
                g.groupState(),
                g.stage(),
                g.orderItemIds(),
                g.dependsOnGroupIds(),
                g.blockedReason(),
                evs
        );

        Map<Integer, ProductOrderStatus.GroupStatus> newMap = new LinkedHashMap<>(overall.groupsById());
        newMap.put(groupId, updated);
        overall = new ProductOrderStatus.OverallStatus(overall.order(), Map.copyOf(newMap));
    }


    private void requireOverall() {
        if (overall == null) {
            throw new IllegalStateException("OverallStatus not initialized. Call initOrder() first.");
        }
    }
}

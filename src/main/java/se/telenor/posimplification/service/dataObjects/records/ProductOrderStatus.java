package se.telenor.posimplification.service.dataObjects.records;

import se.telenor.posimplification.service.enums.GroupStage;

import java.util.*;

/**
 * Pure data model for workflow transparency.
 * No Temporal APIs, no business logic, no Spring dependencies.
 */
public final class ProductOrderStatus {

    private ProductOrderStatus() {}

    /* =========================
       Workflow-level meta phase
       ========================= */

    public enum WorkflowMetaPhase {
        GROUPING,        // building groups/dependencies
        EXECUTING,       // work happening; groups may be in mixed stages
        WAITING_SIGNAL,  // intentionally waiting (manual hold/resume etc.)
        FINALIZING,      // deriving final TMF state, publishing final events
        COMPLETED,
        FAILED
    }

    /* =========================
       Domain stages (group-level)
       ========================= */


    /* =========================
       Event model (shared)
       ========================= */

    public enum EventSeverity {
        INFO,
        WARN,
        ERROR
    }

    /**
     * Small, durable event. Keep it stable over time.
     * "details" is a small map for structured bits like failedItemId, externalOrderId, etc.
     */
    public record StatusEvent(
            long whenEpochMillis,
            String type,                 // e.g. GROUP_STARTED, GROUP_BLOCKED, ORDER_STATE_PATCHED
            EventSeverity severity,
            String summary,              // short human-readable line
            GroupStage stage,                 // optional
            Map<String, String> details  // optional small key/value info
    ) {
        public static StatusEvent info(long when, String type, String summary) {
            return new StatusEvent(when, type, EventSeverity.INFO, summary, null, Map.of());
        }

        public static StatusEvent warn(long when, String type, String summary) {
            return new StatusEvent(when, type, EventSeverity.WARN, summary, null, Map.of());
        }

        public static StatusEvent error(long when, String type, String summary) {
            return new StatusEvent(when, type, EventSeverity.ERROR, summary, null, Map.of());
        }

        public StatusEvent withStage(GroupStage s) {
            return new StatusEvent(whenEpochMillis, type, severity, summary, s, details == null ? Map.of() : details);
        }

        public StatusEvent withDetails(Map<String, String> d) {
            return new StatusEvent(whenEpochMillis, type, severity, summary, stage, d == null ? Map.of() : Map.copyOf(d));
        }
    }

    /* =========================
       Order status
       ========================= */

    public record OrderStatus(
            String orderId,
            String tmfOrderState,            // e.g. IN_PROGRESS / PARTIAL / COMPLETED (TMF-aligned)
            WorkflowMetaPhase metaPhase,     // GROUPING/EXECUTING/WAITING_SIGNAL/...
            String waitingReason,            // non-null when metaPhase=WAITING_SIGNAL
            List<StatusEvent> events         // bounded list
    ) {}

    /* =========================
       Order item status (NOT included in overall by design)
       ========================= */

    public record OrderItemStatus(
            String orderId,
            String orderItemId,
            String tmfOrderItemState,        // TMF-aligned item state
            List<StatusEvent> events         // bounded list
    ) {}

    /* =========================
       Group status
       ========================= */

    public record GroupStatus(
            int groupId,
            String groupState,               // e.g. READY/BLOCKED/IN_PROGRESS/FAILED_PRODUCT/...
            GroupStage stage,                     // PRODUCT/RESOURCE/SERVICE
            List<String> orderItemIds,
            Set<Integer> dependsOnGroupIds,
            String blockedReason,
            List<StatusEvent> events         // bounded list
    ) {}

    /* =========================
       Overall status
       ========================= */

    public record OverallStatus(
            OrderStatus order,
            Map<Integer, GroupStatus> groupsById
    ) {}

    /* =========================
       Simple helper utilities
       ========================= */

    public static final class Events {
        private Events() {}

        /**
         * Append event and cap to last N.
         */
        public static List<StatusEvent> appendCapped(List<StatusEvent> existing, StatusEvent event, int max) {
            List<StatusEvent> list = existing == null ? new ArrayList<>() : new ArrayList<>(existing);
            list.add(event);
            if (max > 0 && list.size() > max) {
                list = list.subList(list.size() - max, list.size());
            }
            return List.copyOf(list);
        }

        /**
         * Convenience for small details map.
         */
        public static Map<String, String> details(Object... kv) {
            if (kv == null || kv.length == 0) return Map.of();
            if (kv.length % 2 != 0) throw new IllegalArgumentException("details requires even number of arguments (k,v,k,v...)");
            Map<String, String> m = new LinkedHashMap<>();
            for (int i = 0; i < kv.length; i += 2) {
                String k = String.valueOf(kv[i]);
                String v = kv[i + 1] == null ? "" : String.valueOf(kv[i + 1]);
                m.put(k, v);
            }
            return Map.copyOf(m);
        }
    }
}

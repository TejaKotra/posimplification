package se.telenor.posimplification.service.dataObjects.records;

import java.util.List;
import java.util.Map;
import java.util.Set;

public record ResourceExecutionPlan(
        Map<Integer, List<String>> batches,
        Map<Integer, Set<Integer>> dependsOnBatches,
        Map<String, List<String>> orderItemsToResourceOrderMap,
        Map<String , List<String>> orderItemIdToResourceOderItemIdMap,
        String resourceOrderId,
        State state

) {
    public enum State {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        PREPARING,
        FAILED;

        public static State fromString(String value) {
            return State.valueOf(value.toUpperCase());
        }
    }


}

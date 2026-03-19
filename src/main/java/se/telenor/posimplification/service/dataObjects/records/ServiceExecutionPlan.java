package se.telenor.posimplification.service.dataObjects.records;

import java.util.List;
import java.util.Map;

public record ServiceExecutionPlan(
        Map<Integer, List<String>> batches,
        Map<String, List<String>> orderItemsToServiceOrderMap
        ) {}

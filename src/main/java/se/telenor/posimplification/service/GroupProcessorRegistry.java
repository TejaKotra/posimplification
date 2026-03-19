package se.telenor.posimplification.service;

import se.telenor.posimplification.orchestration.workflow.WorkflowActivityBase;
import se.telenor.posimplification.service.defaultGroup.product.DefaultGroupProductHandler;
import se.telenor.posimplification.service.defaultGroup.resource.DefaultGroupResourceHandler;
import se.telenor.posimplification.service.defaultGroup.service.DefaultGroupServiceHandler;
import se.telenor.posimplification.service.enums.GroupStage;
import se.telenor.posimplification.service.enums.GroupType;

import java.util.HashMap;
import java.util.Map;

public final class GroupProcessorRegistry {


    private final Map<GroupType, Map<GroupStage, GroupProcessor>> byGroupType = new HashMap<>();

    public GroupProcessorRegistry(WorkflowActivityBase activities) {
        Map<GroupStage, GroupProcessor> defaultGroupProcessorsByStage = new HashMap<>();
        defaultGroupProcessorsByStage.put(GroupStage.PRODUCT, new DefaultGroupProductHandler(activities));
        defaultGroupProcessorsByStage.put(GroupStage.RESOURCE, new DefaultGroupResourceHandler(activities));
        defaultGroupProcessorsByStage.put(GroupStage.SERVICE, new DefaultGroupServiceHandler(activities));
        byGroupType.put(GroupType.DEFAULT, defaultGroupProcessorsByStage);
    }

    public GroupProcessor resolve(GroupType groupType, GroupStage groupStage) {
        return byGroupType.get(groupType).get(groupStage);
    }
}
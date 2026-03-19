package se.telenor.posimplification.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.service.GroupStrategyBuilder;
import se.telenor.posimplification.service.client.GroupActivities;
import se.telenor.posimplification.service.client.model.GroupActivitiesModel.*;

@Component
public class GroupActivitiesImpl implements GroupActivities {

    @Autowired
    GroupStrategyBuilder groupStrategyBuilder;

    @Override
    public GroupingStrategyRes buildGroupingStrategy(GroupingStrategyReq groupingStrategyReq) {
        return new GroupingStrategyRes(groupStrategyBuilder.createGroupStrategy(groupingStrategyReq.itemsById()));
    }
}

package se.telenor.posimplification.service.client;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.client.model.GroupActivitiesModel.GroupingStrategyReq;
import se.telenor.posimplification.service.client.model.GroupActivitiesModel.GroupingStrategyRes;

@ActivityInterface
public interface GroupActivities {

    @ActivityMethod
    GroupingStrategyRes buildGroupingStrategy(GroupingStrategyReq groupingStrategyReq);
}

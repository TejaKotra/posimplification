package se.telenor.posimplification.service.defaultGroup.service;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.defaultGroup.service.model.DefaultServiceOrderHandlerActivityModel.*;

@ActivityInterface
public interface DefaultServiceOrderHandlerActivity {

    @ActivityMethod
    CreateServiceOrderForDefaultGroupRes createServiceOrderForDefaultGroup(
            CreateServiceOrderForDefaultGroupReq createServiceOrderForDefaultGroupReq);
}

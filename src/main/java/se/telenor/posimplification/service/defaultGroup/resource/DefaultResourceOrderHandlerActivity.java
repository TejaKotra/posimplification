package se.telenor.posimplification.service.defaultGroup.resource;

import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.CreateResourceOrderForDefaultGroupReq;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.CreateResourceOrderForDefaultGroupRes;

@ActivityInterface
public interface DefaultResourceOrderHandlerActivity {

    @ActivityMethod
    CreateResourceOrderForDefaultGroupRes createResourceOrderForDefaultGroup(
            CreateResourceOrderForDefaultGroupReq createResourceOrderForDefaultGroupReq);
}

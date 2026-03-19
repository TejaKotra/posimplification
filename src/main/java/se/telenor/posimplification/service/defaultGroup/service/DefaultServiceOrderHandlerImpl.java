package se.telenor.posimplification.service.defaultGroup.service;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.service.defaultGroup.service.model.DefaultServiceOrderHandlerActivityModel;

@Component
public class DefaultServiceOrderHandlerImpl implements DefaultServiceOrderHandlerActivity {


    @Override
    public DefaultServiceOrderHandlerActivityModel.CreateServiceOrderForDefaultGroupRes createServiceOrderForDefaultGroup(DefaultServiceOrderHandlerActivityModel.CreateServiceOrderForDefaultGroupReq createServiceOrderForDefaultGroupReq) {
        return null;
    }
}

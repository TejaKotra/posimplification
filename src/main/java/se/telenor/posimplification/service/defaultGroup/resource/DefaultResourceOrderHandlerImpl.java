package se.telenor.posimplification.service.defaultGroup.resource;

import io.temporal.spring.boot.ActivityImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import se.telenor.posimplification.domain.components.resourceOrder.ResourceOrderBuilder;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrderItem;
import se.telenor.posimplification.integration.client.ResourceOrderingClient;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.CreateResourceOrderForDefaultGroupReq;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.CreateResourceOrderForDefaultGroupRes;
import se.telenor.posimplification.service.defaultGroup.resource.model.DefaultResourceOrderHandlerActivityModel.ResourceOrderItemWithMapRes;

import java.util.List;

@Slf4j
@Component
@ActivityImpl
@RequiredArgsConstructor
public class DefaultResourceOrderHandlerImpl implements DefaultResourceOrderHandlerActivity {

    private final DefaultResourceOrderItemHandler defaultResourceOrderItemHandler;
    private final ResourceOrderingClient resourceOrderingClient;
    private final ResourceOrderBuilder resourceOrderBuilder;


    @Override
    public CreateResourceOrderForDefaultGroupRes createResourceOrderForDefaultGroup(
            CreateResourceOrderForDefaultGroupReq createResourceOrderForDefaultGroupReq) {

        ResourceOrderItemWithMapRes resourceOrderItemWithMapRes = getResourceOrderItems(createResourceOrderForDefaultGroupReq);
        List<ResourceOrderItem> resourceOrderItems = resourceOrderItemWithMapRes.resourceOrderItemList();

        if (CollectionUtils.isEmpty(resourceOrderItems)) {
            return new CreateResourceOrderForDefaultGroupRes(null, null);
        }

        ResourceOrder resourceOrderReq =
                resourceOrderBuilder.getResourceOrder(createResourceOrderForDefaultGroupReq.productOrder(), resourceOrderItems);

        var resourceOrder = resourceOrderingClient.createResourceOrderInResourceInventory(resourceOrderReq);

        if (resourceOrder.isEmpty()) {
            log.error("Failed to create resource order in resource inventory for resource order: [{}]", resourceOrderReq);
            throw new RuntimeException("Failed to create resource order in resource inventory for resource order: " +
                    resourceOrderReq);
        }

        return new CreateResourceOrderForDefaultGroupRes(resourceOrder.get(),
                resourceOrderItemWithMapRes.orderItemsToResourceOrderItemId());
    }

    private ResourceOrderItemWithMapRes getResourceOrderItems(
            CreateResourceOrderForDefaultGroupReq arg) {

        return defaultResourceOrderItemHandler.buildResourceOrderItems(arg.group(),
                arg.batchId(),
                arg.itemsById(),
                arg.resourceSpecificationPerItem(),
                arg.productOrder());
    }
}

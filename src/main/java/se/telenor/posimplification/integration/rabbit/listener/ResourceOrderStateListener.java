package se.telenor.posimplification.integration.rabbit.listener;

import io.temporal.client.WorkflowClient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrder;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrderEvent;
import se.telenor.posimplification.orchestration.workflow.ProductOrderProcessWorkflow;
import se.telenor.posimplification.orchestration.workflow.model.ResourceOrderArg;

import static se.telenor.posimplification.util.ResourceOrderWorkflowUtil.*;

@Slf4j
@Component
@AllArgsConstructor
public class ResourceOrderStateListener {

    private WorkflowClient workflowClient;

    @RabbitListener(queues = "${resource.order.state.change.queue.name}")
    public void listenOnResourceOrderStateChangeEvent(ResourceOrderEvent resourceOrderEvent) {

        log.info("Received ResourceOrderEvent: {}", resourceOrderEvent);
        ResourceOrder resourceOrder = resourceOrderEvent.getResourceOrder();
        if (isInvalidResourceOrder(resourceOrder) || isNotCompleted(resourceOrder)) {
            log.warn("Received resource order event with missing or invalid data. ResourceOrder: {}", resourceOrder);
            //TODO for other states add notification for order state change
            return;
        }

        handleResourceCompleted(resourceOrder);
    }

    private void handleResourceCompleted(ResourceOrder resourceOrder) {

        var poProcessWorkflow = workflowClient.newWorkflowStub(ProductOrderProcessWorkflow.class, getWorkflowIdFromResourceOrder(resourceOrder));
        poProcessWorkflow.signalResourceOrderCompleted(new ResourceOrderArg(resourceOrder));
    }
}

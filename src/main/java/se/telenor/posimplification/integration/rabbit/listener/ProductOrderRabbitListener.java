package se.telenor.posimplification.integration.rabbit.listener;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.constants.LogConstants;
import se.telenor.posimplification.domain.model.ProductOrder.events.ProductOrderEvent;
import se.telenor.posimplification.orchestration.workflow.ProductOrderProcessWorkflow;

import java.util.Arrays;

import static se.telenor.posimplification.util.ResourceOrderWorkflowUtil.getWorkflowId;

@Slf4j
@Component
@AllArgsConstructor
public class ProductOrderRabbitListener {

    private WorkflowClient workflowClient;

    @RabbitListener(queues = "${product.order.create.queue.name}")
    public void listenOnProductOrderCreateQueue(ProductOrderEvent productOrderEvent) {
        handleProductOrderCreateEvent(productOrderEvent);
    }

    private void handleProductOrderCreateEvent(ProductOrderEvent productOrderEvent) {
        MDC.put(LogConstants.FLOW_TYPE_KEY, LogConstants.FLOW_TYPE_LEGACY);
        var productOrder = productOrderEvent.getProductOrder();

        if (productOrder != null && !productOrder.getId().isEmpty() && productOrder.getId() != null) {
            try {

                WorkflowOptions options = WorkflowOptions.newBuilder()
                        .setTaskQueue("product-order-process-task-queue")
                        .setWorkflowId(getWorkflowId(productOrder.getId()))
                        .build();
                var productOrderProcessWorkflow =
                        workflowClient.newWorkflowStub(ProductOrderProcessWorkflow.class, options);

                WorkflowClient.start(() -> productOrderProcessWorkflow.processProductOrder(productOrder));

            } catch (Exception e) {
                log.error("Error when initializing acknowledged product order with id: [{}]", productOrder.getId(), e);
                System.out.println(e.getMessage());
                System.out.println(Arrays.toString(e.getStackTrace()));
            }
        }
    }
}

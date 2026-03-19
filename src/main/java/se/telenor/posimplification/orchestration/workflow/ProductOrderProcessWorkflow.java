package se.telenor.posimplification.orchestration.workflow;

import io.temporal.workflow.QueryMethod;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.orchestration.workflow.model.ResourceOrderArg;
import se.telenor.posimplification.service.dataObjects.records.ProductOrderStatus;

@WorkflowInterface
public interface ProductOrderProcessWorkflow {

    @WorkflowMethod
    void processProductOrder(ProductOrder productOrder);

    @QueryMethod
    ProductOrderStatus.OverallStatus getOverallStatus();

    @SignalMethod
    void signalResourceOrderCompleted(ResourceOrderArg resourceOrderArg);

}

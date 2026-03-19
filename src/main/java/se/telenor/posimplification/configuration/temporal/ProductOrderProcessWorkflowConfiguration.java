package se.telenor.posimplification.configuration.temporal;

import io.temporal.client.WorkflowClient;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import se.telenor.posimplification.orchestration.workflow.ProductOrderProcessWorkflowImpl;
import se.telenor.posimplification.service.client.*;
import se.telenor.posimplification.service.defaultGroup.resource.DefaultResourceOrderHandlerActivity;
import se.telenor.posimplification.service.defaultGroup.service.DefaultServiceOrderHandlerActivity;

@Configuration
public class ProductOrderProcessWorkflowConfiguration {

    private final WorkflowClient workflowClient;
    private final ProductCatalogActivity catalogActivity;
    private final ProductInventoryActivity inventoryActivity;
    private final ProductOrderingServiceActivity orderingActivity;
    private final GroupActivities groupActivity;
    private final ResourceCatalogActivity resourceCatalogActivity;
    private final ResourceOrderingActivity resourceOrderingActivity;
    private final ResourceInventoryActivity resourceInventoryActivity;
    private final DefaultResourceOrderHandlerActivity defaultResourceOrderHandlerActivity;
    private final ServiceCatalogActivity serviceCatalogActivity;
    private final ServiceInventoryActivity serviceInventoryActivity;
    private final ServiceOrderActivity serviceOrderActivity;
    private final DefaultServiceOrderHandlerActivity defaultServiceOrderHandlerActivity;


    @Autowired
    public ProductOrderProcessWorkflowConfiguration(
            WorkflowClient workflowClient,
            ProductCatalogActivity catalogActivity,
            ProductInventoryActivity inventoryActivity,
            ProductOrderingServiceActivity orderingActivity,
            GroupActivities groupActivity,
            ResourceCatalogActivity resourceCatalogActivity,
            ResourceOrderingActivity resourceOrderingActivity,
            ResourceInventoryActivity resourceInventoryActivity,
            DefaultResourceOrderHandlerActivity defaultResourceOrderHandlerActivity,
            ServiceCatalogActivity serviceCatalogActivity,
            ServiceInventoryActivity serviceInventoryActivity,
            ServiceOrderActivity serviceOrderActivity,
            DefaultServiceOrderHandlerActivity defaultServiceOrderHandlerActivity

    ) {
        this.workflowClient = workflowClient;
        this.catalogActivity = catalogActivity;
        this.inventoryActivity = inventoryActivity;
        this.orderingActivity = orderingActivity;
        this.groupActivity = groupActivity;
        this.resourceCatalogActivity = resourceCatalogActivity;
        this.resourceOrderingActivity = resourceOrderingActivity;
        this.resourceInventoryActivity = resourceInventoryActivity;
        this.defaultResourceOrderHandlerActivity = defaultResourceOrderHandlerActivity;
        this.serviceCatalogActivity = serviceCatalogActivity;
        this.serviceInventoryActivity = serviceInventoryActivity;
        this.serviceOrderActivity = serviceOrderActivity;
        this.defaultServiceOrderHandlerActivity = defaultServiceOrderHandlerActivity;
    }

    @PostConstruct
    public void createWorker() {
        WorkerFactory factory = WorkerFactory.newInstance(workflowClient);
        Worker worker = factory.newWorker("product-order-process-task-queue");
        worker.registerWorkflowImplementationTypes(ProductOrderProcessWorkflowImpl.class);
        worker.registerActivitiesImplementations(
                catalogActivity,
                inventoryActivity,
                orderingActivity,
                groupActivity,
                resourceCatalogActivity,
                resourceOrderingActivity,
                resourceInventoryActivity,
                defaultResourceOrderHandlerActivity,
                serviceCatalogActivity,
                serviceInventoryActivity,
                serviceOrderActivity,
                defaultServiceOrderHandlerActivity
        );
        factory.start();
    }


}


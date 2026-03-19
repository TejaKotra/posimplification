package se.telenor.posimplification.orchestration.workflow;

import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;
import se.telenor.posimplification.service.client.*;
import se.telenor.posimplification.service.defaultGroup.resource.DefaultResourceOrderHandlerActivity;
import se.telenor.posimplification.service.defaultGroup.service.DefaultServiceOrderHandlerActivity;

import java.time.Duration;

public abstract class WorkflowActivityBase implements ProductOrderProcessWorkflow {

    protected final ActivityOptions options = ActivityOptions.newBuilder()
            .setStartToCloseTimeout(Duration.ofSeconds(2))
            .setRetryOptions(RetryOptions.newBuilder()
                    .setMaximumAttempts(1)
                    .build())
            .build();

    protected final ActivityOptions groupOptions = ActivityOptions.newBuilder()
            .setStartToCloseTimeout(Duration.ofSeconds(5))
            .build();

    protected final ActivityOptions internalActivityOptions = ActivityOptions.newBuilder()
            .setStartToCloseTimeout(Duration.ofSeconds(5))
            .build();

    public final ProductCatalogActivity catalogActivity;

    public final ProductInventoryActivity inventoryActivity;

    public final ProductOrderingServiceActivity posActivity;

    public final GroupActivities groupActivities;

    public final ResourceOrderingActivity resourceOrderingActivity;

    public final ResourceInventoryActivity resourceInventoryActivity;

    public final ResourceCatalogActivity resourceCatalogActivity;

    public final DefaultResourceOrderHandlerActivity defaultResourceOrderHandlerActivity;

    public final ServiceCatalogActivity serviceCatalogActivity;

    public final ServiceInventoryActivity serviceInventoryActivity;

    public final ServiceOrderActivity serviceOrderActivity;

    public final DefaultServiceOrderHandlerActivity defaultServiceOrderHandlerActivity;

    public WorkflowActivityBase(){

        this.catalogActivity = Workflow.newActivityStub(
                ProductCatalogActivity.class, options);

        this.inventoryActivity = Workflow.newActivityStub(
                ProductInventoryActivity.class, options);

        this.posActivity = Workflow.newActivityStub(
                ProductOrderingServiceActivity.class, options);

        this.groupActivities = Workflow.newActivityStub(GroupActivities.class, groupOptions);

        this.resourceInventoryActivity = Workflow.newActivityStub(ResourceInventoryActivity.class,options);

        this.resourceOrderingActivity = Workflow.newActivityStub(ResourceOrderingActivity.class, options);

        this.resourceCatalogActivity = Workflow.newActivityStub(ResourceCatalogActivity.class, options);

        this.defaultResourceOrderHandlerActivity = Workflow.newActivityStub(DefaultResourceOrderHandlerActivity.class, internalActivityOptions);

        this.serviceCatalogActivity = Workflow.newActivityStub(ServiceCatalogActivity.class,options);

        this.serviceInventoryActivity = Workflow.newActivityStub(ServiceInventoryActivity.class,options);

        this.serviceOrderActivity = Workflow.newActivityStub(ServiceOrderActivity.class,options);

        this.defaultServiceOrderHandlerActivity = Workflow.newActivityStub(DefaultServiceOrderHandlerActivity.class,internalActivityOptions);
    }

}

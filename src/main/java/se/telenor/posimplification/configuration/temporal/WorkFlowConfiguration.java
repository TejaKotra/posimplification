package se.telenor.posimplification.configuration.temporal;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
public class WorkFlowConfiguration {

  @Value("${temporal.activity.start.to.close.timeout}")
  private int temporalActivityStartToCloseTimeout;

  @Value("${temporal.activity.retry.initial.interval}")
  private int temporalActivityRetryInitialInterval;

  @Value("${temporal.activity.retry.maximum.interval}")
  private int temporalActivityRetryMaximumInterval;

  @Value("${temporal.activity.retry.maximum.attempts}")
  private int temporalActivityRetryMaximumAttempts;

  @Value("${temporal.product.order.workflow.scheduler.run.interval}")
  private int temporalProductOrderWorkflowSchedulerRunInterval;
}

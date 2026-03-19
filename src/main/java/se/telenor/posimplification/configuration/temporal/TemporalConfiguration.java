package se.telenor.posimplification.configuration.temporal;

import com.google.protobuf.util.Durations;
import com.uber.m3.tally.RootScopeBuilder;
import com.uber.m3.tally.Scope;
import com.uber.m3.tally.StatsReporter;
import io.grpc.Metadata;
import io.micrometer.prometheusmetrics.PrometheusMeterRegistry;
import io.temporal.api.workflowservice.v1.ListNamespacesRequest;
import io.temporal.api.workflowservice.v1.RegisterNamespaceRequest;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowClientOptions;
import io.temporal.common.converter.CodecDataConverter;
import io.temporal.common.converter.DefaultDataConverter;
import io.temporal.common.reporter.MicrometerClientStatsReporter;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.serviceclient.WorkflowServiceStubsOptions.Builder;
import io.temporal.spring.boot.TemporalOptionsCustomizer;
import jakarta.annotation.Nonnull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import se.telenor.posimplification.service.TemporalCodecService;

import java.util.Collections;
import java.util.List;

@Slf4j
@Configuration
public class TemporalConfiguration {

  private final PrometheusMeterRegistry meterRegistry;
  private final TemporalCodecService temporalCodecService;
  @Value("${spring.temporal.retention-period}")
  Long retentionPeriod;
  @Value("${spring.temporal.namespace}")
  private String temporalNamespace;

  public TemporalConfiguration(PrometheusMeterRegistry meterRegistry, TemporalCodecService temporalCodecService) {
    this.meterRegistry = meterRegistry;
    this.temporalCodecService = temporalCodecService;
  }

  @Bean
  @Profile("local")
  public WorkflowClient workflowClient(WorkflowServiceStubs workflowServiceStubs) {

    ListNamespacesRequest listNamespacesRequest = ListNamespacesRequest.newBuilder().build();
    var nameSpaceExists = workflowServiceStubs.blockingStub().listNamespaces(listNamespacesRequest).getNamespacesList()
        .stream().filter(namespace -> namespace.getNamespaceInfo().getName().equals(temporalNamespace))
        .findFirst();

    if (nameSpaceExists.isEmpty()) {

      RegisterNamespaceRequest req = RegisterNamespaceRequest.newBuilder()
          .setNamespace(temporalNamespace)
          .setWorkflowExecutionRetentionPeriod(Durations.fromDays(retentionPeriod)) // keeps the Workflow Execution
          .build();

      var registeredNamespace = workflowServiceStubs.blockingStub().registerNamespace(req);
      log.info("Registered namespace: {}", registeredNamespace);
    }
    return WorkflowClient.newInstance(workflowServiceStubs, WorkflowClientOptions.newBuilder()
        .setNamespace(temporalNamespace)
        .build());
  }

  @Bean
  public TemporalOptionsCustomizer<Builder> customServiceStubsOptions() {
    return new TemporalOptionsCustomizer<Builder>() {
      @Nonnull
      @Override
      public Builder customize(
          @Nonnull Builder optionsBuilder) {
        optionsBuilder
            .setHeaders(temporalHeaders())
            .setMetricsScope(getMetricsScope());
        return optionsBuilder;
      }
    };
  }

  @Bean
  public TemporalOptionsCustomizer<WorkflowClientOptions.Builder> customClientOptions() {
    return new TemporalOptionsCustomizer<WorkflowClientOptions.Builder>() {
      @Nonnull
      @Override
      public WorkflowClientOptions.Builder customize(
          @Nonnull WorkflowClientOptions.Builder optionsBuilder) {
        return optionsBuilder
            .setContextPropagators(List.of(new MDCContextPropagator()))
            .setDataConverter(getDataConverter());
      }

      private CodecDataConverter getDataConverter() {
        return new CodecDataConverter(DefaultDataConverter.newDefaultInstance(),
            Collections.singleton(temporalCodecService));
      }
    };
  }

  private Metadata temporalHeaders() {
    Metadata metadata = new Metadata();
    metadata.put(Metadata.Key.of("namespace", Metadata.ASCII_STRING_MARSHALLER), temporalNamespace);
    return metadata;
  }

  private Scope getMetricsScope() {
    StatsReporter reporter = new MicrometerClientStatsReporter(meterRegistry);
    return new RootScopeBuilder()
        .reporter(reporter)
        .reportEvery(com.uber.m3.util.Duration.ofSeconds(10));
  }
}

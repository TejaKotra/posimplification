package se.telenor.posimplification.configuration.processor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import se.telenor.posimplification.service.TraceSupplier;

import java.io.IOException;

@Slf4j
public class HeaderRequestInterceptor implements ClientHttpRequestInterceptor {

  private TraceSupplier traceSupplier;
  private final RequestLogger requestLogger;

  HeaderRequestInterceptor(RequestLogger requestLogger, TraceSupplier traceSupplier) {
    this.requestLogger = requestLogger;
    this.traceSupplier = traceSupplier;
  }

  @Override
  public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)
      throws IOException {

    request.getHeaders().set(HeaderConstants.X_INTERNAL_CLIENT, "productOrderingManagement");
    request.getHeaders().set(HeaderConstants.X_CLIENT, "productOrderingManagement");

    requestLogger.logOutgoingHttpRequests(request, traceSupplier.getTraceId(), body);

    return execution.execute(request, body);
  }

}
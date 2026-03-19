package se.telenor.posimplification.configuration.processor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Component;

import java.nio.charset.Charset;

@Component
@Slf4j
public class RequestLogger {

  @Value("${app.log.request.bodies}")
  private boolean logRequestBodies;

  public void logOutgoingHttpRequests(HttpRequest request, String xTraceId, byte[] body) {
    if (logRequestBodies) {
      log.info("INTERCEPTED: [{}] [{}]" +
              "\n[{}]: [{}]" +
              "\n Request body: {}", request.getMethod(), request.getURI(), LogConstants.X_TRANSACTION_ID, xTraceId,
          new String(body, Charset.defaultCharset()));
    }
  }
}
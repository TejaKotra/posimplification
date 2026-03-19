package se.telenor.posimplification.configuration.temporal;

import co.elastic.apm.api.ElasticApm;
import io.temporal.api.common.v1.Payload;
import io.temporal.common.context.ContextPropagator;
import io.temporal.common.converter.DataConverter;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import se.telenor.posimplification.constants.LogConstants;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class MDCContextPropagator implements ContextPropagator {

  public String getName() {
    return this.getClass().getName();
  }

  public Object getCurrentContext() {
    Map<String, String> context = new HashMap<>();
    context.put(LogConstants.TRACE_ID, ElasticApm.currentSpan().getTraceId());
    context.put(LogConstants.SPAN_ID, ElasticApm.currentSpan().getId());
    Map<String, String> mdcContextMap = MDC.getCopyOfContextMap();
    if (mdcContextMap != null) {
      for (Map.Entry<String, String> entry : mdcContextMap.entrySet()) {
        context.put(entry.getKey(), entry.getValue());
      }
    }
    return context;
  }

  public void setCurrentContext(Object context) {
    Map<String, String> contextMap = (Map<String, String>) context;
    for (Map.Entry<String, String> entry : contextMap.entrySet()) {
      MDC.put(entry.getKey(), entry.getValue());
    }
  }

  public Map<String, Payload> serializeContext(Object context) {
    Map<String, String> contextMap = (Map<String, String>) context;
    Map<String, Payload> serializedContext = new HashMap<>();
    for (Map.Entry<String, String> entry : contextMap.entrySet()) {
      serializedContext.put(entry.getKey(), DataConverter.getDefaultInstance().toPayload(entry.getValue()).get());
    }
    return serializedContext;
  }

  public Object deserializeContext(Map<String, Payload> context) {
    Map<String, String> contextMap = new HashMap<>();
    for (Map.Entry<String, Payload> entry : context.entrySet()) {
      contextMap.put(entry.getKey(),
          DataConverter.getDefaultInstance().fromPayload(entry.getValue(), String.class, String.class));
    }
    return contextMap;
  }
}

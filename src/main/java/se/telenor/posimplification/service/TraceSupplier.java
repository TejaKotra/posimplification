package se.telenor.posimplification.service;

import co.elastic.apm.api.ElasticApm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TraceSupplier {

  public String getTraceId() {
    return ElasticApm.currentSpan().getTraceId();
  }

  public String getSpanId() {
    return ElasticApm.currentSpan().getId();
  }

}
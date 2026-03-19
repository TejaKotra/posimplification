package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ServiceOrderStateChangeEvent {

  @JsonProperty("eventType")
  private ServiceOrderStateChangeEventType eventType;

  @JsonProperty("eventId")
  private String eventId;

  @JsonProperty("xTransactionId")
  private String xTransactionId;

  @JsonProperty("eventTime")
  private String eventTime;

  @JsonProperty("serviceOrder")
  private ServiceOrder serviceOrder;

}
package se.telenor.posimplification.domain.model.service.catalog.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TimePeriod {

  @JsonProperty("startDateTime")
  private LocalDateTime startDateTime;

  @JsonProperty("endDateTime")
  private LocalDateTime endDateTime;
}


package se.telenor.posimplification.domain.model.resource.inventory;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.ZonedDateTime;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TimePeriod {

  @JsonProperty("startDateTime")
  private ZonedDateTime startDateTime;
  @JsonProperty("endDateTime")
  private ZonedDateTime endDateTime;

}


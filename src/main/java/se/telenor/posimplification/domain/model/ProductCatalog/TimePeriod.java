package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class TimePeriod {

  @JsonProperty("startDateTime")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime startDateTime;

  @JsonProperty("endDateTime")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime endDateTime;
}

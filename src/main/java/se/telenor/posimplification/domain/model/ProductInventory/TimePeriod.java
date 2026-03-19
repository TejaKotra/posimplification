package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class TimePeriod {
  @JsonProperty("startDateTime")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  @Setter
  private ZonedDateTime startDate;

  @JsonProperty("endDateTime")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  @Setter
  private ZonedDateTime endDate;

}
package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Note {

  private String id;
  private String author;
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private ZonedDateTime date;
  private String text;
  @JsonProperty("@type")
  private String type;

}

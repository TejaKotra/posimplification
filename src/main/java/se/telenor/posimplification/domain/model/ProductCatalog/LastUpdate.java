
package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class LastUpdate {

  @JsonProperty("dateAndTime")
  private String dateAndTime;

  @JsonProperty("dateTime")
  private String dateTime;
}

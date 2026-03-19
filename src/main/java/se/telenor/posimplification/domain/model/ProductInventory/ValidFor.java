package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ValidFor {

  @JsonProperty("endDateTime")
  private String endDateTime;

  @JsonProperty("startDateTime")
  private String startDateTime;
}
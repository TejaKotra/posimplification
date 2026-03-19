package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
public class ServiceOrderIdResponse {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

}

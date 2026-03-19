package se.telenor.posimplification.domain.model.service.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceReference {

  @JsonProperty("id")
  private long id;

  @JsonProperty("href")
  private String href;
}

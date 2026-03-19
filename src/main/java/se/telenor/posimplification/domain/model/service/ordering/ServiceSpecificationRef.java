package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ServiceSpecificationRef {

  @JsonProperty("id")
  private String externalId;

  @JsonProperty("href")
  private String href;
}

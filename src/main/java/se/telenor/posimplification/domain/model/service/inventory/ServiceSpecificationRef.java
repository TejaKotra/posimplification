package se.telenor.posimplification.domain.model.service.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ServiceSpecificationRef {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;
}

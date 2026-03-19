package se.telenor.posimplification.domain.model.resource.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceRef {
  @JsonProperty("href")
  private String href;

  @JsonProperty("id")
  private String id;


}


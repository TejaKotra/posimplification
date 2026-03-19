package se.telenor.posimplification.domain.model.resource.catalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TargetResourceSchemaRef {

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@type")
  private String type;
}

package se.telenor.posimplification.domain.model.service.catalog.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class TargetServiceSchemaRef {

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

}


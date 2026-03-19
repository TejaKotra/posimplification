package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class ResourceRelationship {

  @JsonProperty("type")
  private String type;

  @JsonProperty("resource")
  private ResourceRef resource;
}

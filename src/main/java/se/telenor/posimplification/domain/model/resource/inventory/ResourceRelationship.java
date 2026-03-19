package se.telenor.posimplification.domain.model.resource.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceRelationship {
  @JsonProperty("resourceRef")
  private ResourceRef resourceRef;

  @Builder.Default
  @JsonProperty("resourceRelationshipCharacteristic")
  private List<ResourceRelationshipCharacteristic> resourceRelationshipCharacteristic = new ArrayList<>();

  @JsonProperty("type")
  private String type;

  @JsonProperty("validFor")
  private TimePeriod validFor;

}


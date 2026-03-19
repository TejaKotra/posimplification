package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class Resource {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("name")
  private String name;

  @JsonProperty("state")
  private String state;

  @JsonProperty("type")
  private String type;

  @JsonProperty("description")
  private String description;

  @Builder.Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedParty = new ArrayList<>();

  @Builder.Default
  @JsonProperty("place")
  private List<Place> place = new ArrayList<>();

  @Builder.Default
  @JsonProperty("characteristic")
  private List<ResourceCharacteristic> resourceCharacteristic = new ArrayList<>();

  @Builder.Default
  @JsonProperty("resourceRelationship")
  private List<ResourceRelationship> resourceRelationship = new ArrayList<>();
}

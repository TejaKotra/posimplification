package se.telenor.posimplification.domain.model.service.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.Builder.Default;
import se.telenor.posimplification.domain.model.service.ordering.ResourceReference;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class Service {

  @JsonProperty("id")
  private String id;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("state")
  private String state;

  @JsonProperty("name")
  private String name;

  @JsonProperty("serviceSpecification")
  private ServiceSpecificationRef serviceSpecificationRef;

  @Default
  @JsonProperty("supportingResource")
  private List<ResourceReference> supportingResources = new ArrayList<>();

  @Default
  @JsonProperty("serviceCharacteristic")
  private List<ServiceCharacteristic> serviceCharacteristics = new ArrayList<>();

  @Default
  @JsonProperty("serviceRelationship")
  private List<ServiceRelationship> serviceRelationships = new ArrayList<>();
}

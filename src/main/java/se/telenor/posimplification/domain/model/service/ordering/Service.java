package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.Builder.Default;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class Service {

  private Long id;

  private String name;

  private String state;

  @Default
  @JsonProperty("relatedParty")
  private List<RelatedPartyRef> relatedPartyList = new ArrayList<>();

  @JsonProperty("serviceSpecification")
  private ServiceSpecificationRef serviceSpecificationRef;

  @Default
  @JsonProperty("serviceCharacteristic")
  private List<ServiceCharacteristic> serviceCharacteristics = new ArrayList<>();

  @Default
  @JsonProperty("serviceRelationship")
  private List<ServiceRelationship> serviceRelationships = new ArrayList<>();

  @Default
  @JsonProperty("supportingResource")
  private List<ResourceReference> supportingResources = new ArrayList<>();
}

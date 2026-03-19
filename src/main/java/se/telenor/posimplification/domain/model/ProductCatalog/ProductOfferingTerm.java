package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductOfferingTerm {

  @JsonProperty("description")
  private String description;

  @JsonProperty("duration")
  private Duration duration;

  @JsonProperty("name")
  private String name;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("validFor")
  private ValidFor validFor;
}
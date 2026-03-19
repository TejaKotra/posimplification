package se.telenor.posimplification.domain.model.resource.catalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Feature {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("version")
  private String version;

  @JsonProperty("name")
  private String name;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("isBundle")
  private Boolean isBundle;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("isEnabled")
  private Boolean isEnabled;
}

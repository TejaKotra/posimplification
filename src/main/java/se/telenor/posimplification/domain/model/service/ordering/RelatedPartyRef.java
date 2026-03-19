package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@ToString
public class RelatedPartyRef {

  @JsonProperty("id")
  private String id;

  @JsonProperty("href")
  private String href;

  @JsonProperty("role")
  private String role;

  @JsonProperty("name")
  private String name;

  @JsonProperty("@referredType")
  private String referredType;
}

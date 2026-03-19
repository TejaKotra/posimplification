package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class RelatedChannel {

  private String id;
  private String href;
  private String role;
  private String name;
  @JsonProperty("@type")
  private String type;
  @JsonProperty("@referredType")
  private String referredType;
}

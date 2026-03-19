package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Place {

  private String id;
  private String href;
  private String name;
  private String role;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@referredType")
  private String referredType;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

}

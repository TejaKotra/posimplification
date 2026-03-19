package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductCharacteristic {

  private String name;
  private String value;

  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;
}
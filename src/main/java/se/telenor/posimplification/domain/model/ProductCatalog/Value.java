
package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter

public class Value {

  @JsonProperty
  private String object;

}

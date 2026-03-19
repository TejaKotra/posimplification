package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductSpecificationRef {

  private String id;
  private String href;
  private String version;
  private String name;

  @JsonProperty("@referredType")
  private String referredType;

  private TargetResourceSchema targetResourceSchema;
}

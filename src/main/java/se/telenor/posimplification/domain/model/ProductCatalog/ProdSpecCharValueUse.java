package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProdSpecCharValueUse {

  @JsonProperty("description")
  private String description;

  @JsonProperty("maxCardinality")
  private Long maxCardinality;

  @JsonProperty("minCardinality")
  private Long minCardinality;

  @JsonProperty("name")
  private String name;

  @JsonProperty("productSpecCharacteristicValue")
  @Builder.Default
  private List<ProductSpecCharacteristicValue> productSpecCharacteristicValueList = new ArrayList<>();

  @JsonProperty("productSpecification")
  private ProductSpecificationRef productSpecificationRef;

  @JsonProperty("validFor")
  private ValidFor validFor;

  @JsonProperty("valueType")
  private String valueType;

}

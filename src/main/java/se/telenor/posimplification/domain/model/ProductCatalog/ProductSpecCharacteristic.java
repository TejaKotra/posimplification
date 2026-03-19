package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ProductSpecCharacteristic {

  @JsonProperty("id")
  private String id;

  @JsonProperty("name")
  private String name;

  @JsonProperty("description")
  private String description;

  @JsonProperty("valueType")
  private String valueType;

  @JsonProperty("configurable")
  private Boolean configurable;

  @JsonProperty("validFor")
  private TimePeriod validFor;

  @JsonProperty("minCardinality")
  private int minCardinality;

  @JsonProperty("maxCardinality")
  private int maxCardinality;

  @JsonProperty("isUnique")
  private Boolean isUnique;

  @JsonProperty("regex")
  private String regex;

  @JsonProperty("extensible")
  private Boolean extensible;

  @JsonProperty("productSpecCharacteristicValues")
  @Builder.Default
  private List<ProductSpecCharacteristicValue> productSpecCharacteristicValues = new ArrayList<>();

}

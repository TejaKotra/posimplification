package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class RealizingResource {

  private String id;

  @JsonProperty("@referredType")
  private String referredType;

  @JsonIgnore
  @Setter
  private String specificationId;

}

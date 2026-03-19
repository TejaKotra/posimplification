package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class QualificationRef {

  private String id;
  private String href;
  private Long qualificationItemId;

  @JsonProperty("@referredType")
  private String referredType;

}

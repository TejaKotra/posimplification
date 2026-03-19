package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonInclude(Include.NON_EMPTY)
public class CancelResourceOrderRelationship {

  @JsonProperty("id")
  private String cancelProductOrderId;

  @JsonProperty("href")
  private String href;

  @JsonProperty("type")
  private String type;

  @JsonProperty("@referredType")
  private String referredType;
}

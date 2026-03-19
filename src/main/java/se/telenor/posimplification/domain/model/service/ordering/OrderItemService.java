package se.telenor.posimplification.domain.model.service.ordering;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
public class OrderItemService {

  @JsonProperty("serviceInvId")
  private String serviceInvId;

  @JsonProperty("serviceSpecificationId")
  private String serviceSpecificationId;

}
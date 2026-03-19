package se.telenor.posimplification.domain.model.resource.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.Builder.Default;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@Validated
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceOrderRef {

  private String id;
  @Valid
  @Default
  @JsonProperty("orderItem")
  private List<ResourceOrderItemRef> resourceOrderItemRefList = new ArrayList<>();

}

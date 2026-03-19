package se.telenor.posimplification.domain.model.resource.order;

import lombok.*;
import org.springframework.validation.annotation.Validated;

import javax.validation.constraints.NotNull;

@Getter
@Builder
@Validated
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ResourceOrderItemRef {

  @NotNull
  private String id;

}

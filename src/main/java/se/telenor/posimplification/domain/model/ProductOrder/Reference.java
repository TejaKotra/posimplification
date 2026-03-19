package se.telenor.posimplification.domain.model.ProductOrder;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Reference {
  @NotNull
  private String id;
  private String type;
  private String object;
}
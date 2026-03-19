package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PartyRole;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class RelatedPartyRef {

  @NotNull
  private String id;
  private String href;
  @NotNull
  private PartyRole role;
  private String name;
  @NotNull
  @JsonProperty("@referredType")
  private String referredType;
}

package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Validated
public class RelatedChannel {

  @NotBlank
  private String id;
  private String href;
  private String role;
  private String name;
  @JsonProperty("@type")
  private String type;
  @JsonProperty("@referredType")
  private String referredType;
}

package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.Builder.Default;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@Validated
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ProductOrderRef {

  @NotNull
  private String id;
  private String href;
  private String name;
  @JsonProperty("@referredType")
  private String referredType;

  @Valid
  @Default
  @JsonProperty("orderItem")
  private List<OrderItemRef> orderItemRefList = new ArrayList<>();

}

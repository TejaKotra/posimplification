package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.math.BigDecimal;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class Price {
  @JsonProperty("taxIncludedAmount")
  private Money taxIncludedAmount;

  @JsonProperty("dutyFreeAmount")
  private Money dutyFreeAmount;

  @JsonProperty("percentage")
  private BigDecimal percentage;

  @JsonProperty("taxRate")
  private BigDecimal taxRate;

  @JsonProperty("@type")
  private String type;

  @JsonProperty("@schemaLocation")
  private String schemaLocation;

}


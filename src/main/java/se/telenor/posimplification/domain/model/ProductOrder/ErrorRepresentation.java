package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorRepresentation {

  private int code;
  private String reason;
  private String message;
  private String status;
  private String referenceError;
  @JsonProperty("@type")
  private String type;
  @JsonProperty("@schemaLocation")
  private String schemaLocation;
  @Builder.Default
  @JsonProperty("productOrderError")
  private List<ProductOrderError> productOrderErrorList = new ArrayList<>();
}

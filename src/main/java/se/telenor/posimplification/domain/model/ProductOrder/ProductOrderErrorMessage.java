package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.LocalDateTime;

@ApiModel(description = "A ProductOrderErrorMessage represents an error that causes a status change in a"
    + " service order item.")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductOrderErrorMessage {

  @ApiModelProperty(value = "Error code.")
  @JsonProperty("code")
  private int code;

  @ApiModelProperty(value = "More details and corrective actions related to the error.")
  @JsonProperty("message")
  private String message;

  @ApiModelProperty(value = "Explanation of the reason for the error.")
  @JsonProperty("reason")
  private String reason;

  @ApiModelProperty(value = "URI of documentation describing the error.")
  @JsonProperty("referenceError")
  private String referenceError;

  @ApiModelProperty(value = "Error code extension like sys-ABC-2001.")
  @JsonProperty("status")
  private String status;

  @ApiModelProperty(value = "Date when the error happened.")
  @JsonProperty("timestamp")
  @JsonFormat(pattern = OrderDateTimeConstants.DATE_TIME_PATTERN)
  private LocalDateTime timestamp;
}
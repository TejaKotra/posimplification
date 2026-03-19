package se.telenor.posimplification.domain.model.ProductOrder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ConditionalOrderPrice {

    @JsonProperty("id")
    private String id;
    private String name;
    private Boolean isSelected;
    private Boolean isVisible;
    private Price price;
    private String action;
}

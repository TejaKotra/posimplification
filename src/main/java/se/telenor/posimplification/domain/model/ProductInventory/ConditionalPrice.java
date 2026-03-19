package se.telenor.posimplification.domain.model.ProductInventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ConditionalPrice {

    @JsonProperty("id")
    private String id;
    private String name;
    private Boolean isSelected;
    private Boolean isVisible;
    private Price price;
    private String action;
}

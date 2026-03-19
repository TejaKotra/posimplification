
package se.telenor.posimplification.domain.model.ProductCatalog;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class BundledProductOffering {

  @JsonProperty("bundledProdOfferOption")
  private BundledProdOfferOption bundledProdOfferOption;

  @JsonProperty("href")
  private String href;

  @JsonProperty("id")
  private String id;

  @JsonProperty("lifecycleStatus")
  private String lifecycleStatus;
  @JsonProperty("name")
  private String name;

  @JsonProperty("@referredType")
  private String referredType;

}

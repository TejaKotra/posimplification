package se.telenor.posimplification.domain.model.ProductOrder;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Promotion {

  private String promotionId;
  private String patternId;
  private Long actionId;
  private Voucher voucher;
}

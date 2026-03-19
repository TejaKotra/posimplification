package se.telenor.posimplification.domain.components.productOrder;


import com.google.common.base.Strings;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PaymentType;

import java.util.Objects;

/**
 * This component helps us identify if payment type of an order item is upfront or installment
 */

@Component
public class OrderItemTypeComponent {

    public boolean isPaymentUpFrontItem(OrderItem item) {
        return item.getPaymentRefList().stream().filter((payment) -> {
            return PaymentType.UPFRONT == payment.getType();
        }).anyMatch((payment) -> {
            return StringUtils.isNotBlank(payment.getId());
        });
    }

    public boolean isPaymentTypeInstallment(OrderItem item) {
        return item.getPaymentRefList().stream().filter((payment) -> {
            return PaymentType.INSTALLMENT == payment.getType();
        }).anyMatch((payment) -> {
            return StringUtils.isNotBlank(payment.getId());
        });
    }

    public boolean isVoucherDiscountItem(OrderItem orderItem) {
        if (orderItem.getOrderItemRelationshipList() == null || orderItem.getOrderItemRelationshipList().isEmpty()) {
            return false;
        }
        if (orderItem.getPromotions() == null || orderItem.getPromotions().isEmpty()) {
            return false;
        }
        if (orderItem.getItemPriceList() == null || orderItem.getItemPriceList().isEmpty()) {
            return false;
        }

        boolean hasVoucherCode = orderItem.getPromotions().stream()
                .filter(Objects::nonNull)
                .anyMatch(promo ->
                        promo.getVoucher() != null &&
                                !Strings.isNullOrEmpty(promo.getVoucher().getVoucherCode())
                );

        boolean isOneTimeDiscount = orderItem.getItemPriceList().stream()
                .filter(Objects::nonNull)
                .anyMatch(orderPrice -> "ONE TIME".equals(orderPrice.getPriceType()));

        return hasVoucherCode && isOneTimeDiscount;
    }
}

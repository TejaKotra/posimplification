package se.telenor.posimplification.domain.components.productInventory;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.components.productOrder.OrderDateTimeHelperComponent;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderPrice;
import se.telenor.posimplification.domain.model.ProductOrder.OrderTerm;
import se.telenor.posimplification.domain.model.ProductOrder.Quantity;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;

@Component
public class ProductTerminationDateCalculator {

    public ZonedDateTime getProductTerminationDate(OrderItem orderItem, ZonedDateTime startDate) {
        Optional<Quantity> durationByOrderTermType = this.getDurationByOfferingTermType(orderItem);
        Optional<Long> optionalRecurringChargePeriodLength = this.getOptionalRecurringChargePeriodLength(orderItem);
        ZonedDateTime terminationDateByOrderTerm = null;
        ZonedDateTime terminationDateByRecurringChargePeriodLength = null;
        if (durationByOrderTermType.isPresent() && startDate != null) {
            terminationDateByOrderTerm = OrderDateTimeHelperComponent.calculateDateBasedOnDuration(startDate, durationByOrderTermType.get().getUnit(),durationByOrderTermType.get().getValue().longValue());
        }

        if (optionalRecurringChargePeriodLength.isPresent() && startDate != null) {
            terminationDateByRecurringChargePeriodLength = startDate.plusMonths((Long)optionalRecurringChargePeriodLength.get());
        }

        return OrderDateTimeHelperComponent.max(terminationDateByOrderTerm, terminationDateByRecurringChargePeriodLength);
    }

    private Optional<Quantity> getDurationByOfferingTermType(OrderItem orderItem) {
        return orderItem.getItemTermList().stream().filter(
                        term -> term.getType().equals("Duration") &&
                        term.getDuration().getValue()!=null &&
                        term.getDuration().getValue().intValue()>0
                ).
        map(OrderTerm::getDuration).findFirst();
    }

    private Optional<Long> getOptionalRecurringChargePeriodLength(OrderItem orderItem) {
        return orderItem.getItemPriceList().stream().filter((itemPrice) -> {
            return "MONTHLY".equalsIgnoreCase(itemPrice.getRecurringChargePeriod());
        }).map(OrderPrice::getRecurringChargePeriodLength).filter(Objects::nonNull).filter((recurringChargePeriodLength) -> {
            return recurringChargePeriodLength > 0L;
        }).findFirst();
    }


}

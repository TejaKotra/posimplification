package se.telenor.posimplification.domain.components.productOrder;

import lombok.Generated;
import se.telenor.posimplification.domain.model.ProductInventory.ProductStatus;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Optional;

public class OrderDateTimeHelperComponent {
    private static final String MONTH_TURN = "monthTurn";
    private static final String MONTH = "month";
    private static final String DAY_TURN = "dayTurn";
    private static final String DAY = "day";

    public static String formatZonedDateTimeToISO8601(String dateTimeString) {
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(dateTimeString);
        return zonedDateTime.format(getDateTimeFormatter());
    }

    public static ZonedDateTime getCurrentStockholmZonedDateTime(Clock clock) {
        return ZonedDateTime.ofInstant(clock.instant(), OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID);
    }

    public static ZonedDateTime setTimeToEndOfDay(ZonedDateTime zonedDateTime) {
        return zonedDateTime.withHour(23).withMinute(59).withSecond(59).withNano(0);
    }

    public static ZonedDateTime setTimeToStartOfDay(ZonedDateTime zonedDateTime) {
        return zonedDateTime.withHour(0).withMinute(0).withSecond(0).withNano(0);
    }

    public static ZonedDateTime setDayToEndOfMonth(ZonedDateTime zonedDateTime) {
        return zonedDateTime.with(TemporalAdjusters.lastDayOfMonth());
    }

    public static ZonedDateTime setDayToFirstOfNextMonth(ZonedDateTime zonedDateTime) {
        return zonedDateTime.with(TemporalAdjusters.firstDayOfNextMonth());
    }

    public static ZonedDateTime setDayAndTimeToStartOfNextMonth(ZonedDateTime zonedDateTime) {
        ZonedDateTime firstDayOfNextMonth = setDayToFirstOfNextMonth(zonedDateTime);
        return setTimeToStartOfDay(firstDayOfNextMonth);
    }

    public static ZonedDateTime setDayAndTimeToEndOfMonth(ZonedDateTime zonedDateTime) {
        ZonedDateTime endOfMonthDate = setDayToEndOfMonth(zonedDateTime);
        return setTimeToEndOfDay(endOfMonthDate);
    }

    public static ZonedDateTime max(ZonedDateTime zonedDateTimeOne, ZonedDateTime zonedDateTimeTwo) {
        if (zonedDateTimeTwo == null) {
            return zonedDateTimeOne;
        } else if (zonedDateTimeOne == null) {
            return zonedDateTimeTwo;
        } else {
            return zonedDateTimeOne.isAfter(zonedDateTimeTwo) ? zonedDateTimeOne : zonedDateTimeTwo;
        }
    }

    public static ZonedDateTime convertLocalDateToZonedDateTimeAtMidnight(LocalDate localDate) {
        return localDate.atTime(LocalTime.MIDNIGHT).atZone(OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID);
    }

    public static ZonedDateTime calculateDateBasedOnDuration(ZonedDateTime now, String unit, Long amount) {
        ZonedDateTime dayTurnDateTime;
        if ("monthTurn".equals(unit)) {
            dayTurnDateTime = now.plusMonths(amount);
            dayTurnDateTime = setDayToEndOfMonth(dayTurnDateTime);
            return setTimeToEndOfDay(dayTurnDateTime);
        } else if ("month".equals(unit)) {
            return now.plusMonths(amount);
        } else if ("dayTurn".equals(unit)) {
            dayTurnDateTime = now.plusDays(amount);
            return setTimeToEndOfDay(dayTurnDateTime);
        } else if ("day".equals(unit)) {
            return now.plusDays(amount);
        } else {
            throw new IllegalStateException("Incorrect type of duration units with name " + unit + " in productOfferingTerm. Could not calculate expiration date.");
        }
    }

    public static DateTimeFormatter getDateTimeFormatter() {
        return DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss[.SSS][XXX]");
    }

    public static ZonedDateTime setDayToFirstOfMonth(ZonedDateTime zonedDateTime) {
        return setTimeToStartOfDay(zonedDateTime.with(TemporalAdjusters.firstDayOfMonth()));
    }

    public static ZonedDateTime getDateBasedProductStatus(ZonedDateTime zonedDateTime, ProductStatus productStatus) {
        return (ZonedDateTime) Optional.ofNullable(zonedDateTime).filter((date) -> {
            return ProductStatus.PENDING_ACTIVE == productStatus;
        }).map((date) -> {
            return date.plusYears(50L);
        }).orElse(zonedDateTime);
    }

    @Generated
    private OrderDateTimeHelperComponent() {
    }
}

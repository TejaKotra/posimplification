package se.telenor.posimplification.domain.components.productInventory;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductInventory.*;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.OrderPrice;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class OrderItemPriceToProductPriceMapper {

    public List<ProductPrice> createProductPrices(OrderItem orderItem, ZonedDateTime startDate){
        List<ProductPrice> productPriceList = new ArrayList<>();
        List<OrderPrice> orderItemPrices = orderItem.getItemPriceList();
        if(orderItemPrices!=null) {
            orderItemPrices.forEach(itemPrice -> {
                productPriceList.add(createProductPrice(itemPrice, startDate));
                itemPrice.getPriceAlterationList().forEach(priceAlteration -> productPriceList.add(createProductPriceFromPriceAlteration(priceAlteration, startDate)));
            });
        }

        return productPriceList;
    }

    private ProductPrice createProductPriceFromPriceAlteration(se.telenor.posimplification.domain.model.ProductOrder.PriceAlteration priceAlteration, ZonedDateTime startDate) {
        Price price = orderPriceToProductPriceMapper(priceAlteration.getPrice());

        ZonedDateTime priceStartDate = priceAlteration.getValidFor().getStartDateTime() != null ? priceAlteration.getValidFor().getStartDateTime() : startDate;

        ProductPrice productPrice = ProductPrice.builder()
                .id(priceAlteration.getProductOfferingPrice().getId())
                .name(priceAlteration.getName())
                .description(priceAlteration.getDescription())
                .priceType(priceAlteration.getPriceType())
                .recurringChargePeriod(priceAlteration.getRecurringChargePeriod())
                .unitOfMeasure(priceAlteration.getUnitOfMeasure())
                .type("one_price")
                .price(price)
                .priceAlteration(List.of(createPriceAlteration(priceStartDate,priceAlteration.getValidFor().getEndDateTime(), priceAlteration.getPriceType(), priceAlteration.getRecurringChargePeriod(),priceAlteration.getApplicationDuration())))
                .build();

        return productPrice;
    }

    private Price orderPriceToProductPriceMapper(se.telenor.posimplification.domain.model.ProductOrder.Price orderPrice) {
        Money dutyFreeAmount = Money.builder().
                unit(orderPrice.getDutyFreeAmount().getUnit())
                .value(orderPrice.getDutyFreeAmount().getValue().toString())
                .build();
        Money taxIncludedAmount = Money.builder().
                unit(orderPrice.getTaxIncludedAmount().getUnit())
                .value(orderPrice.getTaxIncludedAmount().getValue().toString())
                .build();
        Price price = Price.builder()
                .dutyFreeAmount(dutyFreeAmount)
                .taxIncludedAmount(taxIncludedAmount)
                .percentage(orderPrice.getPercentage())
                .build();

        return price;
    }

    private ProductPrice createProductPrice(OrderPrice orderItemPrice, ZonedDateTime startDate){

        Price price = orderPriceToProductPriceMapper(orderItemPrice.getPrice());

        ConditionalPrice conditionalPrice = null;
        if(orderItemPrice.getConditionalPrice()!=null) {
            conditionalPrice = ConditionalPrice.builder()
                    .id(orderItemPrice.getConditionalPrice().getId())
                    .build();
        }
        ZonedDateTime priceStartDate = orderItemPrice.getValidFor()!=null && orderItemPrice.getValidFor().getStartDateTime() != null ? orderItemPrice.getValidFor().getStartDateTime() : startDate;

        ProductPrice productPrice = ProductPrice.builder()
                .id(orderItemPrice.getProductOfferingPrice().getId())
                .name(orderItemPrice.getName())
                .description(orderItemPrice.getDescription())
                .priceType(orderItemPrice.getPriceType())
                .recurringChargePeriod(orderItemPrice.getRecurringChargePeriod())
                .unitOfMeasure(orderItemPrice.getUnitOfMeasure())
                .type("one_price")
                .price(price)
                .priceAlteration(List.of(createPriceAlteration(priceStartDate,orderItemPrice.getValidFor()!=null?orderItemPrice.getValidFor().getEndDateTime():null, orderItemPrice.getPriceType(),orderItemPrice.getRecurringChargePeriod(), orderItemPrice.getRecurringChargePeriodLength())))
                //In POS first entry in conditonal price list from dborderitem is mapped into order item. So, we are not checking if it is delete or not.
                // in POP, we are taking in entire list from dborderitem and excluding delete actions cpp and taking first entry from remaining list
                .conditionalPrice(conditionalPrice)
                .build();

        return productPrice;

    }

    private PriceAlteration createPriceAlteration(ZonedDateTime startDate, ZonedDateTime endDate, String priceType, String recurringChargePeriod, Long recurringChargePeriodLength){
        Long applicationDuration = recurringChargePeriodLength;
        ZonedDateTime priceEndDate = endDate != null ? endDate : this.getEndDate(startDate, applicationDuration, priceType, recurringChargePeriod);
        TimePeriod timePeriod = TimePeriod.builder().startDate(startDate).endDate(priceEndDate).build();
        return PriceAlteration.builder().validFor(timePeriod).type("priceValidityPeriod").build();
    }

    private ZonedDateTime getEndDate(ZonedDateTime startDate, Long applicationDuration, String priceType, String recurringChargePeriod) {
        return Objects.nonNull(startDate) && this.shouldCreateEndDate(applicationDuration, priceType, recurringChargePeriod) ? startDate.plusMonths(applicationDuration) : null;
    }

    private boolean shouldCreateEndDate(Long applicationDuration, String priceType, String recurringChargePeriod) {
        boolean hasApplicationDuration = applicationDuration != null && applicationDuration > 0L;
        boolean isRecurringMonthly = "RECURRING".equals(priceType) && "MONTHLY".equals(recurringChargePeriod);
        return hasApplicationDuration && isRecurringMonthly;
    }
}

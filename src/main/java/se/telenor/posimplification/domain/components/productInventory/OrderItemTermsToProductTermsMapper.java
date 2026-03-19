package se.telenor.posimplification.domain.components.productInventory;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.components.productOrder.OrderDateTimeHelperComponent;
import se.telenor.posimplification.domain.model.ProductInventory.ProductTerm;
import se.telenor.posimplification.domain.model.ProductInventory.Quantity;
import se.telenor.posimplification.domain.model.ProductInventory.TimePeriod;
import se.telenor.posimplification.domain.model.ProductOrder.Duration;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class OrderItemTermsToProductTermsMapper {

    public List<ProductTerm> createProductTerm(OrderItem orderItem, ZonedDateTime startDate, ZonedDateTime priceStartDate, ZonedDateTime contractActivationDate){
        List<ProductTerm> productTerms = new ArrayList<>();

        if(orderItem.getProduct().getProductTermList()!=null && !orderItem.getProduct().getProductTermList().isEmpty()){

            for (se.telenor.posimplification.domain.model.ProductOrder.ProductTerm termFromItem: orderItem.getProduct().getProductTermList()
                 ) {
                ProductTerm.ProductTermBuilder productTermBuilder = ProductTerm.builder();
                TimePeriod.TimePeriodBuilder validForBuilder = TimePeriod.builder();
                if (termFromItem.getDuration().getAmount() != null && termFromItem.getDuration().getAmount() > 0L) {
                    Duration duration = Duration.builder().amount(termFromItem.getDuration().getAmount()).unit(termFromItem.getDuration().getUnit()).build();
                    ZonedDateTime activationDate = contractActivationDate != null ? contractActivationDate : priceStartDate;
                    validForBuilder.startDate(priceStartDate);
                    validForBuilder.endDate(OrderDateTimeHelperComponent.calculateDateBasedOnDuration(activationDate, duration.getUnit(), duration.getAmount()));
                    se.telenor.posimplification.domain.model.ProductInventory.Quantity quantity = Quantity.builder().amount(BigDecimal.valueOf(duration.getAmount())).units(duration.getUnit()).build();
                    productTermBuilder.duration(quantity);
                } else {
                    validForBuilder.startDate(termFromItem.getValidFor().getStartDateTime());
                    validForBuilder.endDate(termFromItem.getValidFor().getEndDateTime());
                }

                productTerms.add(productTermBuilder.validFor(validForBuilder.build()).type(termFromItem.getType()).name(termFromItem.getName()).build());
            }
        }

        return productTerms;
    }
}

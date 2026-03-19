package se.telenor.posimplification.domain.model.ProductCatalog;

import java.util.List;

public interface ProductOfferingPriceAdapter {
    List<? extends ProductOfferingPriceCondition> getConditionList();

    String getId();

    String getName();

    String getDescription();

    String getPriceType();

    String getUnitOfMeasure();

    Long getApplicationDuration();

    String getRecurringChargePeriod();
}

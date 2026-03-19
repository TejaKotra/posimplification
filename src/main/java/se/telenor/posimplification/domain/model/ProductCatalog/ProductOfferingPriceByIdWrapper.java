package se.telenor.posimplification.domain.model.ProductCatalog;

import java.util.List;

public class ProductOfferingPriceByIdWrapper implements ProductOfferingPriceAdapter {
    private final ProductOfferingPriceById productOfferingPrice;

    public ProductOfferingPriceByIdWrapper(ProductOfferingPriceById productOfferingPrice) {
        this.productOfferingPrice = productOfferingPrice;
    }

    public List<? extends ProductOfferingPriceCondition> getConditionList() {
        return productOfferingPrice.getProductOfferingPriceConditionList();
    }

    public String getId() {
        return productOfferingPrice.getId();
    }

    public String getName() {
        return productOfferingPrice.getName();
    }

    public String getDescription() {
        return productOfferingPrice.getDescription();
    }

    public String getPriceType() {
        return productOfferingPrice.getPriceType();
    }

    public String getUnitOfMeasure() {
        return productOfferingPrice.getUnitOfMeasure().getUnit();
    }

    public Long getApplicationDuration() {
        return productOfferingPrice.getApplicationDuration();
    }

    public String getRecurringChargePeriod() {
        return productOfferingPrice.getRecurringChargePeriod();
    }
}

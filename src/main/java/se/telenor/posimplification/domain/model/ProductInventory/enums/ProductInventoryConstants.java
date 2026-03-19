package se.telenor.posimplification.domain.model.ProductInventory.enums;

import lombok.Generated;

import java.util.List;

public class ProductInventoryConstants {
    public static final String REFERRED_TYPE_PRODUCT_ADDON_OFFERING = "ProductAddonOffering";
    public static final String REFERRED_TYPE_PRODUCT_OFFERING = "ProductOffering";
    public static final String RELATIONSHIP_TYPE_CONTRACT = "contract";
    public static final String RELATIONSHIP_TYPE_REQUIRES = "REQUIRES";
    public static final String RELATIONSHIP_TYPE_REQUIRED_BY = "REQUIRED_BY";
    public static final String RELATIONSHIP_TYPE_ADDON_OFFER = "ADDON_OFFER";
    public static final String RELATIONSHIP_TYPE_BUNDLED_OFFERING = "BUNDLED_OFFERING";
    public static final String RELATIONSHIP_TYPE_HAS_BUNDLED_OFFERING = "HAS_BUNDLED_OFFERING";
    public static final String RELATIONSHIP_TYPE_FAMILY_MASTER = "familyMember";
    public static final String RELATIONSHIP_TYPE_FAMILY_MEMBER = "familyMaster";
    public static final String CONTRACT_TYPE = "contract";
    public static final String PRODUCT_TYPE_PRODUCT = "product";
    public static final String RELATIONSHIP_TYPE_MAIN_PRODUCT = "mainProduct";
    public static final String ADDON_PREFIX = "A";
    public static final String CONTRACT_PREFIX = "co_";
    public static final String RECURRING_CHARGE_PERIOD_MONTHLY = "MONTHLY";
    public static final String PRICE_VALIDITY_PERIOD = "priceValidityPeriod";
    public static final String ONE_PRICE = "one_price";
    public static final Long DAYS_BEFORE_PROVISIONING_STARTS = 0L;
    public static final Long DAYS_BEFORE_COMPENSATION_PRICE_STARTS = 1L;
    public static final String ORDER_ITEM_TERM_TYPE_LAST_BILLING_DATE = "LastBillingDateTerm";
    public static final String ORDER_ITEM_TERM_TYPE_SERVICE_EXECUTION_DATE = "ServiceExecutionTerm";
    public static final String DATE_TIME_TERM = "DateTimeTerm";
    public static final String PRICE_ALTERATION_TYPE_PRICE_VALIDITY_PERIOD = "priceValidityPeriod";
    public static final String PRODUCT_CHARACTERISTIC_INSTALLMENT_ID = "installmentID";
    public static final String PRICE_TYPE_ONE_TIME = "ONE_TIME";
    public static final String PRICE_ONE_TIME = "ONE TIME";
    public static final int ADD_NUMBER_OF_YEARS = 50;
    public static final List<String> VALID_ORDER_ITEM_TERM_TYPES = List.of("LastBillingDateTerm", "ServiceExecutionTerm");

    @Generated
    private ProductInventoryConstants() {
    }
}

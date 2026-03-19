package se.telenor.posimplification.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderRelationshipConstants {

    public static final String RELATIONSHIP_TYPE_CHILD = "child";
    public static final String RELATIONSHIP_TYPE_PARENT = "parent";
    public static final String RELATIONSHIP_TYPE_CROSS_REF = "cross-ref";
    public static final String RELATIONSHIP_TYPE_TRANSFER_FROM = "transferFrom";
    public static final String RELATIONSHIP_TYPE_PROCESSING_BLOCKED_BY = "processingBlockedBy";
    public static final String RELATIONSHIP_TYPE_MSISDN_PORTING = "MSISDNPorting";
    public static final String RELATIONSHIP_TYPE_FIXED_NUMBER_PORTING = "FixedNumberPorting";
    public static final String REFERRED_TYPE_PRODUCT_ORDER = "ProductOrder";
    public static final String REFERRED_TYPE_SERVICE_ORDER = "ServiceOrder";
    public static final String REFERRED_TYPE_RESOURCE_ORDER = "ResourceOrder";
    public static final String REFERRED_TYPE_CANCEL_RESOURCE_ORDER = "CancelResourceOrder";
    public static final String REFERRED_TYPE_CANCEL_PRODUCT_ORDER = "CancelProductOrder";
    public static final String REFERRED_TYPE_PRODUCT_ORDER_ITEM = "ProductOrderItem";
}

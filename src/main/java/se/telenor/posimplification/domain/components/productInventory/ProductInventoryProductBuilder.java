package se.telenor.posimplification.domain.components.productInventory;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductInventory.*;
import se.telenor.posimplification.domain.model.ProductInventory.enums.ProductInventoryConstants;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;

import java.time.ZonedDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class ProductInventoryProductBuilder {

    private OrderItemToProductRelationshipMapper relationshipMapper;
    private OrderItemPriceToProductPriceMapper priceMapper;
    private OrderItemToProductPartyRefMapper partyRefMapper;
    private OrderItemToProductCharacteristicsMapper characteristicsMapper;


    /**
     * This class creates a product inventory product based on contents in order item
     * There should not be any external context in this component.
     * This should remain plain and simple. Any customization required should be handled in core logic in service layer
     * Termination date, activation date, contract start date, prices, terms
     * * Above mentioned fields should be mapped from item action specific processors for each group
     * Prices and terms are conditional mappings
     * dates are calculated differently for each product category and group
     */

    public ProductInventoryProductBuilder(){
        this.relationshipMapper = new OrderItemToProductRelationshipMapper();
        this.priceMapper = new OrderItemPriceToProductPriceMapper();
        this.partyRefMapper = new OrderItemToProductPartyRefMapper();
        this.characteristicsMapper = new OrderItemToProductCharacteristicsMapper();
    }

    public Product buildProductInventoryProduct(ProductOrder productOrder, Map<String, OrderItem> itemsById, OrderItem orderItem){
        return Product.builder()
                .status(ProductStatus.CREATED)
                .startDate(ZonedDateTime.now(OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID).plusDays(ProductInventoryConstants.DAYS_BEFORE_PROVISIONING_STARTS))
                .productRelationshipList(relationshipMapper.createProductRelationship(itemsById, orderItem))
                .productCharacteristicList(characteristicsMapper.createProductCharacteristics(orderItem))
                .productOrderRefList(List.of(getProductOrderRef(productOrder, orderItem)))
                .relatedPartyList(partyRefMapper.createProductPartyRef(productOrder))
                .billingAccountRefList(getBillingAccountRef(orderItem))
                .productSpecification(ProductSpecification.builder().id(orderItem.getProduct().getProductSpecification().getId()).build())
                .description(orderItem.getProduct().getDescription())
                .realizingResourceList(createRealizingResourceListFromItem(orderItem))
                .realizingServiceList(createRealizingServiceListFromItem(orderItem))
                .placeList(createPlaceList(orderItem))
                .payment(createProductPayment(orderItem))
                .build();


    }

    private ProductOrderRef getProductOrderRef(ProductOrder productOrder,OrderItem orderItem) {
        return ProductOrderRef.builder().id(String.valueOf(productOrder.getId())).orderItemId(orderItem.getId()).orderItemAction(orderItem.getAction().name()).build();
    }

    private List<BillingAccountRef> getBillingAccountRef(OrderItem orderItem){
        if (orderItem.getBillingAccount()!=null && orderItem.getBillingAccount().getId() != null) {
            BillingAccountRef billingAccountRef = BillingAccountRef.builder().id(orderItem.getBillingAccount().getId()).build();
            return Collections.singletonList(billingAccountRef);
        } else {
            return List.of();
        }
    }

    private List<RealizingResource> createRealizingResourceListFromItem(OrderItem item){
        List<RealizingResource> realizingResources = new ArrayList<>();

        item.getProduct().getRealizingResourcesList().forEach(realizingResource ->
                realizingResources.add(RealizingResource.builder()
                        .id(realizingResource.getId())
                        .referredType(realizingResource.getReferredType())
                        .build())
        );

        return realizingResources;
    }

    private List<RealizingService> createRealizingServiceListFromItem(OrderItem item){
        List<RealizingService> realizingServices = new ArrayList<>();

        item.getProduct().getRealizingServicesList().forEach(realizingService ->
                realizingServices.add(RealizingService.builder()
                        .id(realizingService.getId())
                        .referredType(realizingService.getReferredType())
                        .build())
        );

        return realizingServices;
    }

    private List<Place> createPlaceList(OrderItem orderItem) {
        return (List) Optional.ofNullable(orderItem.getProduct().getPlaceList()).map((placeList) -> {
            return (List)placeList.stream().map((orderPlace) -> {
                return Place.builder().id(orderPlace.getId()).name(orderPlace.getName()).referredType(orderPlace.getReferredType()).role(orderPlace.getRole()).build();
            }).collect(Collectors.toList());
        }).orElseGet(ArrayList::new);
    }

    private List<PaymentRef> createProductPayment(OrderItem orderItem) {
        List<PaymentRef> paymentRefList = new ArrayList<>();
        orderItem.getPaymentRefList().stream().forEach(paymentRefFromOrderItem ->
                paymentRefList.add(PaymentRef.builder().
                        paymentId(paymentRefFromOrderItem.getId()).
                        href(paymentRefFromOrderItem.getHref()).
                        name(paymentRefFromOrderItem.getName()).
                        type(PaymentType.fromString( paymentRefFromOrderItem.getType().name())).
                        tradeInRef(paymentRefFromOrderItem.getTradeInRef()).
                        referredType(paymentRefFromOrderItem.getReferredType()).
                        build())
        );

        return paymentRefList;
    }
}

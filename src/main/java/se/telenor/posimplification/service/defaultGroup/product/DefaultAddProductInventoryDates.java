package se.telenor.posimplification.service.defaultGroup.product;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductInventory.*;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.enums.OrderDateTimeConstants;
import se.telenor.posimplification.integration.client.ProductInventoryClient;
import se.telenor.posimplification.service.dataObjects.PlannedOrderItem;
import se.telenor.posimplification.service.defaultGroup.OrderItemTypePrio;

import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DefaultAddProductInventoryDates {

    @Setter
    private ZonedDateTime startDate;
    private ZonedDateTime priceStartDate;
    private ZonedDateTime contractActivationDate;
    private ZonedDateTime activationDate;

    Product mainProduct = null;

    @Value("${product.order.fca.days.before.price.date.start}")
    private int daysBeforePriceDateStartForFCA;

    private final ProductInventoryClient productInventoryClient;


    public ZonedDateTime getStartDate(){
        if(this.startDate==null) {
            this.startDate = ZonedDateTime.now(OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID);
        }
        return this.startDate;
    }

    public ZonedDateTime getPriceStartDate(PlannedOrderItem plannedOrderItem, ZonedDateTime startDate){

        if (startDate == null || plannedOrderItem == null || plannedOrderItem.getOrderItemTypePrio() == null) {
            return startDate;
        }

        if (!plannedOrderItem.getOrderItemTypePrio().equals(OrderItemTypePrio.BUNDLED_ONLY)) {
            return startDate;
        }

        if (plannedOrderItem.getOrderItemTypePrio().getPriority()>1) {
            return startDate;
        }

        return startDate.plusDays(this.daysBeforePriceDateStartForFCA);
    }

    public ZonedDateTime getContractActivationDate(OrderItem orderItem, ZonedDateTime startDate, Product product) {
        if(orderItem.getProductOffering().getReferredType().contains("Binding")||orderItem.getProductOffering().getName().contains("Binding")){
            Optional<ProductRelationship> mainProductRelation =  product.getProductRelationshipList().stream().filter(relation -> relation.getType().equals("mainProduct")).findFirst();
            if(mainProductRelation.isPresent()){
                String contractId = mainProductRelation.get().getProduct().getId();
                Product contractProduct =
                        productInventoryClient.getProductFromInventory(contractId).orElse(null);

                if (null == contractProduct) {
                    throw new IllegalStateException("Contract product not found for contractId: " + contractId);
                }

                ZonedDateTime contractActivation = contractProduct.getActivated();
                return contractActivation.isAfter(startDate)?contractActivation:startDate;
            } else return startDate;
        } else {
            return startDate;
        }
    }

    public ZonedDateTime getActivationDate(Product product, PlannedOrderItem plannedOrderItem){
        if(plannedOrderItem.getOrderItemTypePrio().getPriority()>1){
            return null;
        }else {
            return getLatestPriceStartDate(product.getProductPriceList());
        }
    }

    public ZonedDateTime getLatestPriceStartDate(List<ProductPrice> productPriceList) {
        return (ZonedDateTime)productPriceList.stream().map(ProductPrice::getPriceAlteration).flatMap(Collection::stream).filter((priceAlteration) -> {
            return "priceValidityPeriod".equals(priceAlteration.getType());
        }).map(PriceAlteration::getValidFor).map(TimePeriod::getStartDate).max(ChronoZonedDateTime::compareTo).orElse(null);
    }

    public ZonedDateTime getContractStartDate(OrderItem orderItem){
        return orderItem.getProduct().getContractStartDate()==null?ZonedDateTime.now(OrderDateTimeConstants.EUROPE_STOCKHOLM_ZONE_ID):orderItem.getProduct().getContractStartDate();
    }


}

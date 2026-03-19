package se.telenor.posimplification.service.defaultGroup.product;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.components.productInventory.OrderItemPriceToProductPriceMapper;
import se.telenor.posimplification.domain.components.productInventory.OrderItemTermsToProductTermsMapper;
import se.telenor.posimplification.domain.components.productInventory.ProductInventoryProductBuilder;
import se.telenor.posimplification.domain.components.productInventory.ProductTerminationDateCalculator;
import se.telenor.posimplification.domain.components.productOrder.OrderItemTypeComponent;
import se.telenor.posimplification.domain.model.ProductInventory.Product;
import se.telenor.posimplification.domain.model.ProductInventory.ProductOfferingRef;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;
import se.telenor.posimplification.service.client.model.ProductInventoryClientModel;
import se.telenor.posimplification.service.dataObjects.PlannedOrderItem;
import se.telenor.posimplification.service.defaultGroup.OrderItemTypePrio;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class DefaultAddProductInventoryRequestBuilder {
    private final ProductInventoryProductBuilder productBuilderComponent;
    private final OrderItemPriceToProductPriceMapper productPriceMapper;
    private final OrderItemTermsToProductTermsMapper termsMapper;
    private final ProductTerminationDateCalculator terminationDateCalculator;
    private final DefaultAddProductInventoryDates inventoryDates;
    private final OrderItemTypeComponent orderItemTypeComponent;


    public Product createProductRequest(ProductInventoryClientModel.ProductCreateReq arg) {

        PlannedOrderItem plannedOrderItem = arg.plannedOrderItem();
        ProductOrder productOrder = arg.productOrder();

        Map<String, OrderItem> itemsById = getItemsById(productOrder, arg.itemIds());
        OrderItem addItem = itemsById.get(plannedOrderItem.getOrderItemId());
        if (!shouldCreateProduct(addItem, itemsById)) {
            return null;
        }

        Product product = productBuilderComponent.buildProductInventoryProduct(
                productOrder,
                itemsById,
                addItem
        );

        Product.ProductBuilder productBuilder = product.toBuilder();

        if (orderItemTypeComponent.isPaymentTypeInstallment(addItem)) {
            productBuilder.payment(null);
        }

        ZonedDateTime startDate = inventoryDates.getStartDate();
        ZonedDateTime priceStartDate = inventoryDates.getPriceStartDate(
                plannedOrderItem,
                startDate
        );

        createProductPrices(addItem, priceStartDate, productBuilder, itemsById, plannedOrderItem);

        ZonedDateTime contractActivationDate = inventoryDates.getContractActivationDate(addItem, startDate, product);
        createProductTerms(addItem, startDate, priceStartDate, contractActivationDate, productBuilder);

        // This is not final logic. There is additional logic for termination date.
        ZonedDateTime terminationDate = terminationDateCalculator.getProductTerminationDate(addItem, startDate);

        productBuilder
                .terminationDate(terminationDate)
                .productOffering(createProductOfferingRef(itemsById, addItem, plannedOrderItem));

        return productBuilder.build();
    }

    private Map<String, OrderItem> getItemsById(ProductOrder productOrder, List<String> itemIds) {

        if (productOrder == null || itemIds == null) {
            return Map.of();
        }

        if (productOrder.getOrderItemList() == null) {
            return Map.of();
        }

        return productOrder.getOrderItemList().stream()
                .filter(orderItem -> itemIds.contains(orderItem.getId()))
                .collect(Collectors.toMap(
                        OrderItem::getId,
                        orderItem -> orderItem
                ));
    }

    private boolean shouldCreateProduct(OrderItem orderItem, Map<String, OrderItem> itemsById) {

        if (orderItem == null) {
            return false;
        }
        if (!ActionType.ADD.equals(orderItem.getAction())) {
            return false;
        }
        if (orderItem.getProduct() == null || orderItem.getProduct().getProductSpecification() == null) {
            return false;
        }
        if (orderItemTypeComponent.isPaymentUpFrontItem(orderItem)) {
            return false;
        }
        if (this.isRelatedtoUpfrontItem(orderItem, itemsById)) {
            return false;
        }
        return !orderItemTypeComponent.isVoucherDiscountItem(orderItem);
    }

    private void createProductPrices(OrderItem orderItem, ZonedDateTime priceStartDate, Product.ProductBuilder productBuilder,
                                     Map<String, OrderItem> itemsById, PlannedOrderItem plannedOrderItem) {
        if (!orderItemTypeComponent.isPaymentTypeInstallment(orderItem)) {
            if (plannedOrderItem != null || plannedOrderItem.getOrderItemTypePrio() != null) {
                if (plannedOrderItem.getOrderItemTypePrio().equals(OrderItemTypePrio.MAIN) ||
                        plannedOrderItem.getOrderItemTypePrio().equals(OrderItemTypePrio.BUNDLED_ONLY)) {
                    OrderItem mainOderItem = itemsById.getOrDefault(plannedOrderItem.getMainItemId(), null);
                    if (mainOderItem != null) {
                        productBuilder.productPriceList(productPriceMapper.createProductPrices(mainOderItem, priceStartDate));
                    }
                } else {
                    productBuilder.productPriceList(productPriceMapper.createProductPrices(orderItem, priceStartDate));
                }
            }
        }
    }

    private void createProductTerms(
            OrderItem orderItem,
            ZonedDateTime startDate,
            ZonedDateTime priceStartDate,
            ZonedDateTime contractActivationDate,
            Product.ProductBuilder productBuilder
    ) {
        productBuilder.productTermList(
                termsMapper.createProductTerm(orderItem, startDate, priceStartDate, contractActivationDate));
    }

    private ProductOfferingRef createProductOfferingRef(Map<String, OrderItem> itemsById,
                                                        OrderItem orderItem,
                                                        PlannedOrderItem plannedOrderItem
    ) {
        if (plannedOrderItem != null || plannedOrderItem.getOrderItemTypePrio() != null) {
            if (plannedOrderItem.getOrderItemTypePrio().equals(OrderItemTypePrio.MAIN) ||
                    plannedOrderItem.getOrderItemTypePrio().equals(OrderItemTypePrio.BUNDLED_ONLY)) {

                OrderItem mainItem = itemsById.get(plannedOrderItem.getMainItemId());
                if (mainItem != null && mainItem.getProductOffering() != null) {
                    return ProductOfferingRef.builder()
                            .id(mainItem.getProductOffering().getId())
                            .referredType(mainItem.getProductOffering().getReferredType())
                            .build();
                }
            } else {

                return ProductOfferingRef.builder()
                        .id(orderItem.getProductOffering().getId())
                        .referredType(orderItem.getProductOffering().getReferredType())
                        .build();
            }
        }

        return ProductOfferingRef.builder()
                .id(orderItem.getProductOffering().getId())
                .referredType(orderItem.getProductOffering().getReferredType())
                .build();
    }

    private boolean isRelatedtoUpfrontItem(OrderItem orderItem, Map<String, OrderItem> itemsById) {
        if (orderItem.getOrderItemRelationshipList().isEmpty()) {
            return false;
        }

        return orderItem.getOrderItemRelationshipList().stream()
                .allMatch(relationship -> orderItemTypeComponent.isPaymentUpFrontItem(itemsById.get(relationship.getId())));
    }
}

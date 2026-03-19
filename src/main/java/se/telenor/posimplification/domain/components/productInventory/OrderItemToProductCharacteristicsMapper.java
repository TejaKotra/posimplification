package se.telenor.posimplification.domain.components.productInventory;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductInventory.ProductCharacteristic;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderItemToProductCharacteristicsMapper {

    private static final String CHARACTERISTICS_FILTER_CONSTANT = "_";

    public List<ProductCharacteristic> createProductCharacteristics(OrderItem orderItem){
        List<se.telenor.posimplification.domain.model.ProductOrder.ProductCharacteristic> characteristicsFromOrderItem =
                orderItem.getProduct().getProductCharacteristicList().stream().filter(characteristic -> !characteristic.getName().startsWith(CHARACTERISTICS_FILTER_CONSTANT)).collect(Collectors.toList());

        List<ProductCharacteristic> productCharacteristics = new ArrayList<>();

        characteristicsFromOrderItem.stream().forEach(characteristic -> productCharacteristics.add(ProductCharacteristic.builder().name(characteristic.getName()).value(characteristic.getValue()).build()));

        return productCharacteristics;
    }


}

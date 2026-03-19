package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.ProductCharacteristic;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecCharacteristic;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.order.ResourceCharacteristic;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@Component
public class ProductToResourceSpecCharacteristicsMapper {


    public List<ResourceCharacteristic> createResourceCharacteristicForOrderItem(OrderItem dbOrderItem, OrderItem mainItem, ResourceSpecification resourceSpecification) {
        List<ResourceCharacteristic> resourceCharacteristics = new ArrayList();
        List<ResourceSpecCharacteristic> resourceSpecCharacteristicList = resourceSpecification.getResourceSpecCharacteristicList();
        Iterator var5 = resourceSpecCharacteristicList.iterator();

        while(var5.hasNext()) {
            ResourceSpecCharacteristic resourceSpecCharacteristic = (ResourceSpecCharacteristic)var5.next();
            Optional<String> characteristicValue = this.getCharacteristicValue(dbOrderItem, mainItem, resourceSpecCharacteristic);
           if (characteristicValue.isPresent()) {
                ResourceCharacteristic resourceCharacteristic = ResourceCharacteristic.builder().name(resourceSpecCharacteristic.getName()).value(characteristicValue.get()).build();
                resourceCharacteristics.add(resourceCharacteristic);
            }
        }

        return resourceCharacteristics;
    }

    private Optional<String> getCharacteristicValue(OrderItem orderItem, OrderItem mainItem, ResourceSpecCharacteristic resourceSpecCharacteristic) {
        String resourceCharacteristicName = this.ignoreInitialUnderscore(resourceSpecCharacteristic.getName());
        Optional<String> characteristicsFromOrderItem = orderItem.getProduct().getProductCharacteristicList().stream().filter((c) -> {
            return this.equalsIgnoreInitialUnderscore(c.getName(), resourceCharacteristicName);
        }).map(ProductCharacteristic::getValue).findFirst();
        if (characteristicsFromOrderItem.isEmpty()) {
            if (mainItem!=null) {
                characteristicsFromOrderItem = mainItem.getProduct().getProductCharacteristicList().stream().filter((c) -> {
                    return this.ignoreInitialUnderscore(c.getName()).equals(resourceCharacteristicName);
                }).map(ProductCharacteristic::getValue).findFirst();
            }
        }

        return characteristicsFromOrderItem;
    }


    private String ignoreInitialUnderscore(String value) {
        return value.startsWith("_") ? value.substring(1) : value;
    }

    private boolean equalsIgnoreInitialUnderscore(String first, String second) {
        return this.ignoreInitialUnderscore(first).equals(this.ignoreInitialUnderscore(second));
    }

}

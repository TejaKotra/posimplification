package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductInventory.RealizingResource;
import se.telenor.posimplification.domain.model.ProductOrder.OrderItem;
import se.telenor.posimplification.domain.model.ProductOrder.Place;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.enums.ActionType;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.order.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Component
public class ResourceOrderItemBuilder {

    @Autowired
    private OrderItemToResourceItemPartyRefMapper partyRefMapper;
    @Autowired
    private ProductToResourceSpecCharacteristicsMapper resourceSpecCharacteristicsMapper;
    @Autowired
    private ExternalOrderItemIdGenerator idGenerator;
    @Autowired
    private DeliveryOptionFetcherComponent deliveryOptionFetcherComponent;

    public ResourceOrderItem createResourceOrderItem(ProductOrder productOrder, OrderItem orderItem, Map<String, OrderItem> itemsById, OrderItem mainItem, ResourceSpecification resourceSpec, ActionType actionType){

        Resource resource = this.createResource(productOrder,orderItem,mainItem,resourceSpec);

        ResourceSpecificationRef resourceSpecificationRef = this.createResourceSpecificationRef(resourceSpec);

        ResourceOrderItem.ResourceOrderItemBuilder resourceOrderItemBuilder = ResourceOrderItem.builder().id(idGenerator.generateNewExternalOrderItemId()).action(actionType.name()).resourceSpecification(resourceSpecificationRef).resource(resource);

        if (this.shouldAddDeliveryOption(resourceSpec)) {
            resourceOrderItemBuilder.requestedDeliveryOption(deliveryOptionFetcherComponent.getDeliveryOption(orderItem,itemsById));
        }

        return resourceOrderItemBuilder.build();
    }

    private Resource createResource(ProductOrder productOrder, OrderItem orderItem, OrderItem mainItem, ResourceSpecification resourceSpec){

        RelatedPartyRef relatedParty = partyRefMapper.ownerPartyRefMapper(productOrder.getRelatedPartyRefList());

        List<ResourceCharacteristic> resourceCharacteristic = resourceSpecCharacteristicsMapper.createResourceCharacteristicForOrderItem(orderItem,mainItem,resourceSpec);

        Resource.ResourceBuilder resourceBuilder = Resource.builder().type(resourceSpec.getType()).resourceCharacteristic(resourceCharacteristic).relatedParty(List.of(relatedParty));

        if (this.shouldAddPlace(resourceSpec.getBaseType(), resourceSpec.getType(), orderItem.getProduct().getPlaceList(), "acquireFrom")) {
            resourceBuilder.place(this.createPlaceList(orderItem.getProduct().getPlaceList()));
        }

        return resourceBuilder.build();

    }

    private boolean shouldAddPlace(String baseType, String type, List<Place> placeList, String placeRole) {
        return "PhysicalResource".equals(baseType) || this.shouldAddPlaceOnMSISDN(type, placeList, placeRole);
    }

    private boolean shouldAddPlaceOnMSISDN(String type, List<Place> placeList, String placeRole) {
        if(placeList==null) return false;
        return "MSISDN".equalsIgnoreCase(type) && placeList.stream().anyMatch((place) -> {
            return place.getRole().equalsIgnoreCase(placeRole);
        });
    }

    private List<se.telenor.posimplification.domain.model.resource.order.Place> createPlaceList(List<Place> placeList) {
        List<se.telenor.posimplification.domain.model.resource.order.Place> places = new ArrayList();
        Iterator var3 = placeList.iterator();

        while(var3.hasNext()) {
            Place place = (Place) var3.next();
            se.telenor.posimplification.domain.model.resource.order.Place resourcePlace =
                    se.telenor.posimplification.domain.model.resource.order.Place.builder().name(place.getName()).id(place.getId()).type(place.getType()).referredType(place.getReferredType()).role(place.getRole()).build();
            places.add(resourcePlace);
        }

        return places;
    }

    private ResourceSpecificationRef createResourceSpecificationRef(ResourceSpecification resourceSpec) {
        return ResourceSpecificationRef.builder().id(resourceSpec.getId()).build();
    }

    private boolean shouldAddDeliveryOption(ResourceSpecification resourceSpecification) {
        return "PhysicalResource".equals(resourceSpecification.getBaseType());
    }

    public ResourceOrderItem createNoChangeResourceOrderItem(RealizingResource realizingResource) {
        Resource resource = Resource.builder().id(realizingResource.getId()).type(realizingResource.getReferredType()).build();
        return ResourceOrderItem.builder().id(idGenerator.generateNewExternalOrderItemId()).resource(resource).action(ActionType.NO_CHANGE.name()).build();
    }

}

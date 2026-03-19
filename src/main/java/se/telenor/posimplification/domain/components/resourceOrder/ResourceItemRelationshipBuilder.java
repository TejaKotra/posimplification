package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecRelationship;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrderItem;
import se.telenor.posimplification.domain.model.resource.order.ResourceOrderItemRelationship;

import java.util.*;

@Component
public class ResourceItemRelationshipBuilder {

    @Autowired
    public ResourceRelationshipsHelperComponent relationshipsHelperComponent;

    public void buildResourceItemRelationships(List<ResourceOrderItem> resourceOrderItems, List<ResourceSpecification> resourceSpecs){
        for (ResourceOrderItem resourceOrderItem:
             resourceOrderItems) {
            List<ResourceOrderItemRelationship> itemRelationshipList = new ArrayList();
            Optional<ResourceSpecification> resourceSpecification= getResourceSpecification(resourceSpecs,resourceOrderItem.getResourceSpecification().getId());
            if(resourceSpecification.isPresent()) {
                List<ResourceSpecRelationship> getNonExclusiveRelationships = relationshipsHelperComponent.getNonExclusiveRelationships(resourceSpecification.get());
                itemRelationshipList.addAll(this.buildRelationships(getNonExclusiveRelationships,resourceOrderItems,resourceOrderItem));
                Map<String, List<ResourceSpecRelationship>> getOptionalExclusiveRelationships = relationshipsHelperComponent.getOptionalExclusiveRelationships(resourceSpecification.get());
                for (String role:
                        getOptionalExclusiveRelationships.keySet()) {
                    itemRelationshipList.addAll(buildRelationships(getOptionalExclusiveRelationships.get(role),resourceOrderItems,resourceOrderItem));
                }
                Map<String, List<ResourceSpecRelationship>> getExclusiveRelationships = relationshipsHelperComponent.getExclusiveRelationships(resourceSpecification.get());
                for (String role:
                        getExclusiveRelationships.keySet()) {
                    itemRelationshipList.addAll(buildRelationships(getExclusiveRelationships.get(role),resourceOrderItems,resourceOrderItem));
                }
            }

            resourceOrderItem.toBuilder().orderItemRelationshipList(itemRelationshipList);
        }

    }

    private List<ResourceOrderItemRelationship> buildRelationships(List<ResourceSpecRelationship> specRelationshipList, List<ResourceOrderItem> resourceOrderItems, ResourceOrderItem resourceOrderItem){
        List<ResourceOrderItemRelationship> itemRelationshipList = new ArrayList();

        Iterator var7 = specRelationshipList.iterator();

        while(var7.hasNext()) {
            ResourceSpecRelationship specRelationship = (ResourceSpecRelationship)var7.next();
            String relatedOrderItemId = this.findItemIdToCreateRelationTo(specRelationship.getId(), resourceOrderItems);
            ResourceOrderItemRelationship relationship = this.createResourceOrderItemRelationship(specRelationship, relatedOrderItemId);
           if(relationship.getId()!=resourceOrderItem.getId()){
                itemRelationshipList.add(relationship);
            }
        }

        return itemRelationshipList;
    }

    private ResourceOrderItemRelationship createResourceOrderItemRelationship(ResourceSpecRelationship specRelationship, String itemIdToRelateTo) {
        return ResourceOrderItemRelationship.builder().id(itemIdToRelateTo).relationshipType(specRelationship.getType()).role(specRelationship.getRole()).build();
    }

    private String findItemIdToCreateRelationTo(String id, List<ResourceOrderItem> resourceOrderItems) {
        String resourceOrderItemId = "";
        for (ResourceOrderItem resourceOrderItem:
             resourceOrderItems) {
            if(resourceOrderItem.getResourceSpecification().getId().equals(id)){
                resourceOrderItemId = resourceOrderItem.getId();
                break;
            }
        }

        return resourceOrderItemId;
    }

    private Optional<ResourceSpecification> getResourceSpecification(List<ResourceSpecification> resourceSpecs, String id){
        return resourceSpecs.stream().filter(spec -> spec.getId().equals(id)).findFirst();
    }
}

package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.resource.order.*;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class ResourceOrderBuilder {

    public ResourceOrder getResourceOrder(ProductOrder productOrder, List<ResourceOrderItem> resourceOrderItems) {
        return ResourceOrder.builder().requestedCompletionDate((ZonedDateTime)null).orderRelationshipList(this.createOrderRelationship(Long.valueOf(productOrder.getId()))).orderItemList(resourceOrderItems).relatedPartyList(this.createRelatedParties(productOrder)).relatedChannelList(this.createRelatedChannelList(productOrder)).build();
    }

    private List<OrderRelationship> createOrderRelationship(Long productOrderId) {
        return List.of(OrderRelationship.builder().id(String.valueOf(productOrderId)).href("/v1/productOrder/" + productOrderId).type("parent").referredType("ProductOrder").build());
    }

    private List<RelatedPartyRef> createRelatedParties(ProductOrder productOrder) {
        List<RelatedPartyRef> relatedPartyRefList = new ArrayList();
        Iterator var3 = productOrder.getRelatedPartyRefList().iterator();

        while(var3.hasNext()) {
            se.telenor.posimplification.domain.model.ProductOrder.RelatedPartyRef orderPartyRef = (se.telenor.posimplification.domain.model.ProductOrder.RelatedPartyRef)var3.next();
            RelatedPartyRef relatedPartyRef = RelatedPartyRef.builder().id(orderPartyRef.getId()).name(orderPartyRef.getName()).role(orderPartyRef.getRole().name()).referredType(orderPartyRef.getReferredType()).build();
            relatedPartyRefList.add(relatedPartyRef);
        }

        return relatedPartyRefList;
    }

    private List<RelatedChannel> createRelatedChannelList(ProductOrder productOrder) {
        List<RelatedChannel> relatedChannelList = new ArrayList();
        Iterator var3 = productOrder.getRelatedChannelList().iterator();

        while(var3.hasNext()) {
            se.telenor.posimplification.domain.model.ProductOrder.RelatedChannel orderRelatedChannel = (se.telenor.posimplification.domain.model.ProductOrder.RelatedChannel)var3.next();
            RelatedChannel relatedChannel = RelatedChannel.builder().id(orderRelatedChannel.getId()).role(orderRelatedChannel.getRole()).name(orderRelatedChannel.getName()).referredType(orderRelatedChannel.getReferredType()).build();
            relatedChannelList.add(relatedChannel);
        }

        return relatedChannelList;
    }
}

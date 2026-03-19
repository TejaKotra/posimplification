package se.telenor.posimplification.domain.components.productInventory;

import se.telenor.posimplification.domain.model.ProductInventory.RelatedParty;
import se.telenor.posimplification.domain.model.ProductOrder.ProductOrder;
import se.telenor.posimplification.domain.model.ProductOrder.RelatedPartyRef;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PartyRole;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OrderItemToProductPartyRefMapper {

    public List<RelatedParty> createProductPartyRef(ProductOrder productOrder){
        List<RelatedParty> productPartyRefList = new ArrayList<>();

        List<RelatedPartyRef> orderPartyRefList = productOrder.getRelatedPartyRefList().stream().filter(relatedPartyRef -> relatedPartyRef.getRole().equals(PartyRole.OWNER) || relatedPartyRef.getRole().equals(PartyRole.USER)).collect(Collectors.toList());
        orderPartyRefList.stream().forEach(party ->
                productPartyRefList.add(RelatedParty.builder().id(party.getId()).role(party.getRole().name()).referredType(party.getReferredType()).build())
        );

        return productPartyRefList;

    }
}

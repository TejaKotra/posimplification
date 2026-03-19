package se.telenor.posimplification.domain.components.resourceOrder;


import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.ProductOrder.enums.PartyRole;
import se.telenor.posimplification.domain.model.resource.order.RelatedPartyRef;

import java.util.List;
import java.util.Optional;

@Component
public class OrderItemToResourceItemPartyRefMapper {

    public RelatedPartyRef ownerPartyRefMapper(List<se.telenor.posimplification.domain.model.ProductOrder.RelatedPartyRef> poPartyRefList){
        Optional<se.telenor.posimplification.domain.model.ProductOrder.RelatedPartyRef> ownerPartyRef =
                poPartyRefList.stream().filter(relatedPartyRef -> relatedPartyRef.getRole().equals(PartyRole.OWNER)).findFirst();

        if(ownerPartyRef.isPresent()) {
            return RelatedPartyRef.builder().id(ownerPartyRef.get().getId()).role(ownerPartyRef.get().getRole().name()).referredType(ownerPartyRef.get().getReferredType()).build();
        }else {
            return null;
        }
    }
}

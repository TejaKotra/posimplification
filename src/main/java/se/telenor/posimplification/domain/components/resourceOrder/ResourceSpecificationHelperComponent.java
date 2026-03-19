package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;
import se.telenor.posimplification.domain.model.resource.catalog.constants.ResourceCatalogConstants;

import java.util.List;


@Component
public class ResourceSpecificationHelperComponent {

    public boolean hasHardwareSpecification(List<ResourceSpecification> resourceSpecificationList){

        return resourceSpecificationList.stream().anyMatch(spec -> spec.getType().equals(ResourceCatalogConstants.REFERRED_TYPE_MOBILE_DEVICE));

    }
}

package se.telenor.posimplification.domain.components.resourceOrder;

import org.springframework.stereotype.Component;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecRelationship;
import se.telenor.posimplification.domain.model.resource.catalog.ResourceSpecification;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class ResourceRelationshipsHelperComponent {

    public List<ResourceSpecRelationship> getNonExclusiveRelationships(ResourceSpecification resourceSpecification) {
        return (List)resourceSpecification.getResourceSpecRelationshipList().stream().filter((relationship) -> {
            return !"RoleRequiredExclusive".equals(relationship.getType());
        }).filter((relationship) -> {
            return !"RoleOptionalExclusive".equals(relationship.getType());
        }).collect(Collectors.toList());
    }

    public Map<String, List<ResourceSpecRelationship>> getExclusiveRelationships(ResourceSpecification resourceSpecification) {
        return (Map)resourceSpecification.getResourceSpecRelationshipList().stream().filter((relationship) -> {
            return "RoleRequiredExclusive".equals(relationship.getType());
        }).collect(Collectors.groupingBy(ResourceSpecRelationship::getRole));
    }

    public Map<String, List<ResourceSpecRelationship>> getOptionalExclusiveRelationships(ResourceSpecification resourceSpecification) {
        return (Map)resourceSpecification.getResourceSpecRelationshipList().stream().filter((relationship) -> {
            return "RoleOptionalExclusive".equals(relationship.getType());
        }).collect(Collectors.groupingBy(ResourceSpecRelationship::getRole));
    }
}

package se.telenor.posimplification.service.dataObjects;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import se.telenor.posimplification.domain.model.ProductOrder.enums.RelationshipType;
import se.telenor.posimplification.service.dataObjects.records.ResourceExecutionPlan;
import se.telenor.posimplification.service.enums.GroupStage;
import se.telenor.posimplification.service.enums.GroupState;
import se.telenor.posimplification.service.enums.GroupType;

import java.util.List;
import java.util.Set;
@Getter
@Setter
@NoArgsConstructor
public class Group {
    private int id;
    private GroupType type;
    private GroupStage stage;
    private GroupState state;
    private Set<Integer> dependentGroups;
    private List<String> orderItemIds;
    private ResourceExecutionPlan resourceExecutionPlan;

    public static GroupType relationTypeToGroupTypeMapper(RelationshipType relationshipType){
        switch (relationshipType){
            case REPLACE -> {
                return GroupType.REPLACE;
            }
            case UPGRADES -> {
                return GroupType.UPGRADE;
            }
            case DOWNGRADES -> {
                return GroupType.DOWNGRADE;
            }
            default -> {
                return GroupType.DEFAULT;
            }
        }
    }

}

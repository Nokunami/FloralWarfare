package nokunami.floral_warfare.common.entity.ai.goal.plants;

import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class PlantActionGoal<T extends AbstractPlant> extends AbstractActionGoal<T> {

    public PlantActionGoal(T actionEntity) {
        super(actionEntity);
//        setFlags(EnumSet.of(Flag.LOOK));
    }
}
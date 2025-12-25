package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class PlantSitGoal extends SitWhenOrderedToGoal {
    private final BasePlant plant;

    public PlantSitGoal(BasePlant mob) {
        super(mob);
        plant = mob;
    }

    public boolean canUse() {
        return plant.canPerformActions() && super.canUse();
    }
}
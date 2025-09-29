package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class CheerUpNearbyPlantsGoal extends Goal {
    private final AbstractPlant plant;

    public CheerUpNearbyPlantsGoal(AbstractPlant plant) {
        this.plant = plant;
    }

    @Override
    public boolean canUse() {
        return plant.isPlantAlive() && !plant.isPlantSleeping() && plant.getPlantPersonalityId() == 1;
    }

    @Override
    public void tick() {
    }
}

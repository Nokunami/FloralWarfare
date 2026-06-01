package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.List;

public class TargetSwitchingGoal extends Goal {
    AbstractPlant plant;

    public TargetSwitchingGoal(AbstractPlant abstractPlant) {
        plant = abstractPlant;
    }

    @Override public boolean canUse() { return plant.canPerformActions() && plant.isAggressive() && plant.getTarget() != null; }

    @Override
    public void tick() {
        List<Mob> list = plant.level().getEntitiesOfClass(Mob.class, plant.getBoundingBox().inflate(16, 8, 16), c -> c.getTarget() == plant);
        for (Mob target : list)
            if (list.size() > 1) {
                double distance = target.distanceToSqr(plant);
                if (plant.getTarget() != null && plant.getTarget().distanceToSqr(plant) > distance)
                    plant.setTarget(target);
            }
    }
}

package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class StrafeFromDangerGoal extends Goal {
    AbstractPlant plant;

    public StrafeFromDangerGoal(AbstractPlant plant) {
        this.plant = plant;
    }

    @Override
    public boolean canUse() {
        return plant.isPlantAlive() && plant.getTarget() != null && plant.canMove();
    }

    @Override
    public boolean canContinueToUse() {
        return !plant.isPlantSleeping() && super.canContinueToUse();
    }

    @Override
    public void tick() {
        if (plant.getTarget() instanceof Mob mob) {
            if (mob.distanceTo(plant) < 5) {
//                plant.moveRelative(3);
            }
        }
    }
}

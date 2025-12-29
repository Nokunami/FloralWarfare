package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class StrafeFromDangerGoal extends Goal {
    BasePlant plant;
    double distToStrafe;

    public StrafeFromDangerGoal(BasePlant plant, double dist) {
        this.plant = plant;
        distToStrafe = dist;
    }

    @Override
    public boolean canUse() {
        return plant.canPerformActions() && plant.getTarget() != null && plant.closerThan(plant.getTarget(), distToStrafe) && !plant.isRooted();
    }

    @Override
    public boolean canContinueToUse() {
        return (!plant.isSleeping() || plant.getMoveControl().hasWanted()) && super.canContinueToUse();
    }

    @Override
    public void tick() {
        LivingEntity target = plant.getTarget();
        float speed = target != null && plant.closerThan(target, distToStrafe) ? (float) (distToStrafe / Math.max(target.distanceTo(plant), 1)) : 0;
        plant.getMoveControl().strafe(-Mth.clamp(speed, 1, 20), 0);
        plant.setYRot(Mth.rotateIfNecessary(plant.getYRot(), plant.yHeadRot, 0.0F));
    }
}

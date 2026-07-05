package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.List;

public class TargetSwitchingGoal extends Goal {
    BasePlant plant;
    LivingEntity target;
    int tick;

    public TargetSwitchingGoal(BasePlant abstractPlant) {
        plant = abstractPlant;
    }

    @Override public boolean canUse() {
//        if (plant.canPerformActions() && plant.isAggressive() && plant.getTarget() != null) {
////            setTarget(plant instanceof IPlantAction action ? action.actConfig().getTarget() :  plant.getTarget());
//            target = plant instanceof IPlantAction action ? action.actConfig().getTarget() :  plant.getTarget();
//            return target != null && target.distanceTo(plant) < plant.getFollowRange() * 0.75;
//        }
        return false;
    }

    @Override
    public void start() {
        tick = 0;
    }

    @Override
    public void stop() {
        tick = 0;
        target = null;
    }

    @Override
    public void tick() {
        if (tick < 20) tick++;
        if (target != null && tick == 20) {
            List<Mob> list = plant.level().getEntitiesOfClass(Mob.class, plant.getBoundingBox().inflate(16, 8, 16), c -> c.getTarget() == plant && c != target);
            for (Mob enemy : list) {
                plant.setTarget(enemy);
                double distanceToEnemy = enemy.distanceTo(plant);
                double distanceToCurrent = target.distanceTo(plant);
                if (distanceToEnemy < distanceToCurrent) {
//                    if (plant instanceof IPlantAction action) action.actConfig().target(enemy);
//                    plant.setTarget(enemy);
//                    target = enemy;
                    setTarget(enemy);
                    enemy.addEffect(new MobEffectInstance(MobEffects.GLOWING, 10));
                    tick = 0;
                }
            }
        }
    }

    public void setTarget(LivingEntity entity) {
//        if (plant instanceof IPlantAction action) {
//            action.actConfig().target(entity);
//        } else {
//            plant.setTarget(entity);
//        }
        target = entity;
    }
}

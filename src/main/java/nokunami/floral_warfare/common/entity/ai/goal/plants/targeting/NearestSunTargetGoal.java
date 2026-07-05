package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.Team;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import static nokunami.floral_warfare.common.entity.MobUtil.isEntityHurt;
import static nokunami.floral_warfare.common.entity.MobUtil.isRequestingSun;

public class NearestSunTargetGoal<T extends LivingEntity, M extends BasePlant & ISunProducer> extends CustomNearestTargetGoal<T, M> {
    private final M plant;

    public NearestSunTargetGoal(M basePlant) {
        this(basePlant, (TargetGoalConfig<T>) TargetGoalConfig.defaultAttackPlant(basePlant));
    }
    public NearestSunTargetGoal(M basePlant, TargetGoalConfig<T> properties) {
        super(basePlant, properties);
        plant = basePlant;
        targetConditions = TargetingConditions
                .forNonCombat()
                .range(properties.getHorizontalRange())
                .selector(properties.getPredicate());
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity livingentity = getTarget();
        if (livingentity == null) livingentity = targetMob;

        if (livingentity == null || !isStillValid(livingentity)) return false;
        else {
            Team mobTeam = mob.getTeam();
            Team targetTeam = livingentity.getTeam();
            if (mobTeam != null && targetTeam == mobTeam) return false;
            else {
                double d0 = getFollowDistance();
                if (mob.distanceToSqr(livingentity) > Mth.square(d0)) return false;
                else {
                    if (mustSee) {
                        if (mob.getSensing().hasLineOfSight(livingentity)) unseenTicks = 0;
                        else return !(++unseenTicks > reducedTickDelay(unseenMemoryTicks));
                    }
                    setTarget(livingentity);
                    return true;
                }
            }
        }
    }

    public boolean isStillValid(Entity entity) {
        return !plant.isPlantSleeping() && !MobUtil.isSeenAsEnemy(plant, entity)
                && (
                        entity instanceof AbstractPlant && isEntityHurt(entity)
                                || isRequestingSun(entity)
                                || entity instanceof Player && plant.isProducingSun()
        );
    }

    @Override
    public boolean isInvalid(LivingEntity entity) {
//        return !plant.isPlantSleeping() && !MobUtil.isSeenAsEnemy(plant, entity)
//                && (
//                entity instanceof AbstractPlant && isEntityHurt(entity)
//                        || isRequestingSun(entity)
//                        || entity instanceof Player && plant.isProducingSun()
//        );
        return goalConfig.getValidateTargetPredicate().test(entity);
    }

    @Override protected LivingEntity getTarget() { return plant.getSunTarget(); }

    @Override
    protected void setTarget(LivingEntity entity) {
        plant.setSunTarget(entity);
        cachedTarget = entity;
    }

    @Override public void tick() {
        if (getTarget() != null)
            plant.getLookControl().setLookAt(getTarget(), 30, 30);
    }
}
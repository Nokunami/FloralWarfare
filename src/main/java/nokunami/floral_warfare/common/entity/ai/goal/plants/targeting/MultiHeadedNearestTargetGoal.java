package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.api.util.MobUtil;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultMultiHeaded;

public class MultiHeadedNearestTargetGoal<T extends LivingEntity, R extends Mob & IFWAction & IMultiHeadedEntity> extends CustomTargetGoal {
    private final R plant;
    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable
    protected LivingEntity cachedTarget;
    protected List<LivingEntity> cachedTargets;
    protected TargetGoalConfig<T> goalConfig;
    /** This filter is applied to the Entity search. Only matching entities will be targeted. */
    protected TargetingConditions targetConditions;
    protected double horizontalDistance;
    protected double verticalDistance;
    protected TargetPriority priority;
    int tick;

    public MultiHeadedNearestTargetGoal(R basePlant) { this(basePlant, (TargetGoalConfig<T>) defaultMultiHeaded(basePlant)); }
    public MultiHeadedNearestTargetGoal(R basePlant, TargetGoalConfig<T> properties) {
        super(basePlant, properties.isMustSee(), properties.isMustReach());
        plant = basePlant;
        targetType = properties.targetType();
        randomInterval = reducedTickDelay(properties.getRandomInterval());
        goalConfig = properties;
        targetConditions = TargetingConditions
                .forCombat()
                .range(properties.getHorizontalRange())
                .selector(properties.getSelectorPredicate());
        horizontalDistance = properties.getHorizontalRange();
        verticalDistance = properties.getVerticalRange();
        priority = properties.getPriority();
//        cachedTargets = basePlant.getAltTargets();

        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (randomInterval > 0
                && mob.getRandom().nextInt(randomInterval) != 0
                || plant.isBaby()
//                || !plant.canPerformActions()
//                || !plant.shouldAttackOnSight()
//                || plant.hasPlantPose(PlantPose.SPAWN)
        )
            return false;
        else {
            findTarget();
            return cachedTarget != null || !cachedTargets.isEmpty();
        }
    }

    protected AABB getTargetSearchArea() {
        return mob.getBoundingBox().inflate(horizontalDistance, verticalDistance, horizontalDistance);
    }

    protected void findTarget() {
        if (targetType != Player.class && targetType != ServerPlayer.class) {
            setTarget(mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(),
                    entity -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
        } else {
            setTarget(mob.level().getNearestPlayer(targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
        }
//        for (int i = 0; i < plant.getAltTargets().size(); i++) {
//            setAltTarget(i, mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(),
//                    entity -> cachedTargets.contains(entity)), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
//        }
    }



    @Override
    public void start() {
        setTarget(cachedTarget);
        tick = reducedTickDelay(randomInterval);
        super.start();
    }

    @Override
    public void tick() {
        if (!priority.isNone()) {
            if (tick > 0) tick--;
            if (cachedTarget != null && tick == 0) {
                Predicate<Mob> targetPredicate = c -> (priority.any() ? MobUtil.isTargetingFriendly(c) : c.getTarget() == plant) && c != cachedTarget;
                List<Mob> list = plant.level().getEntitiesOfClass(Mob.class, getTargetSearchArea().deflate(horizontalDistance * 0.25), targetPredicate);
                for (Mob enemy : list) {
                    double distanceToEnemy = enemy.distanceTo(plant);
                    double distanceToCurrent = cachedTarget.distanceTo(plant);
                    if (priority.isFurthest() && distanceToEnemy > distanceToCurrent
                            || priority.isClosest() && distanceToEnemy < distanceToCurrent) {
                        setTargetAndResetCount(enemy);
                    }
                }
            }
        }
    }

    protected void setTargetAndResetCount(LivingEntity entity) {
        setTarget(entity);
        tick = reducedTickDelay(randomInterval);
    }

    @Override protected double getFollowDistance() { return plant.getFollowRange(); }

    @Override
    protected void setTarget(LivingEntity entity) {
        super.setTarget(entity);
        cachedTarget = entity;
    }

    protected void setAltTarget(int i, LivingEntity entity) {
//        plant.setAltTarget(i, entity);
        cachedTargets.add(i, entity);
    }
}
package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPose;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Predicate;

public class PlantNearestTargetGoal<T extends LivingEntity, R extends BasePlant & IFWAction> extends CustomTargetGoal {
    protected final R plant;
    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable
    protected LivingEntity cachedTarget;
    protected TargetGoalConfig<T> goalConfig;
    /** This filter is applied to the Entity search. Only matching entities will be targeted. */
    protected TargetingConditions targetConditions;
    protected double horizontalDistance;
    protected double verticalDistance;
    protected TargetPriority priority;
    int tick;

    public PlantNearestTargetGoal(R basePlant) {
        this(basePlant, (TargetGoalConfig<T>) TargetGoalConfig.defaultAttackPlant(basePlant));
    }
    public PlantNearestTargetGoal(R basePlant, TargetGoalConfig<T> properties) {
        super(basePlant, properties.isMustSee(), properties.isMustReach());
        plant = basePlant;
        targetType = properties.targetType();
        randomInterval = reducedTickDelay(properties.getRandomInterval());
        goalConfig = properties;
        targetConditions = TargetingConditions
                .forCombat()
//                .range(properties.getHorizontalRange())
                .selector(properties.getSelectorPredicate());
//        horizontalDistance = properties.getHorizontalRange();
//        verticalDistance = properties.getVerticalRange();
        priority = properties.getPriority();
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (randomInterval > 0
                && mob.getRandom().nextInt(randomInterval) != 0
                || plant.isBaby()
                || !plant.canPerformActions()
                || !plant.shouldAttackOnSight()
                || plant.hasPlantPose(PlantPose.SPAWN))
            return false;
        else {
            findTarget();
            return cachedTarget != null;
        }
    }

    @Override public boolean isInvalid(LivingEntity entity) { return goalConfig.getValidateTargetPredicate().test(entity); }

    protected AABB getTargetSearchArea() {
        return mob.getBoundingBox().inflate(horizontalDistance, verticalDistance, horizontalDistance);
    }

    protected void findTarget() {
        if (targetType != Player.class && targetType != ServerPlayer.class)
            setTarget(mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(),
                    entity -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
        else setTarget(mob.level().getNearestPlayer(targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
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
//                Predicate<Mob> targetPredicate = c -> c.getTarget() == plant && c != cachedTarget;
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
}
package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import javax.annotation.Nullable;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

public class PlantNearestTargetGoal<T extends LivingEntity, R extends BasePlant> extends CustomTargetGoal {
    protected final R plant;
    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable
    protected LivingEntity cachedTarget;
    protected TargetGoalConfig<T> goalConfig;
    /** This filter is applied to the EntityInteractIds search. Only matching entities will be targeted. */
    protected TargetingConditions targetConditions;
    int tick;

    public PlantNearestTargetGoal(R basePlant, TargetGoalConfig<T> properties) {
        super(basePlant, properties.isMustSee(), properties.isMustReach());
        plant = basePlant;
        targetType = properties.targetType();
        randomInterval = reducedTickDelay(properties.getRandomInterval());
        goalConfig = properties;
        targetConditions = properties.targetingConditions()
                .range(properties.horizontalRange(basePlant))
                .selector(properties.getSelectorPredicate());
        setFlags(EnumSet.of(Flag.TARGET));
    }

    @Override
    public boolean canUse() {
        if (randomInterval > 0
                && mob.getRandom().nextInt(randomInterval) != 0
                || !plant.canPerformActions()
                || !plant.shouldAttackOnSight())
            return false;
        else {
            findTarget();
            return cachedTarget != null;
        }
    }

    @Override protected boolean isInvalid(LivingEntity entity) { return goalConfig.validateTarget(entity); }
    @Override protected boolean handleTeam(LivingEntity entity) { return goalConfig.getValidateTeamPredicate() != null ? goalConfig.validateTeam(entity.getTeam()) : super.handleTeam(entity); }

    protected AABB getTargetSearchArea() { return mob.getBoundingBox().inflate(goalConfig.horizontalRange(plant), goalConfig.verticalRange(plant), goalConfig.horizontalRange(plant)); }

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
        var priority = goalConfig.getPriority();
        if (!priority.isNone()) {
            if (tick > 0) tick--;
            if (tick == 0) {
                var tC = targetConditions.copy().selector(entity -> goalConfig.checkForReselect(cachedTarget, entity));
                List<LivingEntity> list = mob.level().getNearbyEntities(LivingEntity.class, tC, plant, getTargetSearchArea().deflate(goalConfig.horizontalRange(plant) * 0.25));
                if (!list.isEmpty()) {
                    if (priority.isClosest())
                        list.sort(Comparator.comparingDouble(plant::distanceTo));
                    for (LivingEntity newTarget : list)
                        switchTarget(newTarget);
                }
            }
        }
        if (cachedTarget != null && (!cachedTarget.isAlive() || cachedTarget.isSpectator())) cachedTarget = null;
    }

    protected void switchTarget(LivingEntity newTarget) {
        if (goalConfig.checkForTargetSwitch(cachedTarget, newTarget)) {
            setTarget(newTarget);
            tick = reducedTickDelay(randomInterval);
        }
    }

    @Override protected double getFollowDistance() { return plant.getFollowRange(); }
    @Override protected LivingEntity getTarget() { return goalConfig.targetGetter(plant); }

    @Override protected void setTarget(LivingEntity entity) {
        try {
            goalConfig.targetSetter(entity);
            cachedTarget = entity;
        } catch (Exception e) {
            throw new NullPointerException("Target setter is null in " + getClass().getName() + "(" + plant.getType().getDescriptionId() + ")");
        }
    }
}
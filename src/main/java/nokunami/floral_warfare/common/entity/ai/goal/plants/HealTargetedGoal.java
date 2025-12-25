package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.pathfinder.Path;
import nokunami.floral_warfare.api.plantTypes.IHealerPlant;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.EnumSet;

public class HealTargetedGoal<T extends BasePlant & IHealerPlant> extends Goal {
    private final T plant;
    private boolean isAnimStarted;
    private HealerType healerType;
    private LivingEntity target;

    private final double speedModifier;
    private final boolean followingTargetEvenIfNotSeen;
    private Path path;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private int ticksUntilNextPathRecalculation;
    private long lastCanUseCheck;
    private static final long COOLDOWN_BETWEEN_CAN_USE_CHECKS = 20L;
    private int failedPathFindingPenalty = 0;

    public HealTargetedGoal(T healer) {
        this(healer, 1);
    }

    public HealTargetedGoal(T healer, int speed) {
        this(healer, speed, false, HealerType.HEAL_PLANT_SUPPORT_NON_PLANT);
    }

    public HealTargetedGoal(T healer, int speed, boolean mustSee, HealerType type) {
        plant = healer;
        setFlags(EnumSet.of(Flag.MOVE, Flag.TARGET));
        speedModifier = speed;
        followingTargetEvenIfNotSeen = mustSee;
        healerType = type;
    }

    @Override
    public boolean canUse() {
        return plant.getHealingTarget() != null && plant.canPerformActions() && !plant.isHealingPaused();
    }

    @Override
    public void start() {
        target = plant.getHealingTarget();
    }

    @Override
    public void stop() {
        isAnimStarted = false;
        plant.setActTick(plant.getDefaultActionDelay());
        plant.setHealingTarget(null);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return plant.getHealingTarget() != null;
    }

    @Override
    public void tick() {
//        if (!plant.isHealingPaused()) plant.setHealTick((int) (plant.getHealTick() - plant.getAttributeValue(Attributes.ATTACK_SPEED)));
//        if (plant.getHealTick() <= plant.getHealAnim() && !isAnimStarted) {
//            plant.sendAnimEvent(1);
//            isAnimStarted = true;
//        }
//        if (plant.getHealTick() <= 0) {
//            plant.setHealTick(plant.getDefaultHealTick());
//            if (plant.targetsForRevive()) plant.reviveTargets();
//            if (plant.targetsForHeal()) plant.healTargets();
//            if (plant.targetsForEffect()) plant.clearEffects();
////            plant.healTargets();
////            plant.clearEffects();
////            plant.reviveTargets();
//        }
        plant.setActTick(plant.getActTick() - 1);
        if (target != null) {
            plant.getLookControl().setLookAt(target);
            if (!plant.isRooted()) {
                double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
                ticksUntilNextPathRecalculation = Math.max(ticksUntilNextPathRecalculation - 1, 0);
                if ((followingTargetEvenIfNotSeen || plant.getSensing().hasLineOfSight(target)) && ticksUntilNextPathRecalculation <= 0 && (pathedTargetX == 0 && pathedTargetY == 0 && pathedTargetZ == 0 || target.distanceToSqr(pathedTargetX, pathedTargetY, pathedTargetZ) >= 1 || plant.getRandom().nextFloat() < 0.05F)) {
                    pathedTargetX = target.getX();
                    pathedTargetY = target.getY();
                    pathedTargetZ = target.getZ();
                    ticksUntilNextPathRecalculation = 4 + plant.getRandom().nextInt(7);
//                    boolean canPenalize = false;
//                    if (canPenalize) {
//                        ticksUntilNextPathRecalculation += failedPathFindingPenalty;
//                        if (plant.getNavigation().getPath() != null) {
//                            net.minecraft.world.level.pathfinder.Node finalPathPoint = plant.getNavigation().getPath().getEndNode();
//                            if (finalPathPoint != null && target.distanceToSqr(finalPathPoint.x, finalPathPoint.y, finalPathPoint.z) < 1)
//                                failedPathFindingPenalty = 0;
//                            else
//                                failedPathFindingPenalty += 10;
//                        } else {
//                            failedPathFindingPenalty += 10;
//                        }
//                    }
                    if (d0 > 1024.0D) {
                        ticksUntilNextPathRecalculation += 10;
                    } else if (d0 > 256.0D) {
                        ticksUntilNextPathRecalculation += 5;
                    }

                    if (!plant.getNavigation().moveTo(target, speedModifier)) {
                        ticksUntilNextPathRecalculation += 15;
                    }

                    ticksUntilNextPathRecalculation = adjustedTickDelay(ticksUntilNextPathRecalculation);
                }
            }
            checkAndPerformActions(plant.distanceToSqr(target));
        }
    }

    public void checkAndPerformActions(double distance) {
        double attackSpeed = plant.getAttributeValue(Attributes.ATTACK_SPEED);
//        if (distance < Mth.square(plant.getAttributeValue(Attributes.FOLLOW_RANGE))) {
        if (validForSupport(target, MobEffectCategory.HARMFUL, distance < Mth.square(plant.getAttributeValue(Attributes.FOLLOW_RANGE)))) {
            if (isTimeToStartAnim()) {
                plant.setAct(plant.actConfig().actionState());
                plant.sendAnimEvent(1, false);
                isAnimStarted = true;
            }
            if (isTimeToStartHealing()) {
                if (plant.targetsForRevive()) plant.reviveTargets();
                if (plant.targetsForHeal()) plant.healTargets();
                if (plant.targetsForEffect()) plant.clearEffects();
                isAnimStarted = false;
                plant.setAct(false);
                plant.playAttackSound();
                plant.setActTick((float) Math.max((plant.getMinActionDelay()) / attackSpeed, 1));
            }
        } else {
            plant.setAct(false);
            plant.setHealingTarget(null);
        }
    }

    public boolean isTimeToStartHealing() {
        return plant.getActTick() <= 0;
    }

    public boolean isTimeToStartAnim() {
        return plant.getAnimDelay() > 0 && plant.getActTick() == plant.getAnimDelay() && !isAnimStarted;
    }

    public boolean validForSupport(Entity entity, MobEffectCategory category, boolean a) {
        boolean meh = (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
        if (healerType.equals(HealerType.HEAL_ALL)) {
//            return !entity.isRemoved() && a && (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
            meh = (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
        } else if (healerType.equals(HealerType.HEAL_PLANT_SUPPORT_NON_PLANT)) {
//            return !entity.isRemoved() && a && (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
            meh = entity instanceof BasePlant && (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity)) || MobUtil.validEffectTarget(entity, category);
        }
        return !entity.isRemoved() && a && meh;
    }

    public enum HealerType {
        HEAL_ALL, HEAL_PLANT_SUPPORT_NON_PLANT, SUPPORT_ALL
    }
}

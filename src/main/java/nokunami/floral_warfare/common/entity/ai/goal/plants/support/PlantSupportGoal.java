package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

public class PlantSupportGoal<T extends BasePlant & ISupportPlant> extends Goal {
    private final T plant;
    private HealerType healerType;
    private LivingEntity target;

    private final double speedModifier;
    private final boolean followingTargetEvenIfNotSeen;
    private double pathedX;
    private double pathedY;
    private double pathedZ;
    private int ticksUntilNextPath;

    private boolean isAnimStarted;
    private boolean isActionPerformed;

    public PlantSupportGoal(T healer) { this(healer, 1); }

    public PlantSupportGoal(T healer, HealerType type) { this(healer, 1, false, type); }

    public PlantSupportGoal(T healer, int speed) {
        this(healer, speed, false, HealerType.HEAL_PLANT_SUPPORT_NON_PLANT);
    }

    public PlantSupportGoal(T healer, boolean mustSee) {
        this(healer, 1, mustSee, HealerType.HEAL_PLANT_SUPPORT_NON_PLANT);
    }

    public PlantSupportGoal(T healer, int speed, boolean mustSee) {
        this(healer, speed, mustSee, HealerType.HEAL_PLANT_SUPPORT_NON_PLANT);
    }

    public PlantSupportGoal(T healer, int speed, boolean mustSee, HealerType type) {
        plant = healer;
        setFlags(EnumSet.of(Flag.MOVE, Flag.TARGET));
        speedModifier = speed;
        followingTargetEvenIfNotSeen = mustSee;
        healerType = type;
    }

    @Override
    public boolean canUse() {
        return plant.getSupportTarget() != null && plant.canPerformActions() && plant.isAbleToSupport();
    }

    @Override
    public void start() { target = plant.getSupportTarget(); }

    @Override
    public void stop() {
        isAnimStarted = false;
        plant.setActTick(plant.getDefaultDelay());
        plant.setSupportTarget(null);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return plant.getSupportTarget() != null;
    }

    @Override
    public void tick() {
        if (target != null) {
            if (plant.shouldPathToTarget()) {
                plant.getLookControl().setLookAt(target);
                double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
                ticksUntilNextPath = Math.max(ticksUntilNextPath - 1, 0);
                if ((followingTargetEvenIfNotSeen || plant.getSensing().hasLineOfSight(target))
                        && ticksUntilNextPath <= 0
                        && (pathedX == 0 && pathedY == 0 && pathedZ == 0 || target.distanceToSqr(pathedX, pathedY, pathedZ) >= 1 || plant.getRandom().nextFloat() < 0.05F)) {
                    pathedX = target.getX();
                    pathedY = target.getY();
                    pathedZ = target.getZ();
                    ticksUntilNextPath = 4 + plant.getRandom().nextInt(7);
                    if (d0 > 1024.0D) {
                        ticksUntilNextPath += 10;
                    } else if (d0 > 256.0D) {
                        ticksUntilNextPath += 5;
                    }

                    if (!plant.getNavigation().moveTo(target, speedModifier)) {
                        ticksUntilNextPath += 15;
                    }

                    ticksUntilNextPath = adjustedTickDelay(ticksUntilNextPath);
                }
            }
            checkAndPerformActions(plant.distanceToSqr(target));
        }
    }

    public void checkAndPerformActions(double distance) {
        double attackSpeed = plant.getActionSpeed();
        if (validForSupport(target, MobEffectCategory.HARMFUL, distance < Mth.square(plant.getAttributeValue(Attributes.FOLLOW_RANGE)))) {
//            if (plant.getSolarBank() > 0) plant.setActTick(plant.getActTick() - 1);
            if (plant.getBank().getSolarBank() > 0) plant.setActTick(plant.getActTick() - 1);
            if (timeToStartAnim()) {
//                plant.setAct(plant.actConfig().actionState());
//                plant.broadcastAnimEvent(1, false);
                isAnimStarted = true;
                plant.preAction();
            }
            if (timeToStartSupport()) {
                if (!isActionPerformed) {
                    if (plant.targetsForRevive()) plant.reviveTargets();
                    if (plant.targetsForHeal()) plant.healTargets();
                    if (plant.targetsForEffect()) plant.effectTargets();
                    plant.performAction(plant.getAttackDamage());
                    plant.playAttackSound();
                    isActionPerformed = true;
                }
                plant.postActionTick();
//                plant.setActTick((float) Math.max((plant.getMinActionDelay()) / attackSpeed, 1));
                if (reset()) {
                    plant.setActTick(plant.getDefaultDelay());
                    plant.invalidateAction();
                    isActionPerformed = false;
                    isAnimStarted = false;
                }
            }
        } else {
            plant.setAct(false);
            plant.setSupportTarget(null);
            plant.invalidateAction();
        }
    }

    public boolean timeToStartAnim() { return plant.getActTick() <= plant.getStartAnimDelay() && !isAnimStarted; }
    public boolean timeToStartSupport() { return plant.getActTick() <= plant.getPostAnimDelay() /*&& !isActionPerformed*/; }
    public boolean reset() { return plant.getActTick() <= 0; }

    public boolean validForSupport(Entity entity, MobEffectCategory category, boolean a) {
        boolean meh = (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
        if (healerType.equals(HealerType.HEAL_ALL)) {
//            return !entity.isRemoved() && a && (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
            meh = (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
        } else if (healerType.equals(HealerType.HEAL_PLANT_SUPPORT_NON_PLANT)) {
//            return !entity.isRemoved() && a && (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity) || MobUtil.validEffectTarget(entity, category));
            meh = entity instanceof BasePlant && (MobUtil.validReviveTarget(entity) || MobUtil.isEntityHurt(entity)) || MobUtil.validEffectTarget(entity, category);
        } else if (healerType.equals(HealerType.SUPPORT_ALL)) {
            meh = (entity instanceof AbstractPlant || entity instanceof Player && plant.getTarget() != entity);
        }
        return !entity.isRemoved() && a && meh;
    }

}

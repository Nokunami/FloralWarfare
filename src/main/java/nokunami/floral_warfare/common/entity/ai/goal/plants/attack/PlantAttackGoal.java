package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

public class PlantAttackGoal<T extends BasePlant & IRangedAttacker> extends Goal {
    public final T plant;
    public LivingEntity target;
    public boolean postAttackRandomDelay;
    public double verticalOffset;
    public boolean aimAtLocInstead;
    public double minRange;
    public double maxRange;

    public boolean isAnimStarted;
    public boolean isActionPerformed;

    // Default behaviour
    public PlantAttackGoal(T plant) { this(plant, plant.getFollowRange(), plant.getFollowRange()); }

    public PlantAttackGoal(T plant, double minimumRange, double maximumRange) {
        this(plant, new GoalInfo().aim(true, 180, false).range(minimumRange, maximumRange));
    }

    public PlantAttackGoal(T plant, boolean aimAtLocInstead) {
        this(plant, new GoalInfo().aim(true, 180, aimAtLocInstead).range(plant.getFollowRange()));
    }

    public PlantAttackGoal(T abstractPlant, GoalInfo info) {
        setFlags(EnumSet.of(Flag.LOOK));
        plant = abstractPlant;
        postAttackRandomDelay = info.postAttackRandomDelay();
        verticalOffset = info.verticalOffset();
        aimAtLocInstead = info.aimAtLocInstead();
        minRange = info.minRange();
        maxRange = info.maxRange();
    }

    public boolean canUse() {
        LivingEntity livingentity = plant.getTarget();
        return plant.canUseActionGoal(livingentity) || isActionPerformed;
    }

    @Override public boolean canContinueToUse() { return isActionPerformed || canUse(); }

    public void start() {
        target = plant.getTarget();
        isAnimStarted = false;
        isActionPerformed = false;
        plant.startAction();
    }

    @Override
    public void stop() {
        target = null;
        isAnimStarted = false;
        isActionPerformed = false;
        plant.stopAction();
    }

    @Override public boolean requiresUpdateEveryTick() { return plant.getTarget() != null || isAnimStarted; }

    public void tick() {
//        LivingEntity target = plant.getTarget();
        double d0 = 1;
        if (target != null) {
            setLookAtEntity(target);
            d0 = plant.distanceTo(target);
        }
        checkAndPerformActions(target, d0);
    }

    public void checkAndPerformActions(Entity target, double distance) {
        boolean shouldTick = plant.getActTick() < plant.getDefaultDelay();
        if (timeToStartShooting()) {
            plant.postActionTick();
        }
//        if (distance < Mth.square(minRange) || isAnimStarted || isActionPerformed) {
        if (distance < minRange || isAnimStarted || isActionPerformed) {
            if (target != null && plant.hasLineOfSight(target) || isAnimStarted || isActionPerformed) {
                plant.setActTick((float) (plant.getActTick() - plant.getActionSpeed()));
            }
            if (timeToStartAnim()) {
                isAnimStarted = true;
                plant.preAction();
            }
            if (timeToStartShooting()) {
                if (!isActionPerformed) {
                    plant.performAction(plant.getAttackDamage());
                    plant.setAmmoAmount(plant.getAmmoAmount() - 1);
                    plant.playAttackSound();
                    isActionPerformed = true;
                }
                if (plant.getActTick() <= 0 && plant.getAmmoAmount() > 0) {
                    isAnimStarted = false;
                    isActionPerformed = false;
                    plant.setActTick((float) (plant.getStartAnimDelay()/* * plant.getActionSpeed()*/));
                    if (plant.repeatActionAnim()) plant.broadcastAnimEvent(1, false);
                }
                if (reset()) {
                    isAnimStarted = false;
                    isActionPerformed = false;
                    plant.invalidateAction();
                }
            }
        } else {
            plant.setAct(false);
            plant.setTarget(null);
            plant.invalidateAction();
        }
    }

    public boolean timeToStartAnim() { return plant.getActTick() <= (plant.getStartAnimDelay()/* * plant.getActionSpeed()*/) && !isAnimStarted; }
    public boolean timeToStartShooting() { return plant.getActTick() <= (plant.getPostAnimDelay()/* * plant.getActionSpeed()*/); }
    public boolean reset() { return plant.getActTick() <= 0 && plant.getAmmoAmount() <= 0; }

    public void setLookAtEntity(LivingEntity entity) {
        double y = aimAtLocInstead ? entity.getY() : entity.onGround() ? entity.getEyeY() : (entity.getBoundingBox().minY + entity.getBoundingBox().maxY) / 2;
        plant.getLookControl().setLookAt(entity.getX(), y, entity.getZ(), 180, (float) verticalOffset);
    }

    public static class GoalInfo {
        private boolean postAttackRandomDelay = false;
        private double verticalOffset = 180;
        private boolean aimAtLocInstead = false;
        private double minRange;
        private double maxRange;

        protected boolean postAttackRandomDelay() { return postAttackRandomDelay; }
        protected double verticalOffset() { return verticalOffset; }
        protected boolean aimAtLocInstead() { return aimAtLocInstead; }
        protected double minRange() { return minRange; }
        protected double maxRange() { return maxRange; }

        public GoalInfo aim(boolean randomDelay, double vOffset, boolean altAim) {
            postAttackRandomDelay = randomDelay;
            verticalOffset = vOffset;
            aimAtLocInstead = altAim;
            return this;
        }

        public GoalInfo range(double range) {
            return range(range, range);
        }

        public GoalInfo range(double min, double max) {
            minRange = min;
            maxRange = max;
            return this;
        }
    }
}
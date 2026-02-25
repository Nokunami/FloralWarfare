package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

public class PlantRangedAttackGoal<T extends BasePlant & IRangedAttacker> extends Goal {
    public boolean postAttackRandomDelay;
    public boolean isAnimStarted;
    public double verticalOffset;
    public boolean aimAtLocInstead;
    public double minRange;
    public double maxRange;
    public final T plant;

    // Default behaviour
    public PlantRangedAttackGoal(T plant) {
        this(plant, true, 180, false, plant.getFollowRange(), plant.getFollowRange());
    }

    public PlantRangedAttackGoal(T plant, double minimumRange, double maximumRange) {
        this(plant, true, 180, false, minimumRange, maximumRange);
    }

    public PlantRangedAttackGoal(T plant, boolean aimAtLocInstead) {
        this(plant, true, 180, aimAtLocInstead, plant.getFollowRange(), plant.getFollowRange());
    }

    public PlantRangedAttackGoal(T plant, boolean aimAtLocInstead, double minimumRange, double maximumRange) {
        this(plant, true, 180, aimAtLocInstead, minimumRange, maximumRange);
    }

    public PlantRangedAttackGoal(T plant, boolean postAttackRandomDelay, double verticalOffset) {
        this(plant, postAttackRandomDelay, verticalOffset, false, plant.getFollowRange(), plant.getFollowRange());
    }

    public PlantRangedAttackGoal(T abstractPlant, GoalInfo info) {
        setFlags(EnumSet.of(Flag.LOOK));
        plant = abstractPlant;
        postAttackRandomDelay = info.isPostAttackRandomDelay();
        verticalOffset = info.getVerticalOffset();
        aimAtLocInstead = info.isAimAtLocInstead();
        minRange = plant.getFollowRange();
        maxRange = plant.getFollowRange();
    }

    public PlantRangedAttackGoal(T abstractPlant, boolean randomDelay, double yOffset, boolean altAim, double minimumRange, double maximumRange) {
        setFlags(EnumSet.of(Flag.LOOK));
        plant = abstractPlant;
        postAttackRandomDelay = randomDelay;
        verticalOffset = yOffset;
        aimAtLocInstead = altAim;
        minRange = minimumRange;
        maxRange = maximumRange;
    }

    public boolean canUse() {
        LivingEntity livingentity = plant.getTarget();
        return livingentity != null && livingentity.isAlive() && plant.isPlantAlive() && plant.level().getDifficulty() != Difficulty.PEACEFUL;
    }

    @Override
    public boolean canContinueToUse() {
        return !plant.isSleeping() && super.canContinueToUse();
    }

    public void start() {
        double baseValue = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        if (!plant.getChamberPersistence()) plant.setShotAmount(plant.getDefaultShotAmount());
        plant.setActTick((int) Math.max(Mth.randomBetweenInclusive(RandomSource.create(plant.getRandom().nextInt()), plant.getMinActionDelay(), plant.getMaxActionDelay())/baseValue, 2));
        isAnimStarted = false;
        plant.setAggressive(true);
    }

    @Override
    public void stop() {
        plant.setAct(false);
        plant.setActTick(plant.getDefaultActionDelay());
        plant.setLastActTick(0);
        plant.setAggressive(false);
    }

    @Override
    public boolean requiresUpdateEveryTick() { return plant.getTarget() != null; }

    public void tick() {
        LivingEntity target = plant.getTarget();
        double d0 = 1;
        if (target != null) {
            setLookAtEntity(target, aimAtLocInstead);
            d0 = plant.distanceToSqr(target);
        }
        checkAndPerformActions(target, d0);
    }

    public void checkAndPerformActions(Entity target, double distance) {
        double attackSpeed = plant.getActionSpeed();
        boolean shouldTick = plant.getActTick() < plant.getDefaultActionDelay();
        if (distance < Mth.square(plant.getFollowRange()) || isAnimStarted) {
            if (target != null && plant.hasLineOfSight(target) || isAnimStarted) {
                plant.setActTick(plant.getActTick() - 1);
            }
            if (isTimeToStartAnim()) {
                plant.setAct(plant.actConfig().actionState());
                plant.prepareAttack();
                isAnimStarted = true;
            }
            if (isTimeToStartShooting()) {
                if (isAnimStarted) {
                    plant.setLastActTick(plant.getLastActTick() + 1);
                }
                if (plant.getShotAmount() > 0) {
                    plant.setShotAmount(plant.getShotAmount() - 1);
                    float attackInterval = (float) Math.max(plant.getActInterval() / attackSpeed, 0);
                    plant.setActTick(attackInterval);
                    if (plant.getAnimDelay() <= 0 && plant.repeatActionAnim()) plant.sendAnimEvent(1, false);
                    plant.playAttackSound();
                    plant.performAttack(plant.getAttackDamage());
                } else {
                    plant.setAct(false);
                    isAnimStarted = false;
                    plant.setShotAmount(plant.getDefaultShotAmount());
                    plant.setActTick((float) Math.max((plant.getMinActionDelay() + (postAttackRandomDelay ? plant.getRandom().nextInt(5) : 0))/attackSpeed, 1));
                }
            }
        } else {
            plant.setAct(false);
            plant.setTarget(null);
        }
    }

    public boolean isTimeToStartShooting() { return plant.getActTick() <= 0; }

    public boolean isTimeToStartAnim() {
        return plant.getActTick() <= plant.getAnimDelay() && !isAnimStarted;
    }

    public void setLookAtEntity(LivingEntity entity, boolean aimAtLocInstead) {
        if (aimAtLocInstead) plant.getLookControl().setLookAt(entity);
        else plant.getLookControl().setLookAt(entity, 180, (float) verticalOffset);
    }

    public static class GoalInfo {
        public boolean postAttackRandomDelay = true;
        public double verticalOffset = 180;
        public boolean aimAtLocInstead = false;

        public boolean isPostAttackRandomDelay() {
            return postAttackRandomDelay;
        }

        public double getVerticalOffset() {
            return verticalOffset;
        }

        public boolean isAimAtLocInstead() {
            return aimAtLocInstead;
        }

        public GoalInfo setPostAttackRandomDelay(boolean value) {
            postAttackRandomDelay = value;
            return this;
        }

        public GoalInfo setVerticalOffset(double value) {
            verticalOffset = value;
            return this;
        }

        public GoalInfo setAimAtLocInstead(boolean value) {
            aimAtLocInstead = value;
            return this;
        }
    }
}
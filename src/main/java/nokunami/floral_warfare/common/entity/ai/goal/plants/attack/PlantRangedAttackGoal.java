package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.EnumSet;

public class PlantRangedAttackGoal<T extends BasePlant & IRangedAttacker> extends Goal {
    public int attackTime;
    public boolean postAttackRandomDelay;
    public boolean isAnimStarted;
    public double verticalOffset;
    public boolean aimAtLocInstead;
    public double verticalRange;
    public final T plant;

    // Default behaviour
    public PlantRangedAttackGoal(T plant) {
        this(plant, true, 180, false);
    }

    public PlantRangedAttackGoal(T plant, boolean aimAtLocInstead) {
        this(plant, true, 180, aimAtLocInstead);
    }

    public PlantRangedAttackGoal(T plant, boolean postAttackRandomDelay, double verticalOffset) {
        this(plant, postAttackRandomDelay, verticalOffset, false);
    }

    public PlantRangedAttackGoal(T abstractPlant, boolean postAttackRandomDelay, double verticalOffset, boolean altAim) {
        setFlags(EnumSet.of(Flag.LOOK));
        plant = abstractPlant;
        this.postAttackRandomDelay = postAttackRandomDelay;
        this.verticalOffset = verticalOffset;
        aimAtLocInstead = altAim;
    }

    public boolean canUse() {
        LivingEntity livingentity = plant.getTarget();
//        if (livingentity != null && livingentity.isAlive() && plant.isPlantAlive()) {
//            return plant.level().getDifficulty() != Difficulty.PEACEFUL;
//        } else return false;
        return livingentity != null && livingentity.isAlive() && plant.isPlantAlive() && plant.level().getDifficulty() != Difficulty.PEACEFUL;
    }

    @Override
    public boolean canContinueToUse() {
        return !plant.isPlantSleeping() && super.canContinueToUse();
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
        plant.setLastActTick(0);
        plant.setAggressive(false);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return plant.getTarget() != null;
    }

    public void tick() {
        plant.setActTick(plant.getActTick() - 1);
        LivingEntity target = plant.getTarget();
        if (target != null) {
            setLookAtEntity(target, aimAtLocInstead);
            double d0 = plant.distanceToSqr(target);
            checkAndPerformActions(d0);
        }
    }

    public void checkAndPerformActions(double distance) {
        double attackSpeed = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        if (distance < Mth.square(plant.getAttributeValue(Attributes.FOLLOW_RANGE))) {
            if (isTimeToStartAnim()) {
                plant.setAct(plant.actConfig().actionState());
                plant.sendAnimEvent(1, false);
                isAnimStarted = true;
            }
            if (isTimeToStartShooting()) {
                if (isAnimStarted) {
                    plant.setLastActTick(plant.getLastActTick() + 1);
                }
                if (plant.getShotAmount() > 0) {
                    plant.setShotAmount(plant.getShotAmount() - 1);
                    float attackInterval = (float) Math.max(plant.getActInterval()/attackSpeed, 0);
//                    plant.setActTick((float) Math.max(plant.getActInterval()/attackSpeed, 0));
                    plant.setActTick(attackInterval);
                    if (plant.getAnimDelay() <= 0 && plant.repeatActionAnim()) plant.sendAnimEvent(1, false);
                    plant.playAttackSound();
                    plant.performRangedAttack(plant.getAttackDamage());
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
        return plant.getAnimDelay() > 0 && plant.getActTick() == plant.getAnimDelay() && !isAnimStarted;
    }

    public void setLookAtEntity(LivingEntity entity, boolean aimAtLocInstead) {
        if (aimAtLocInstead) plant.getLookControl().setLookAt(entity);
        else plant.getLookControl().setLookAt(entity, 180, (float) verticalOffset);
    }
}
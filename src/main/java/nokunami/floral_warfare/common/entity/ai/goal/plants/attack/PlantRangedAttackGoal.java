package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.IRangedAttacker;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

import java.util.EnumSet;

public class PlantRangedAttackGoal<T extends AbstractPlant & IRangedAttacker> extends Goal {
    public int attackTime;
    public int minAttackTime;
    public int maxAttackTime;
    public int timeToStartAnim;
    public boolean postAttackRandomDelay;
    public boolean anim;
    public double verticalOffset;
    public boolean aimAtLocInstead;
    public final T plant;

    // Default behaviour
    public PlantRangedAttackGoal(T plant) {
        this(plant, 15, 24, true, 30, false);
    }

    public PlantRangedAttackGoal(T plant, boolean aimAtLocInstead) {
        this(plant, 15, 24, true, 30, aimAtLocInstead);
    }

    public PlantRangedAttackGoal(T plant, boolean postAttackRandomDelay, double verticalOffset) {
        this(plant, 15, 24, postAttackRandomDelay, verticalOffset, false);
    }

    public PlantRangedAttackGoal(T plant, int minAttackTime, int maxAttackTime) {
        this(plant, minAttackTime, maxAttackTime, true, 30, false);
    }

    public PlantRangedAttackGoal(T plant, int minAttackTime, int maxAttackTime, boolean postAttackRandomDelay, double verticalOffset, boolean aimAtLocInstead) {
        this.setFlags(EnumSet.of(Flag.LOOK));
        this.plant = plant;
        this.minAttackTime = minAttackTime;
        this.maxAttackTime = maxAttackTime;
        this.postAttackRandomDelay = postAttackRandomDelay;
        this.verticalOffset = verticalOffset;
        this.aimAtLocInstead = aimAtLocInstead;
    }

    public boolean canUse() {
        LivingEntity livingentity = plant.getTarget();
        if (livingentity != null && livingentity.isAlive() && !plant.isPlantSleeping()) {
            return plant.level().getDifficulty() != Difficulty.PEACEFUL;
        } else {
            return false;
        }
    }

    @Override
    public boolean canContinueToUse() {
        return !plant.isPlantSleeping() && super.canContinueToUse();
    }

    public void start() {
        double baseValue = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        this.attackTime = (int) Math.max(Mth.randomBetweenInclusive(RandomSource.create(plant.getRandom().nextInt()), minAttackTime, maxAttackTime)/baseValue, 2);
        plant.setShotAmount(plant.getDefaultShotAmount());
        timeToStartAnim = plant.getAnimationDelay();
        anim = false;
    }

    public void tick() {
        --this.attackTime;
        LivingEntity livingentity = plant.getTarget();
        double attackSpeed = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        if (livingentity != null) {
            setLookAtEntity(livingentity, aimAtLocInstead);
            double d0 = plant.distanceToSqr(livingentity);
            if (d0 < (double)400.0F) {
                if (this.timeToStartAnim > 0 && this.attackTime == this.timeToStartAnim && !anim) {
//                    plant.startActionAnim1Event(false);
                    plant.sendAnimEvent(1, false);
                    anim = true;
                } else if (this.attackTime <= 0) {
                    if (plant.getShotAmount() > 0) {
                        plant.setShotAmount(plant.getShotAmount() - 1);
                        this.attackTime = (int) Math.max(plant.getShootingInterval()/attackSpeed, 0);
//                        if (this.timeToStartAnim <= 0) plant.startActionAnim1Event(false);
                        if (this.timeToStartAnim <= 0) plant.sendAnimEvent(1, false);
                        plant.performRangedAttack();
                    } else {
                        anim = false;
                        plant.setShotAmount(plant.getDefaultShotAmount());
                        this.attackTime = (int) Math.max((minAttackTime + (postAttackRandomDelay ? plant.getRandom().nextInt(5) : 0))/attackSpeed, 1);
                    }
                }
            } else plant.setTarget(null);
        }
    }

    public void setLookAtEntity(LivingEntity entity, boolean aimAtLocInstead) {
//        if (aimAtLocInstead) plant.getLookControl().setLookAt(entity);
//        else plant.getLookControl().setLookAt(entity, 180, (float) verticalOffset);
        plant.getLookControl().setLookAt(entity, 180, (float) verticalOffset);
    }
}

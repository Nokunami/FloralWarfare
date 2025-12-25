package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;

import java.util.EnumSet;

public class ExplodingAttackGoal<T extends AbstractExplodingPlant> extends Goal {
    float timeToExplode;
    float distToAttack;
    float distToExplode;
    boolean attackWhenTamed;
    public boolean isAnimStarted;
    public final T plant;

    public ExplodingAttackGoal(T exlodingPlant, int explodeTIme, float distanceToExplode) {
        this(exlodingPlant, explodeTIme, 0, distanceToExplode, false);
    }

    public ExplodingAttackGoal(T exlodingPlant, int explodeTIme, float distanceToAttack, float distanceToExplode) {
        this(exlodingPlant, explodeTIme, distanceToAttack, distanceToExplode, true);
    }

    public ExplodingAttackGoal(T exlodingPlant, int explodeTIme, float distanceToAttack, float distanceToExplode, boolean attack) {
        setFlags(EnumSet.of(Flag.LOOK));
        plant = exlodingPlant;
        timeToExplode = explodeTIme;
        distToAttack = distanceToAttack;
        distToExplode = Mth.square(distanceToExplode);
        attackWhenTamed = attack;
    }

    @Override
    public boolean canUse() {
        LivingEntity livingentity = plant.getTarget();
        return livingentity != null && livingentity.isAlive() && plant.isPlantAlive() && plant.level().getDifficulty() != Difficulty.PEACEFUL;
    }

    @Override
    public boolean canContinueToUse() { return !plant.isPlantSleeping() && super.canContinueToUse(); }

    @Override
    public void start() {
        plant.setActTick(plant.getDefaultActionDelay());
        plant.setAggressive(true);
        isAnimStarted = false;
    }

    @Override
    public void stop() {
        plant.setActTick(plant.getDefaultActionDelay());
        plant.setAggressive(false);
        plant.setPrimed(false);
        isAnimStarted = false;
        plant.setTarget(null);
    }

    public void tick() {
        LivingEntity target = plant.getTarget();
        if (target != null) {
            plant.getLookControl().setLookAt(target);
            double d0 = plant.distanceToSqr(target);
            checkAndPerformActions(d0);
        }
    }

    public void checkAndPerformActions(double distance) {
        if (distance < plant.getAttributeValue(Attributes.FOLLOW_RANGE)) {
            if (plant.isTame() && attackWhenTamed) {
                if (distance < distToAttack) {
                    plant.setActTick(plant.getActTick() - 1);
                    if (isTimeToStartAnim()) {
                        plant.setAct(plant.actConfig().actionState());
                        plant.sendAnimEvent(2, false);
                        isAnimStarted = true;
                    }
                    if (isTimeToStartAttacking()) {
                        plant.performAttack(plant.getAttackDamage());
                        plant.setActTick(plant.actConfig().getDefaultActTick());
                        isAnimStarted = false;
                    }
                }
            } else if ((!plant.isTame() || plant.isManuallyActivated()) && plant.getExplosionCooldown() <= 0 && distance < distToExplode) {
                plant.setFuseTime(plant.getFuseTime() + 1);
                if (plant.getFuseTime() == 1) {
                    plant.fuseSound();
                    plant.sendAnimEvent(1);
                }
                plant.setPrimed(plant.getFuseTime() > plant.getExplodeTime() && !plant.isPrimed());
                if (plant.isPrimed()) plant.explode(plant.getExplodeAttackDamage());
            }
        } else plant.setTarget(null);
    }

    public boolean isTimeToStartAttacking() { return plant.getActTick() <= 0; }

    public boolean isTimeToStartAnim() {
        return plant.getAnimDelay() > 0 && plant.getActTick() == plant.getAnimDelay() && !isAnimStarted;
    }
}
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
    public boolean isAnimStarted;
    public boolean hasExploded;
    public final T plant;

    private final double speedModifier;
    private final boolean followingTargetEvenIfNotSeen;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private int ticksUntilNextPathRecalculation;

    public ExplodingAttackGoal(T exlodingPlant, int explodeTIme, float distanceToExplode) {
        this(exlodingPlant, 1, false, explodeTIme, 0, distanceToExplode);
    }

    public ExplodingAttackGoal(T exlodingPlant, int explodeTIme, float distanceToAttack, float distanceToExplode) {
        this(exlodingPlant, 1, false, explodeTIme, distanceToAttack, distanceToExplode);
    }

    public ExplodingAttackGoal(T exlodingPlant, double speed, boolean mustSee, int explodeTIme, float distanceToAttack, float distanceToExplode) {
        setFlags(EnumSet.of(Flag.LOOK));
        plant = exlodingPlant;
        speedModifier = speed;
        followingTargetEvenIfNotSeen = mustSee;
        timeToExplode = explodeTIme;
        distToAttack = distanceToAttack;
        distToExplode = Mth.square(distanceToExplode);
    }

    @Override
    public boolean canUse() {
        LivingEntity livingentity = plant.getTarget();
        return livingentity != null && livingentity.isAlive() && plant.isPlantAlive() && plant.getExplosionCooldown() <= 0 && plant.level().getDifficulty() != Difficulty.PEACEFUL;
    }

    @Override
    public boolean canContinueToUse() { return !plant.isPlantSleeping() && super.canContinueToUse(); }

    @Override
    public boolean requiresUpdateEveryTick() { return plant.getTarget() != null; }

    @Override
    public void start() {
        plant.setActTick(plant.getDefaultActionDelay());
        plant.setAggressive(true);
        plant.setFuseTime(0);
        plant.setPrimed(false);
        isAnimStarted = false;
        hasExploded = false;
    }

    @Override
    public void stop() {
        plant.setActTick(plant.getDefaultActionDelay());
        plant.setAggressive(false);
        plant.setFuseTime(0);
        plant.setPrimed(false);
        isAnimStarted = false;
        hasExploded = false;
        plant.setTarget(null);
    }

    public void tick() {
        LivingEntity target = plant.getTarget();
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
        if (distance < plant.getAttributeValue(Attributes.FOLLOW_RANGE)) {
            boolean attack = (!plant.isManuallyActivated() && plant.isTamed());
            boolean explode = (plant.isManuallyActivated() || !plant.isTamed());
            if (attack && distance <= distToAttack || explode && distance <= distToExplode) {
                plant.setActTick(plant.getActTick() - 1);
                if (timeToStartAnim()) {
                    isAnimStarted = true;
                    hasExploded = false;
                    plant.sendAnimEvent(1);
                    plant.fuseSound();
                    plant.setAct(plant.actConfig().actionState());
                }
                if (isTimeToStartAttacking()) {
                    isAnimStarted = false;
                    hasExploded = true;
                    if (explode) {
                        plant.explode(plant.getExplodeAttackDamage());
                        plant.setActTick(plant.getDefaultExplosionCooldown());
                    } else {
                        plant.performAttack(plant.getAttackDamage());
                        plant.setActTick(plant.getDefaultActionDelay());
                    }
                }
            }
        } else plant.setTarget(null);
    }

    public boolean timeToStartAnim() { return plant.getActTick() <= plant.getAnimDelay() && !isAnimStarted; }

    public boolean isTimeToStartAttacking() { return plant.getActTick() <= 0 && !hasExploded; }
}
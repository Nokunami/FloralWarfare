package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.api.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class ProduceSunGoal<T extends BasePlant & ISunProducer> extends Goal {
    private final T plant;
    private boolean isAnimStarted;
    private final double horizontalRange;

    private final double speedModifier;
    private final boolean followingEvenIfNotSeen;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private int ticksUntilNextPath;

    public ProduceSunGoal(T sunProducer) {
        this(sunProducer, 1, false);
    }

    public ProduceSunGoal(T sunProducer, double speed, boolean mustSee) {
        this(sunProducer, speed, mustSee, 8);
    }

    public ProduceSunGoal(T sunProducer, double speed, boolean mustSee, double range) {
        plant = sunProducer;
        speedModifier = speed;
        followingEvenIfNotSeen = mustSee;
        horizontalRange = range;
    }

    public boolean canUse() { return plant.canPerformActions() || plant.getSunTarget() != null && plant.getSolarBank() > 0; }

    public void start() {
        plant.setActTick(plant.getDefaultActionDelay());
        isAnimStarted = false;
    }

    public boolean requiresUpdateEveryTick() { return plant.getSunTarget() != null; }

    public void tick() {
        LivingEntity target = plant.getSunTarget();
        if (target != null) {
            if (target instanceof ISolarPower sun && !sun.requestForSun() || plant.distanceToSqr(target) > Mth.square(horizontalRange) || target.isSpectator()) plant.setSunTarget(null);
            plant.getLookControl().setLookAt(target);
            if (!plant.isRooted()) {
                double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
                ticksUntilNextPath = Math.max(ticksUntilNextPath - 1, 0);
                if ((followingEvenIfNotSeen ||
                        plant.getSensing().hasLineOfSight(target))
                        && ticksUntilNextPath <= 0
                        && (pathedTargetX == 0 && pathedTargetY == 0 && pathedTargetZ == 0 || target.distanceToSqr(pathedTargetX, pathedTargetY, pathedTargetZ) >= 1 || plant.getRandom().nextFloat() < 0.05F)) {
                    pathedTargetX = target.getX();
                    pathedTargetY = target.getY();
                    pathedTargetZ = target.getZ();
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
        }
        checkAndPerformActions();
    }

    private void checkAndPerformActions() {
//        double attackSpeed = plant.getAttributeValue(Attributes.ATTACK_SPEED);
        double attackSpeed = plant.getActionSpeed();
        if (!plant.pauseSunProduction()) {
            float tick = (float) (plant.getActTick() - plant.getAttributeValue(Attributes.ATTACK_SPEED));
            if (tick < plant.getAnimDelay()) tick = plant.getActTick() - 1;
            plant.setActTick(tick);
        }

        if (timeToStartAnim()) {
            plant.sendAnimEvent(1, false);
            isAnimStarted = true;
        }
        if (timeToProduceSun()) {
            plant.dropSun();
            plant.playAttackSound();
            plant.setActTick((float) (plant.getDefaultActionDelay()/attackSpeed));
            if (plant.level().isNight()) plant.setSolarBank(Math.max(plant.getSolarBank() - 1, 0));
            isAnimStarted = false;
        }
    }

    public boolean timeToStartAnim() { return plant.getActTick() <= plant.getAnimDelay() && !isAnimStarted && plant.isProducingSun(); }
    public boolean timeToProduceSun() { return plant.getActTick() <= 0; }
}
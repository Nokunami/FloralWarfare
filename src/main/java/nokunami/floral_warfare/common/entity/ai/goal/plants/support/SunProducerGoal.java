package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class SunProducerGoal<T extends BasePlant & ISunProducer> extends Goal {
    private final T plant;
    private boolean isAnimStarted;
    private final double horizontalRange;

    private boolean isActionPerformed;
    private final double speedModifier;
    private final boolean followingEvenIfNotSeen;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private int ticksUntilNextPath;

    public SunProducerGoal(T sunProducer) { this(sunProducer, 1, false); }

    public SunProducerGoal(T sunProducer, double speed, boolean mustSee) { this(sunProducer, speed, mustSee, 8); }

    public SunProducerGoal(T sunProducer, double speed, boolean mustSee, double range) {
        plant = sunProducer;
        speedModifier = speed;
        followingEvenIfNotSeen = mustSee;
        horizontalRange = range;
    }

    public boolean canUse() { return plant.canUseActionGoal(null); }

    public void start() {
        ticksUntilNextPath = 0;
        plant.setActTick(plant.getDefaultDelay());
        isAnimStarted = false;
    }

    public boolean requiresUpdateEveryTick() { return plant.getSunTarget() != null || plant.getActTick() <= plant.getStartAnimDelay(); }

    public void tick() {
        LivingEntity target = plant.getSunTarget();
        if (target != null) {
            double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
            if (target instanceof ISolarPower sun && !sun.requestForSun() || plant.distanceToSqr(target) > Mth.square(horizontalRange) || target.isSpectator()) plant.setSunTarget(null);
            plant.getLookControl().setLookAt(target);
            if (!plant.isRooted() && plant.distanceToSqr(target) > Mth.square(3)) {
                if (--ticksUntilNextPath <= 0) {
                    ticksUntilNextPath = adjustedTickDelay(5);
                    plant.getNavigation().moveTo(target, 1);
                }
            }
        }
        checkAndPerformActions();
    }

    private void checkAndPerformActions() {
        if (!plant.pauseSunProduction()) {
            plant.setActTick((float) (plant.getActTick() - (plant.getActTick() <= plant.getStartAnimDelay() ? 1 : plant.getActionSpeed())));
        }

        if (timeToStartAnim()) {
            isAnimStarted = true;
            plant.preAction();
        }
        if (timeToProduceSun()) {
            if (!isActionPerformed) {
                plant.performAction(plant.getAttackDamage());
                plant.playAttackSound();
                if (plant.level().isNight()) plant.getBank().addSolarBank(-1);
                isActionPerformed = true;
            }
            plant.postActionTick();
            if (reset()) {
                plant.setActTick(plant.getDefaultDelay());
                plant.invalidateAction();
                isActionPerformed = false;
                isAnimStarted = false;
            }
        }
        //TODO: add heal target logic.
    }

    public boolean timeToStartAnim() { return plant.getActTick() <= plant.getStartAnimDelay() && !isAnimStarted && plant.isProducingSun(); }
    public boolean timeToProduceSun() { return plant.getActTick() <= plant.getPostAnimDelay(); }
    public boolean reset() { return plant.getActTick() <= 0; }
}
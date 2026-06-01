package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

public class newChomperChompGoal<T extends BasePlant & IChomper> extends Goal {
    public T mob;

    public boolean isAnimStarted;
    public boolean isActionPerformed;

    public newChomperChompGoal(T plant) {
        mob = plant;
        setFlags(EnumSet.of(Flag.LOOK));
    }

    public boolean canUse() {
        LivingEntity target = mob.getTarget();
        return mob.canUseActionGoal(target) || isActionPerformed;
    }

    @Override public boolean canContinueToUse() { return isActionPerformed || canUse(); }

    @Override public void start() {
        isAnimStarted = false;
        isActionPerformed = false;
        mob.setAggressive(true);
        mob.startAction();
    }

    @Override
    public void stop() {
        isAnimStarted = false;
        isActionPerformed = false;
        LivingEntity livingentity = mob.getTarget();
        if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(livingentity)) mob.setTarget(null);
        mob.setAggressive(false);
        mob.stopAction();
    }

    @Override public boolean requiresUpdateEveryTick() { return mob.isAggressive() || isActionPerformed || isAnimStarted; }

    @Override
    public void tick() {
        LivingEntity target = mob.getTarget();
        double d0 = 1;
        if (target != null) {
            mob.getLookControl().setLookAt(target, 30, 30);
            d0 = mob.getPerceivedTargetDistanceSquareForMeleeAttack(target);
        }
        checkAndPerformChomp(target, d0);
    }

    public void checkAndPerformChomp(LivingEntity food, double distance) {
        if (food != null && isFoodWithinDistance(food, distance) || isActionPerformed) {
            mob.setActTick((float) (mob.getActTick() - mob.getActionSpeed()));
            if (isTimeToStartChompAnimation()) {
                isAnimStarted = true;
                mob.setChompState(1);
            }
            if (isTimeToChomp()) {
                isActionPerformed = true;
                if (food != null) {
                    mob.getLookControl().setLookAt(food);
                    mob.chomp(food);
                }
                if (mob.getChewingTime() > 0) mob.setChompState(2);
                mob.playAttackSound();
            }
            if (resetChompCooldown()) {
                isAnimStarted = false;
                isActionPerformed = false;
                mob.invalidateAction();
            }
        } else mob.invalidateAction();
    }

    public boolean isFoodWithinDistance(LivingEntity food, double distance) { return distance <= getAttackReachSqr(food) * 1.5; }
    public double getAttackReachSqr(LivingEntity target) { return mob.getBbWidth() * 2.0F * mob.getBbWidth() * 2.0F + target.getBbWidth(); }

    public boolean isTimeToStartChompAnimation() { return mob.getActTick() <= (mob.getStartAnimDelay()) && !isAnimStarted; }
    public boolean isTimeToChomp() { return mob.getActTick() <= mob.getPostAnimDelay() && !isActionPerformed; }
    public boolean resetChompCooldown() { return mob.getActTick() <= 0; }
}

package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.IChomper;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.EnumSet;

public class ChomperChompGoal<T extends AbstractPlant & IChomper> extends Goal {
    public T mob;
    public boolean anim;
    public int cooldownBetweenChomps;

    public ChomperChompGoal(T plant) {
        this.mob = plant;
    }

    @Override
    public boolean canUse() {
        return mob.canPerformActions() && !mob.isPlantSleeping() && mob.isPlantAlive();
    }

    @Override
    public boolean canContinueToUse() {
        return !mob.isChewing();
//        return super.canContinueToUse();
    }

    @Override
    public void start() {
        cooldownBetweenChomps = 20;
        anim = false;
    }

    @Override
    public void stop() {
        cooldownBetweenChomps = 20;
        mob.setChomp(false);
    }

    protected void checkAndPerformAttack(@NotNull LivingEntity food, double distance) {
        if (isFoodWithinDistance(food, distance)) {
            if (isTimeToStartChompAnimation()) {
                mob.setChomp(true);
//                mob.startActionAnim1Event(true);
                mob.sendAnimEvent(1);
                anim = true;
                this.setFlags(EnumSet.of(Flag.TARGET));
            }
            if (isTimeToChomp()) {
//                chomp(food);
                mob.chomp(food);
                this.resetChompCooldown();
                this.setFlags(EnumSet.of(Flag.LOOK));
            }
        } else {
            resetChompCooldown();
            mob.setChomp(false);
        }
    }

    boolean isFoodWithinDistance(LivingEntity food, double distance) {
        return distance <= this.getAttackReachSqr(food) * 1.5;
    }

    protected void resetChompCooldown() {
        this.cooldownBetweenChomps = this.adjustedTickDelay(20);
        anim = false;
    }

    public boolean isTimeToStartChompAnimation() {
        return this.cooldownBetweenChomps <= 5 && !anim;
    }

    public boolean isTimeToChomp() {
        return this.cooldownBetweenChomps <= 0;
    }

    protected int getTicksUntilNextAttack() {
        return this.cooldownBetweenChomps;
    }

//    public void chomp(LivingEntity food) {
//        if (!((food.getBbWidth() > 1.6 || food.getBbHeight() > 2) || !food.getType().is(FWTags.UNCHOMPABLE))) {
//            mob.chomp(food);
//        } else {
//            mob.doHurtTarget(food);
//        }
//        cooldownBetweenChomps = 20;
//        this.resetChompCooldown();
//    }

    @Override
    public void tick() {
        LivingEntity livingentity = this.mob.getTarget();
        if (livingentity != null) {
            this.mob.getLookControl().setLookAt(livingentity, 30.0F, 30.0F);
            double d0 = this.mob.getPerceivedTargetDistanceSquareForMeleeAttack(livingentity);
            this.checkAndPerformAttack(livingentity, d0);
            this.cooldownBetweenChomps = Math.max(this.cooldownBetweenChomps - 1, 0);
        }
    }

    protected double getAttackReachSqr(LivingEntity target) {
        return this.mob.getBbWidth() * 2.0F * this.mob.getBbWidth() * 2.0F + target.getBbWidth();
    }
}

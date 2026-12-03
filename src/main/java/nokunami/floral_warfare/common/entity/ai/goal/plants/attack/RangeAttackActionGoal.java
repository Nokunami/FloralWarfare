package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class RangeAttackActionGoal<T extends AbstractPlant> extends AbstractActionGoal<T> {
    public boolean postAttackRandomDelay;
    public double verticalOffset;
    public boolean aimAtLocInstead;
    public double minRange;
    public double maxRange;

    public LivingEntity target;

    public RangeAttackActionGoal(T plant) { this(plant, Info.info(plant.getFollowRange())); }
    public RangeAttackActionGoal(T plant, Info info) {
        super(plant);
        postAttackRandomDelay = info.postAttackRandomDelay;
        verticalOffset = info.verticalOffset;
        aimAtLocInstead = info.aimAtLocInstead;
        minRange = info.minRange;
        maxRange = info.maxRange;
        setAggressive(true);
    }

    @Override
    public boolean defaultCanUse() {
        target = entity.getTarget();
//        return (target != null && target.distanceTo(entity) < minRange) || (isAnimStarted/* || isActionPerformed*/);
        double dist = target != null ? target.distanceTo(entity) : 0;
        return (target != null && dist < minRange) || (isAnimStarted || isActionPerformed);
    }

    @Override
    public void tick() {
        target = entity.getTarget();
        super.tick();
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

//    @Override public boolean shouldTickAction() { return (target != null && target.distanceTo(entity) < minRange) || isActionPerformed; }
//    @Override public boolean shouldTickAction() { return (target != null && target.distanceTo(entity) < minRange) || isActionPerformed; }
//    @Override public boolean shouldTickAction() { return super.shouldTickAction(); }

    @Override public boolean defaultTickAction() {
        double dist = target != null ? target.distanceTo(entity) : 0;
        return (target != null && dist < minRange) || (isAnimStarted || isActionPerformed);
    }

//    @Override public boolean timeToResetCycle() { return super.timeToResetCycle() && entity.getAmmoAmount() <= 0; }
//    @Override public boolean timeToResetCycle() { return plant.getAmmoAmount() <= 0 ? super.timeToResetCycle() : ; }

    public static class Info {
        public boolean postAttackRandomDelay = false;
        public double verticalOffset = 180;
        public boolean aimAtLocInstead = false;
        public double minRange;
        public double maxRange;

        public static Info info(double maximum) {
            return new Info().range(maximum);
        }
        public static Info info(double minimum, double maximum) {
            return new Info().range(minimum, maximum);
        }

        public boolean postAttackRandomDelay() { return postAttackRandomDelay; }
        public double verticalOffset() { return verticalOffset; }
        public boolean aimAtLocInstead() { return aimAtLocInstead; }
        public double minRange() { return minRange; }
        public double maxRange() { return maxRange; }

        public Info postAttackRandomDelay(boolean b) { postAttackRandomDelay = b; return this; }
        public Info verticalOffset(double offset) { verticalOffset = offset; return this; }
        public Info aimAtLocInstead(boolean b) { aimAtLocInstead = b; return this; }
        public Info range(double maximum) { return range(maximum, maximum); }
        public Info range(double minimum, double maximum) { minRange = minimum; maxRange = maximum; return this; }
    }
}
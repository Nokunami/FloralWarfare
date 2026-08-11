package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.api.common.plantTypes.IExplodingPlant;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class ExplodeActionGoal<T extends AbstractPlant & IExplodingPlant> extends AbstractActionGoal<T> {
    public double minRange;
    public double maxRange;

    public LivingEntity target;

    public ExplodeActionGoal(T plant) { this(plant, Info.info(plant.getFollowRange())); }
    public ExplodeActionGoal(T plant, Info info) {
        super(plant);
        minRange = info.minRange;
        maxRange = info.maxRange;
        setAggressive(true);
//        setFlags(EnumSet.of(Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return super.canUse() || isAnimStarted;
    }

    @Override
    public void start() {
        entity.setFuseTime(0);
        entity.setPrimed(true);
        super.start();
    }

    @Override
    public void stop() {
        entity.setFuseTime(0);
        entity.setPrimed(false);
        super.stop();
    }

    @Override
    public void tick() {
        super.tick();
        target = entity.getTarget();
        if (target != null) {
            setLookAtEntity(target);
        }
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override
    protected void preAction() {
        entity.fuseSound();
        super.preAction();
    }

//    @Override public boolean shouldTickAction() {
//        return (
//                (target != null && target.distanceTo(entity) < minRange) || isAnimStarted || isActionPerformed
//        ) && entity.getCooldown() <= 0;
//    }
    @Override
    public boolean defaultTickAction() {
        return ((target != null && target.distanceTo(entity) < minRange) || isAnimStarted || isActionPerformed) && entity.getCooldown() <= 0;
    }
    @Override public boolean timeToStartAnim() { return target != null && target.distanceTo(entity) < minRange && super.timeToStartAnim(); }

    public void setLookAtEntity(LivingEntity entity) { if (!this.entity.isPlantSleeping()) this.entity.getLookControl().setLookAt(entity.getX(), entity.getY(), entity.getZ()); }

    public static class Info {
        public double minRange;
        public double maxRange;

        public static Info info(double maximum) { return new Info().range(maximum); }
        public static Info info(double minimum, double maximum) { return new Info().range(minimum, maximum); }

        public Info range(double maximum) { return range(maximum, maximum); }
        public Info range(double minimum, double maximum) { minRange = minimum; maxRange = maximum; return this; }
    }
}
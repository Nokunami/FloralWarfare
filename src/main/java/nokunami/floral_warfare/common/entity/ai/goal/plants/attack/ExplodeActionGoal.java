package nokunami.floral_warfare.common.entity.ai.goal.plants.attack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.api.common.plantTypes.IExplodingPlant;
import nokunami.floral_warfare.api.common.plantTypes.IRangedAttacker;
import nokunami.floral_warfare.common.entity.ai.goal.plants.AbstractActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.EnumSet;
import java.util.List;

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
        plant.setFuseTime(0);
        plant.setPrimed(true);
        super.start();
    }

    @Override
    public void stop() {
        plant.setFuseTime(0);
        plant.setPrimed(false);
        super.stop();
    }

    @Override
    public void tick() {
        super.tick();
        target = plant.getTarget();
        if (target != null) {
            setLookAtEntity(target);
        }
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override
    protected void preAction() {
        plant.fuseSound();
        super.preAction();
    }

    @Override public boolean shouldTickAction() {
        return (
                (target != null && target.distanceTo(plant) < minRange) || isAnimStarted || isActionPerformed
        ) && plant.getCooldown() <= 0;
    }
    @Override public boolean timeToStartAnim() { return target != null && target.distanceTo(plant) < minRange && super.timeToStartAnim(); }

    public void setLookAtEntity(LivingEntity entity) { if (!plant.isPlantSleeping()) plant.getLookControl().setLookAt(entity.getX(), entity.getY(), entity.getZ()); }

    public static class Info {
        public double minRange;
        public double maxRange;

        public static Info info(double maximum) { return new Info().range(maximum); }
        public static Info info(double minimum, double maximum) { return new Info().range(minimum, maximum); }

        public Info range(double maximum) { return range(maximum, maximum); }
        public Info range(double minimum, double maximum) { minRange = minimum; maxRange = maximum; return this; }
    }
}
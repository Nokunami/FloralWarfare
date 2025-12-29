package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.api.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.function.Predicate;

public class SunDonatorGoal<T extends LivingEntity, M extends BasePlant & ISunProducer> extends TargetGoal {
    private static final int DEFAULT_RANDOM_INTERVAL = 10;
    protected final Class<T> targetType;
    protected final int randomInterval;
    @Nullable protected LivingEntity target;
    protected TargetingConditions targetConditions;
    private final M plant;
    private final double verticalRange;

    public SunDonatorGoal(M plant, Class<T> type, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(plant, type, DEFAULT_RANDOM_INTERVAL, mustSee, false, 4, predicate);
    }

    public SunDonatorGoal(M plant, Class<T> type, boolean mustSee, double range, Predicate<LivingEntity> predicate) {
        this(plant, type, DEFAULT_RANDOM_INTERVAL, mustSee, false, range, predicate);
    }

    public SunDonatorGoal(M plant, Class<T> type, boolean pMustSee, boolean pMustReach, Predicate<LivingEntity> predicate) {
        this(plant, type, DEFAULT_RANDOM_INTERVAL, pMustSee, pMustReach, 4, predicate);
    }

    public SunDonatorGoal(M sunProducer, Class<T> type, int interval, boolean mustSee, boolean mustReach, double range, Predicate<LivingEntity> predicate) {
        super(sunProducer, mustSee, mustReach);
        plant = sunProducer;
        targetType = type;
        randomInterval = reducedTickDelay(interval);
        verticalRange = range;
        setFlags(EnumSet.of(Goal.Flag.TARGET));
        targetConditions = TargetingConditions.forNonCombat().selector(predicate);
    }

    public boolean canUse() {
        if (plant.canPerformActions()) {
            if (randomInterval > 0 && plant.getRandom().nextInt(randomInterval) != 0) {
                return false;
            } else {
                this.findTarget();
                return this.target != null;
            }
        } else return false;
    }

    protected @NotNull AABB getTargetSearchArea(double dist) {
        return new AABB(plant.blockPosition()).inflate(dist, verticalRange, dist);
    }

    protected void findTarget() {
        target = plant.level().getNearestEntity(plant.level().getEntitiesOfClass(targetType, getTargetSearchArea(getFollowDistance()), e -> e instanceof ISolarPower solarPower && solarPower.requestForSun()), targetConditions, plant, plant.getX(), plant.getEyeY(), plant.getZ());
    }

    @Override
    public void start() {
        plant.setSunTarget(target);
        super.start();
    }

    public void setTarget(@Nullable LivingEntity entity) { target = entity; }
}

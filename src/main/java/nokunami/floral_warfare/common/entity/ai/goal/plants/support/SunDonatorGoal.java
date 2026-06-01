package nokunami.floral_warfare.common.entity.ai.goal.plants.support;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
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
    private final double horizontalRange;
    private final double verticalRange;

    public SunDonatorGoal(M plant, Class<T> type, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(plant, type, DEFAULT_RANDOM_INTERVAL, mustSee, false, plant.getFollowRange(), 4, predicate);
    }

    public SunDonatorGoal(M plant, Class<T> type, boolean mustSee, double horizontalRange, double verticalRange, Predicate<LivingEntity> predicate) {
        this(plant, type, DEFAULT_RANDOM_INTERVAL, mustSee, false, horizontalRange, verticalRange, predicate);
    }

    public SunDonatorGoal(M plant, Class<T> type, boolean pMustSee, boolean pMustReach, Predicate<LivingEntity> predicate) {
        this(plant, type, DEFAULT_RANDOM_INTERVAL, pMustSee, pMustReach, plant.getFollowRange(), 4, predicate);
    }

    public SunDonatorGoal(M sunProducer, Class<T> type, int interval, boolean mustSee, boolean mustReach, double horizontalRange, double verticalRange, Predicate<LivingEntity> predicate) {
        super(sunProducer, mustSee, mustReach);
        plant = sunProducer;
        targetType = type;
        randomInterval = reducedTickDelay(interval);
        this.horizontalRange = horizontalRange;
        this.verticalRange = verticalRange;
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
//        target = plant.level().getNearestEntity(plant.level().getEntitiesOfClass(targetType, getTargetSearchArea(horizontalRange), e -> true), targetConditions, plant, plant.getX(), plant.getEyeY(), plant.getZ());

        if (targetType != Player.class && targetType != ServerPlayer.class) {
            target = plant.level().getNearestEntity(plant.level().getEntitiesOfClass(targetType, getTargetSearchArea(horizontalRange), e -> true), targetConditions, plant, plant.getX(), plant.getEyeY(), plant.getZ());
        } else {
            target = plant.level().getNearestPlayer(targetConditions, plant, plant.getX(), plant.getEyeY(), plant.getZ());
        }
    }

    @Override
    public void start() {
        plant.setSunTarget(target);
        super.start();
    }

    public void setTarget(@Nullable LivingEntity entity) { target = entity; }
}

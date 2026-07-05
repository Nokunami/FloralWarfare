package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.LivingEntity;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.function.Predicate;

public class TargetGoalConfig<T extends LivingEntity> {
    private Class<T> targetType = (Class<T>) LivingEntity.class;
    private int randomInterval = 10;
    private boolean mustSee = true;
    private boolean mustReach = false;
    private double horizontalRange;
    private double verticalRange = 4;
    private Predicate<LivingEntity> predicate;
    private TargetPriority priority = TargetPriority.CLOSEST_TARGET;
    private Predicate<LivingEntity> validateTargetPredicate;

    public static TargetGoalConfig<LivingEntity> targetGoalProperties() { return new TargetGoalConfig<>(); }

    public static TargetGoalConfig<LivingEntity> defaultAttackPlant(BasePlant plant) {
        return new TargetGoalConfig<>()
                .setHorizontalRange(plant.getFollowRange())
                .setPredicate(e -> MobUtil.isSeenAsEnemy(plant, e) || plant.isAngryAt(e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                ;
    }
    public static TargetGoalConfig<LivingEntity> defaultSunPlant(BasePlant plant) {
        return new TargetGoalConfig<>()
                .setHorizontalRange(plant.getFollowRange())
                .setPredicate(e -> MobUtil.isSeenAsEnemy(plant, e) || plant.isAngryAt(e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                ;
    }

    public Class<T> targetType() { return targetType; }
    public int getRandomInterval() { return randomInterval; }
    public boolean isMustSee() { return mustSee; }
    public boolean isMustReach() { return mustReach; }
    public double getHorizontalRange() { return horizontalRange; }
    public double getVerticalRange() { return verticalRange; }
    public Predicate<LivingEntity> getPredicate() { return predicate; }
    public TargetPriority getPriority() { return priority; }
    public Predicate<LivingEntity> getValidateTargetPredicate() { return validateTargetPredicate; }

    public <M extends LivingEntity> TargetGoalConfig<T> setTargetType(Class<M> tClass) {
        targetType = (Class<T>) tClass;
        return this;
    }

    public TargetGoalConfig<T> setRandomInterval(int randomIntervalScan) {
        randomInterval = randomIntervalScan;
        return this;
    }

    public TargetGoalConfig<T> setMustSee(boolean mustSeeTarget) {
        mustSee = mustSeeTarget;
        return this;
    }

    public TargetGoalConfig<T> setMustReach(boolean mustReachTarget) {
        mustReach = mustReachTarget;
        return this;
    }

    public TargetGoalConfig<T> setHorizontalRange(double range) {
        horizontalRange = range;
        return this;
    }

    public TargetGoalConfig<T> setVerticalRange(double range) {
        verticalRange = range;
        return this;
    }

    public TargetGoalConfig<T> setPredicate(Predicate<LivingEntity> targetPredicate) {
        predicate = targetPredicate;
        return this;
    }

    public TargetGoalConfig<T> setPriority(TargetPriority targetPriority) {
        priority = targetPriority;
        return this;
    }

    public TargetGoalConfig<T> setInvalidatePredicate(Predicate<LivingEntity> targetPredicate) {
        validateTargetPredicate = targetPredicate;
        return this;
    }
}

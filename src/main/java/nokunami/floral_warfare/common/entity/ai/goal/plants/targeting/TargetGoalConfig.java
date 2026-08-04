package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;

import java.util.function.Predicate;

import static nokunami.floral_warfare.api.util.MobUtil.*;

public class TargetGoalConfig<T extends LivingEntity> {
    private Class<T> targetType = (Class<T>) LivingEntity.class;
    private int randomInterval = 10;
    private boolean mustSee = true;
    private boolean mustReach = false;
    private double horizontalRange;
    private double verticalRange = 4;
    private Predicate<LivingEntity> selectorPredicate;
    private TargetPriority priority = TargetPriority.CLOSEST_TARGET;
    private Predicate<LivingEntity> validateTargetPredicate;

    public static TargetGoalConfig<LivingEntity> targetGoalProperties() { return new TargetGoalConfig<>(); }

    public static <M extends LivingEntity & IFWAction & IMultiHeadedEntity> TargetGoalConfig<M> defaultMultiHeaded(M plant) {
        return new TargetGoalConfig<M>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> isSeenAsEnemy(plant, e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                ;
    }

    public static TargetGoalConfig<LivingEntity> defaultAttackPlant(BasePlant plant) {
        return new TargetGoalConfig<>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> isSeenAsEnemy(plant, e) || plant.isAngryAt(e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                ;
    }
    public static <M extends PlantPartEntity> TargetGoalConfig<M> defaultAttackPlantPart(M plant) {
        return new TargetGoalConfig<M>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return false;
                    return isSeenAsEnemy(plant, e) || plant.isAngryAt(e);
                })
                .setInvalidatePredicate(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return true;
                    return !plant.canAttack(e);
                })
                ;
    }
    public static <T extends BasePlant & ISunProducer> TargetGoalConfig<LivingEntity> defaultSunPlant(T plant) {
        return new TargetGoalConfig<>()
                .setTargetType(LivingEntity.class)
                .setHorizontalRange(8)
                .setSelectorPredicate(entity -> {
                    boolean player = entity instanceof Player;
                    boolean injuredPlant = entity instanceof AbstractPlant ap && isEntityHurt(entity) && ap.isPlantAlive();
                    boolean solarPlant = entity instanceof ISolarPower && isRequestingSun(entity);

                    return (plant.isProducingSun() ? player || injuredPlant || solarPlant : injuredPlant || solarPlant) && !entity.isSpectator();
                })
                .setInvalidatePredicate(
                        entity -> plant.isPlantSleeping()
                                || isSeenAsEnemy(plant, entity)
                                || !isRequestingSun(entity)
                                && (entity instanceof AbstractPlant ap && !isEntityHurt(entity) && !ap.isPlantAlive()
                                || entity instanceof Player && !plant.isProducingSun())
                                || entity.isSpectator()
                )
                ;
    }

    public Class<T> targetType() { return targetType; }
    public int getRandomInterval() { return randomInterval; }
    public boolean isMustSee() { return mustSee; }
    public boolean isMustReach() { return mustReach; }
    public double getHorizontalRange() { return horizontalRange; }
    public double getVerticalRange() { return verticalRange; }
    public Predicate<LivingEntity> getSelectorPredicate() { return selectorPredicate; }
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

    public TargetGoalConfig<T> setSelectorPredicate(Predicate<LivingEntity> targetPredicate) {
        selectorPredicate = targetPredicate;
        return this;
    }

    public TargetGoalConfig<T> setPriority(TargetPriority targetPriority) {
        priority = targetPriority;
        return this;
    }

    /**
     * @param targetPredicate predicate for invalidation.
     * @return if true then target will be invalidated.
     */
    public TargetGoalConfig<T> setInvalidatePredicate(Predicate<LivingEntity> targetPredicate) {
        validateTargetPredicate = targetPredicate;
        return this;
    }
}

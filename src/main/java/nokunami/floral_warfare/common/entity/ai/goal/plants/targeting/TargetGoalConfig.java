package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;

import java.util.function.*;

import static net.minecraft.world.entity.ai.targeting.TargetingConditions.forCombat;
import static net.minecraft.world.entity.ai.targeting.TargetingConditions.forNonCombat;
import static nokunami.floral_warfare.api.util.MobUtil.*;

public class TargetGoalConfig<T extends LivingEntity> {
    private final TargetingConditions targetingConditions;
    private Class<T> targetType = (Class<T>) LivingEntity.class;
    private int randomInterval = 10;
    private boolean mustSee = true;
    private boolean mustReach = false;
    private ToDoubleFunction<LivingEntity> horizontalRange;
    private ToDoubleFunction<LivingEntity> verticalRange = living -> 4;
    private Predicate<LivingEntity> selectorPredicate;
    private TargetPriority priority = TargetPriority.CLOSEST_TARGET;
    private Predicate<LivingEntity> validateTargetPredicate;
    private Function<Mob, LivingEntity> targetGetter = Mob::getTarget;
    private Consumer<LivingEntity> targetSetter;
    private BiPredicate<LivingEntity, LivingEntity> targetSwitchCondition = (oldTarget, newTarget) -> false;

    public static TargetGoalConfig<LivingEntity> targetGoalProperties() { return new TargetGoalConfig<>(); }

    public static <M extends LivingEntity & IFWAction & IMultiHeadedEntity> TargetGoalConfig<M> defaultMultiHeaded(M plant) {
        return new TargetGoalConfig<M>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> isSeenAsEnemyByPlant(plant, e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                ;
    }

    public static TargetGoalConfig<LivingEntity> defaultAttackPlant(BasePlant plant) {
        return new TargetGoalConfig<>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> isSeenAsEnemyByPlant(plant, e) || plant.isAngryAt(e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                ;
    }
    public static <M extends PlantPartEntity> TargetGoalConfig<M> defaultAttackPlantPart(M plant) {
        return new TargetGoalConfig<M>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return false;
                    return isSeenAsEnemyByPlant(plant, e) || plant.isAngryAt(e);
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
//                        target -> ((plant.isPlantSleeping() || target.isSpectator())
//                                || isSeenAsEnemy(plant, target)
//                                || !isRequestingSun(target)
//                                || target instanceof AbstractPlant ap ? (!ap.isPlantAlive() || !isEntityHurt(ap))
////                                && (target instanceof AbstractPlant ap && !isEntityHurt(target) && !ap.isPlantAlive()
////                                || target instanceof Player && !plant.isProducingSun())
//                                )
                        target -> {
    if (!plant.canPerformActions() || target.isSpectator()) return false;
    if (target instanceof Player) return !plant.isProducingSun();
    if (target instanceof AbstractPlant ap) return !ap.isPlantAlive() || !isEntityHurt(ap);
    return isSeenAsEnemyByPlant(plant, target);
                        }
                )
                ;
    }

    public static TargetGoalConfig<LivingEntity> newdefaultAttackPlant(BasePlant plant) {
        return new TargetGoalConfig<>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> isSeenAsEnemyByPlant(plant, e) || plant.isAngryAt(e))
                .setInvalidatePredicate(entity -> !plant.canAttack(entity))
                .setTargetSetter(plant::setTarget)
                ;
    }
    public static TargetGoalConfig<LivingEntity> newdefaultAttackPlantPart(PlantPartEntity plant) {
        return new TargetGoalConfig<>()
                .setHorizontalRange(plant.getFollowRange())
                .setSelectorPredicate(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return false;
                    return isSeenAsEnemyByPlant(plant, e) || plant.isAngryAt(e);
                })
                .setInvalidatePredicate(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return true;
                    return !plant.canAttack(e);
                })
                .setTargetSetter(plant::setTarget)
                ;
    }
    public static <T extends BasePlant & ISunProducer> TargetGoalConfig<LivingEntity> newdefaultSunPlant(T plant) {
        return supportPlant(plant)
                .setHorizontalRange(8)
                .setPriority(TargetPriority.CLOSEST_TARGET)
                .setSelectorPredicate(target -> {
                    boolean player = target instanceof Player;
                    boolean injuredPlant = target instanceof AbstractPlant ap && isEntityHurt(target) && ap.isPlantAlive();
                    boolean solarPlant = target instanceof ISolarPower && isRequestingSun(target);

                    return (plant.isProducingSun() ? player || injuredPlant || solarPlant : injuredPlant || solarPlant) && !target.isSpectator();
                })
                .setInvalidatePredicate(target -> {
                    return !plant.canPerformActions() || target.isSpectator()
                            || target instanceof Player && !plant.isProducingSun()
                            || target instanceof AbstractPlant ap && (!ap.isPlantAlive() || !isEntityHurt(ap))
                            || isSeenAsEnemyByPlant(plant, target);
//                    return !plant.canPerformActions() || target.isSpectator() || isSeenAsEnemyByPlant(plant, target) || (
//                            plant.isProducingSun() ? isEntityHurt(target) : target instanceof Player
//                            );
//                    plant.canPerformActions()
//                            && !target.isSpectator()
//                            && (target instanceof AbstractPlant ap ? !ap.isPlantAlive() || !isEntityHurt(ap) : isSeenAsEnemyByPlant(plant, target))
                })
                ;
    }
    public static <T extends AbstractPlant> TargetGoalConfig<LivingEntity> supportPlant(T plant) {
        return new TargetGoalConfig<>(false)
                .setHorizontalRange(plant.getFollowRange())
                .setTargetType(LivingEntity.class)
                .setTargetGetter(mob -> plant.getAllyTarget())
                .setTargetSetter(plant::setAllyTarget)
                ;
    }

    public TargetGoalConfig(boolean forCombat, boolean ignoreLineOfSight, boolean ignoreInvisible) {
        targetingConditions = forCombat ? forCombat() : forNonCombat();
        if (ignoreLineOfSight) targetingConditions.ignoreLineOfSight();
        if (ignoreInvisible) targetingConditions.ignoreInvisibilityTesting();
    }
    public TargetGoalConfig(boolean forCombat) { targetingConditions = forCombat ? forCombat() : forNonCombat(); }
    public TargetGoalConfig() { targetingConditions = forCombat(); }

    public TargetingConditions targetingConditions() { return targetingConditions; }
    public Class<T> targetType() { return targetType; }
    public int getRandomInterval() { return randomInterval; }
    public boolean isMustSee() { return mustSee; }
    public boolean isMustReach() { return mustReach; }
    public double getHorizontalRange(LivingEntity entity) { return horizontalRange.applyAsDouble(entity); }
    public double getVerticalRange(LivingEntity entity) { return verticalRange.applyAsDouble(entity); }
    public Predicate<LivingEntity> getSelectorPredicate() { return selectorPredicate; }
    public TargetPriority getPriority() { return priority; }
    public Predicate<LivingEntity> getValidateTargetPredicate() { return validateTargetPredicate; }
    public Function<Mob, LivingEntity> targetGetter() { return targetGetter; }
    public Consumer<LivingEntity> targetSetter() { return targetSetter; }
    public BiPredicate<LivingEntity, LivingEntity> targetSwitchFilter() { return targetSwitchCondition; }

    public <M extends LivingEntity> TargetGoalConfig<T> setTargetType(Class<M> tClass) { targetType = (Class<T>) tClass; return this; }
    public TargetGoalConfig<T> setRandomInterval(int interval) { randomInterval = interval; return this; }

    public TargetGoalConfig<T> setMustSee(boolean target) { mustSee = target; return this; }
    public TargetGoalConfig<T> setMustReach(boolean target) { mustReach = target; return this; }

    public TargetGoalConfig<T> setHorizontalRange(ToDoubleFunction<LivingEntity> range) { horizontalRange = range; return this; }
    public TargetGoalConfig<T> setHorizontalRange(double range) { return setHorizontalRange(e -> range); }

    public TargetGoalConfig<T> setVerticalRange(double range) { return setVerticalRange(e -> range); }
    public TargetGoalConfig<T> setVerticalRange(ToDoubleFunction<LivingEntity> range) { verticalRange = range; return this; }

    public TargetGoalConfig<T> setSelectorPredicate(Predicate<LivingEntity> predicate) { selectorPredicate = predicate; return this; }
    public TargetGoalConfig<T> setPriority(TargetPriority targetPriority) { priority = targetPriority; return this; }
    /**
     * @param predicate predicate for invalidation.
     * @return if true then target will be invalidated.
     */
    public TargetGoalConfig<T> setInvalidatePredicate(Predicate<LivingEntity> predicate) { validateTargetPredicate = predicate; return this; }
    public TargetGoalConfig<T> setTargetGetter(Function<Mob, LivingEntity> function) { targetGetter = function; return this; }
    public TargetGoalConfig<T> setTargetSetter(Consumer<LivingEntity> consumer) { targetSetter = consumer; return this; }
    public TargetGoalConfig<T> setTargetSwitchFilter(BiPredicate<LivingEntity, LivingEntity> predicate) { targetSwitchCondition = predicate; return this; }
}
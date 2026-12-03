package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.scores.Team;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;

import java.util.function.*;

import static net.minecraft.world.entity.ai.targeting.TargetingConditions.forCombat;
import static net.minecraft.world.entity.ai.targeting.TargetingConditions.forNonCombat;
import static nokunami.floral_warfare.api.util.TargetUtil.isValidSunTarget;
import static nokunami.floral_warfare.api.util.TargetUtil.isValidSwitchSunTarget;

public class TargetGoalConfig<T extends LivingEntity> {
    private final TargetingConditions targetingConditions;
    private Class<T> targetType = (Class<T>) LivingEntity.class;
    private int randomInterval = 10;
    private boolean mustSee = true;
    private boolean mustReach = false;
    private ToDoubleFunction<LivingEntity> horizontalRange = living -> attributeUtil(living, Attributes.FOLLOW_RANGE).value(16);
    private ToDoubleFunction<LivingEntity> verticalRange = living -> 4;
    private Predicate<LivingEntity> selectorPredicate;
    private BiPredicate<LivingEntity, LivingEntity> reselectorPredicate = (currentT, newT) -> newT != currentT && selectorPredicate(newT);
    private TargetPriority priority = TargetPriority.CLOSEST_TARGET;
    private Predicate<LivingEntity> validateTarget;
    private Predicate<Team> validateTeam;
    private Function<Mob, LivingEntity> targetGetter = Mob::getTarget;
    private Consumer<LivingEntity> targetSetter;
    private BiPredicate<LivingEntity, LivingEntity> targetSwitchCondition = (oldTarget, newTarget) -> true;

    public static TargetGoalConfig<LivingEntity> targetGoalProperties() { return new TargetGoalConfig<>(); }

    public static TargetGoalConfig<LivingEntity> defaultAttackPlant(BasePlant plant) {
        return new TargetGoalConfig<>()
                .setSelector(e -> TargetUtil.isSeenAsEnemyByPlant(plant, e) || plant.isAngryAt(e))
                .setInvalidateTarget(entity -> !plant.canPerformActions() || entity.isSpectator() || !plant.canAttack(entity))
                .setTargetSetter(plant::setTarget)
                .setTargetSwitchFilter((oldT, newT) -> oldT.distanceTo(plant) > newT.distanceTo(plant))
                ;
    }
    public static TargetGoalConfig<LivingEntity> defaultAttackPlantPart(PlantPartEntity plant) {
        return new TargetGoalConfig<>()
                .setSelector(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return false;
                    return TargetUtil.isSeenAsEnemyByPlant(plant, e) || plant.isAngryAt(e);
                })
                .setInvalidateTarget(e -> {
                    if (plant.getParent() instanceof Mob mob && mob.getTarget() == e) return true;
                    return !plant.canAttack(e);
                })
                .setTargetSetter(plant::setTarget)
                ;
    }
    public static <T extends BasePlant & ISunProducer> TargetGoalConfig<LivingEntity> defaultSunPlant(T plant) {
        return supportPlant(plant)
                .setHorizontalRange(8)
                .setPriority(TargetPriority.CLOSEST_ANY)
                .setSelector(target -> isValidSunTarget(plant, target))
                .setInvalidateTarget(target -> !isValidSunTarget(plant, target))
                .setTargetSwitchFilter((oldT, newT) -> isValidSwitchSunTarget(plant, oldT, newT))
                ;
    }
    public static <T extends AbstractPlant> TargetGoalConfig<LivingEntity> supportPlant(T plant) {
        return new TargetGoalConfig<>(false)
                .setTargetType(LivingEntity.class)
                .setTargetGetter(mob -> plant.getAllyTarget())
                .setTargetSetter(plant::setAllyTarget)
                .setInvalidateTeam(team -> false)
                ;
    }

    public TargetGoalConfig(boolean forCombat, boolean ignoreLineOfSight, boolean ignoreInvisible) {
        targetingConditions = forCombat ? forCombat() : forNonCombat();
        if (ignoreLineOfSight) targetingConditions.ignoreLineOfSight();
        if (ignoreInvisible) targetingConditions.ignoreInvisibilityTesting();
    }
    public TargetGoalConfig(boolean forCombat) { targetingConditions = forCombat ? forCombat() : forNonCombat(); }
    public TargetGoalConfig() { targetingConditions = forCombat(); }

    // ------ [ GETTERS ]
    public TargetingConditions targetingConditions() { return targetingConditions; }
    public Class<T> targetType() { return targetType; }
    public int getRandomInterval() { return randomInterval; }
    public boolean isMustSee() { return mustSee; }
    public boolean isMustReach() { return mustReach; }
    public ToDoubleFunction<LivingEntity> getHorizontalRange() { return horizontalRange; }
    public ToDoubleFunction<LivingEntity> getVerticalRange() { return verticalRange; }
    public Predicate<LivingEntity> getSelectorPredicate() { return selectorPredicate; }
    public BiPredicate<LivingEntity, LivingEntity> getReselectorPredicate() { return reselectorPredicate; }
    public TargetPriority getPriority() { return priority; }
    public Predicate<LivingEntity> getValidateTargetPredicate() { return validateTarget; }
    public Predicate<Team> getValidateTeamPredicate() { return validateTeam; }
    public Function<Mob, LivingEntity> getTargetGetterFunction() { return targetGetter; }
    public Consumer<LivingEntity> getTargetSetterConsumer() { return targetSetter; }
    public BiPredicate<LivingEntity, LivingEntity> getTargetSwitchPredicate() { return targetSwitchCondition; }

    // ------ [ FUNCTIONS ]
    public double horizontalRange(LivingEntity entity) { return getHorizontalRange().applyAsDouble(entity); }
    public double verticalRange(LivingEntity entity) { return getVerticalRange().applyAsDouble(entity); }
    public boolean selectorPredicate(LivingEntity entity) { return getSelectorPredicate().test(entity); }
    public boolean checkForReselect(LivingEntity currentTarget, LivingEntity newTarget) { return getReselectorPredicate().test(currentTarget, newTarget); }
//    public TargetPriority priority() { return priority; }
    public boolean validateTarget(LivingEntity entity) { return getValidateTargetPredicate().test(entity); }
    public boolean validateTeam(Team team) { return getValidateTeamPredicate().test(team); }
    public LivingEntity targetGetter(Mob mob) { return getTargetGetterFunction().apply(mob); }
    public void targetSetter(LivingEntity entity) { getTargetSetterConsumer().accept(entity); }
    public boolean checkForTargetSwitch(LivingEntity oldTarget, LivingEntity newTarget) { return getTargetSwitchPredicate().test(oldTarget, newTarget); }

    // ------ [ SETTERS ]
    public <M extends LivingEntity> TargetGoalConfig<T> setTargetType(Class<M> tClass) { targetType = (Class<T>) tClass; return this; }
    public TargetGoalConfig<T> setRandomInterval(int interval) { randomInterval = interval; return this; }

    public TargetGoalConfig<T> setMustSee(boolean target) { mustSee = target; return this; }
    public TargetGoalConfig<T> setMustReach(boolean target) { mustReach = target; return this; }

    public TargetGoalConfig<T> setHorizontalRange(ToDoubleFunction<LivingEntity> range) { horizontalRange = range; return this; }
    public TargetGoalConfig<T> setHorizontalRange(double range) { return setHorizontalRange(e -> range); }

    public TargetGoalConfig<T> setVerticalRange(double range) { return setVerticalRange(e -> range); }
    public TargetGoalConfig<T> setVerticalRange(ToDoubleFunction<LivingEntity> range) { verticalRange = range; return this; }

    public TargetGoalConfig<T> setSelector(Predicate<LivingEntity> predicate) { selectorPredicate = predicate; return this; }
    public TargetGoalConfig<T> setReselector(BiPredicate<LivingEntity, LivingEntity> predicate) { reselectorPredicate = predicate; return this; }
    public TargetGoalConfig<T> setPriority(TargetPriority targetPriority) { priority = targetPriority; return this; }
    /**
     * @param predicate predicate for invalidation.
     * @return if true then target will be invalidated.
     */
    public TargetGoalConfig<T> setInvalidateTarget(Predicate<LivingEntity> predicate) { validateTarget = predicate; return this; }
    public TargetGoalConfig<T> setInvalidateTeam(Predicate<Team> predicate) { validateTeam = predicate; return this; }
    public TargetGoalConfig<T> setTargetGetter(Function<Mob, LivingEntity> function) { targetGetter = function; return this; }
    public TargetGoalConfig<T> setTargetSetter(Consumer<LivingEntity> consumer) { targetSetter = consumer; return this; }
    public TargetGoalConfig<T> setTargetSwitchFilter(BiPredicate<LivingEntity, LivingEntity> predicate) { targetSwitchCondition = predicate; return this; }
}
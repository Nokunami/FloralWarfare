package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Predicate;

public class PlantNearestTargetGoal<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
    BasePlant plant;
    protected final Class<T> targetType;
    private final double verticalRange;
    int tick;

//    public PlantNearestTargetGoal(BasePlant plant) {
//        this(plant, true, 4);
//    }
//
//    public PlantNearestTargetGoal(BasePlant plant, double verticalRange) {
//        this(plant, true, verticalRange);
//    }
//
//    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee) {
//        this(plant, mustSee, 4);
//    }
//
//    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee, double range) {
//        this(plant, mustSee, range, (entity) -> MobUtil.isSeenAsEnemy(plant, entity));
//    }
//
//    public PlantNearestTargetGoal(BasePlant plant, boolean mustSee, Predicate<T> predicate) {
//        this(plant, mustSee, 4, predicate);
//    }

//    public PlantNearestTargetGoal(BasePlant basePlant) {
//        this(basePlant, entity -> MobUtil.isSeenAsEnemy(basePlant, entity));
//    }
//    public PlantNearestTargetGoal(BasePlant basePlant, Predicate<LivingEntity> predicate) {
//        this(basePlant, basePlant.getFollowRange(), predicate);
//    }
//    public PlantNearestTargetGoal(BasePlant basePlant, double range) {
//        this(basePlant, range, entity -> MobUtil.isSeenAsEnemy(basePlant, entity));
//    }
//    public PlantNearestTargetGoal(BasePlant basePlant, double range, Predicate<LivingEntity> predicate) {
//        this(basePlant, true, range, predicate);
//    }
//    public PlantNearestTargetGoal(BasePlant basePlant, boolean mustSee, double range, Predicate<LivingEntity> predicate) {
//        this(basePlant, mustSee, true, range, predicate);
//    }
//    public PlantNearestTargetGoal(BasePlant basePlant, boolean mustSee, boolean mustReach, double range, Predicate<LivingEntity> predicate) {
//        this(basePlant, 10, mustSee, mustReach, range, predicate);
//    }
//    public PlantNearestTargetGoal(BasePlant basePlant, int randomInterval, boolean mustSee, boolean mustReach, double range, Predicate<LivingEntity> predicate) {
//        this(basePlant, (Class<T>) LivingEntity.class, randomInterval, mustSee, mustReach, range, predicate);
//    }

    public PlantNearestTargetGoal(BasePlant basePlant) {
        this(basePlant, (Properties<T>) Properties.targetGoalProperties().defaultProperties(basePlant));
    }
    public PlantNearestTargetGoal(BasePlant basePlant, Properties<T> properties) {
        super(basePlant, properties.targetType(), properties.getRandomInterval(), properties.isMustSee(), properties.isMustReach(), properties.getPredicate());
        plant = basePlant;
        targetType = properties.targetType();
        verticalRange = properties.getVerticalRange();
    }
//    public PlantNearestTargetGoal(BasePlant plant, Class<T> tClass, int randomInterval, boolean mustSee, boolean mustReach, double range, Predicate<LivingEntity> predicate) {
////        (Mob pMob, Class<T> pTargetType, int pRandomInterval, boolean pMustSee, boolean pMustReach, @Nullable Predicate<LivingEntity> pTargetPredicate
//        super(plant, tClass, randomInterval, mustSee, mustReach, predicate);
//        this.plant = plant;
//        targetType = tClass;
//        verticalRange = range;
//    }

    public boolean canUse() {
        return plant.canPerformActions() && plant.shouldAttackOnSight() && plant.level().getDifficulty() != Difficulty.PEACEFUL && super.canUse();
//        return true;
    }

    @Override
    protected @NotNull AABB getTargetSearchArea(double dist) {
        return new AABB(plant.blockPosition()).inflate(dist, verticalRange, dist);
    }

    @Override
    protected void findTarget() {
        if (targetType != Player.class && targetType != ServerPlayer.class) {
            target = plant.level().getNearestEntity(plant.level().getEntitiesOfClass(targetType, getTargetSearchArea(getFollowDistance()),
                    entity -> true), targetConditions, plant, plant.getX(), plant.getEyeY(), plant.getZ());
        } else target = plant.level().getNearestPlayer(targetConditions, plant, plant.getX(), plant.getEyeY(), plant.getZ());
    }

    @Override
    public void start() {
        super.start();
//        this.reachCache = 0;
//        this.reachCacheTime = 0;
//        this.unseenTicks = 0;

        tick = 0;
    }

    @Override
    public void tick() {
        if (tick < 20) tick++;
        if (target != null && tick == 20) {
            List<Mob> list = plant.level().getEntitiesOfClass(Mob.class, plant.getBoundingBox().inflate(16, 8, 16), c -> c.getTarget() == plant && c != target);
            for (Mob enemy : list) {
                plant.setTarget(enemy);
                double distanceToEnemy = enemy.distanceTo(plant);
                double distanceToCurrent = target.distanceTo(plant);
                if (distanceToEnemy < distanceToCurrent) {
//                    if (plant instanceof IPlantAction action) action.actConfig().target(enemy);
//                    plant.setTarget(enemy);
//                    target = enemy;
                    setTarget(enemy);
                    enemy.addEffect(new MobEffectInstance(MobEffects.GLOWING, 10));
                    tick = 0;
                }
            }
        }
    }

//    public void setTarget(LivingEntity entity) {
//        if (plant instanceof IPlantAction action) {
//            action.actConfig().target(entity);
//        } else {
//            plant.setTarget(entity);
//        }
//        target = entity;
//    }

    public static class Properties<T extends LivingEntity> {
        private Class<T> targetType = (Class<T>) LivingEntity.class;
        private int randomInterval;
        private boolean mustSee;
        private boolean mustReach;
        private double horizontalRange;
        private double verticalRange;
        private Predicate<LivingEntity> predicate;

        public static Properties<LivingEntity> targetGoalProperties() {
            return new Properties<>();
        }

        public Properties<T> defaultProperties(BasePlant plant) {
            setTargetType((Class<T>) LivingEntity.class);
            setRandomInterval(10);
            setMustSee(true);
            setMustReach(true);
            setHorizontalRange(plant.getFollowRange());
            setVerticalRange(4);
            setPredicate(e -> MobUtil.isSeenAsEnemy(plant, e));
            return this;
        }

        public Class<T> targetType() { return targetType; }
        public int getRandomInterval() { return randomInterval; }
        public boolean isMustSee() { return mustSee; }
        public boolean isMustReach() { return mustReach; }
        public double getHorizontalRange() { return horizontalRange; }
        public double getVerticalRange() { return verticalRange; }
        public Predicate<LivingEntity> getPredicate() { return predicate; }

        public Properties<T> setTargetType(Class<T> tClass) { targetType = tClass; return this; }
        public Properties<T> setRandomInterval(int randomIntervalScan) { randomInterval = randomIntervalScan; return this; }
        public Properties<T> setMustSee(boolean mustSeeTarget) { mustSee = mustSeeTarget; return this; }
        public Properties<T> setMustReach(boolean mustReachTarget) { mustReach = mustReachTarget; return this; }
        public Properties<T> setHorizontalRange(double range) { horizontalRange = range; return this; }
        public Properties<T> setVerticalRange(double range) { verticalRange = range; return this; }
        public Properties<T> setPredicate(Predicate<LivingEntity> targetPredicate) { predicate = targetPredicate; return this; }
    }
}
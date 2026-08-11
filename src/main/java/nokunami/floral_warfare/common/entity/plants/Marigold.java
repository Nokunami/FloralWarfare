package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.common.ai.action.LookAction;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetPriority;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.EnumSet;

import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemy;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.supportPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Marigold extends BasePlant {
    private static final EntityDataAccessor<Integer> MONEY_TYPE = SynchedEntityData.defineId(Marigold.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> PRODUCE_COIN = SynchedEntityData.defineId(Marigold.class, EntityDataSerializers.BOOLEAN);
    LivingEntity moneyTarget;

    public Marigold(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                ;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new PlantActionGoal<>(this));
    }

    @Override
    public void targetingGoals() {
//        targetSelector.addGoal(5, new MarigoldTargetGoal<>(this));
//        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this));
        targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, supportPlant(this)
                .setHorizontalRange(8)
                .setSelectorPredicate(living -> living instanceof Player && !isSeenAsEnemy(this, living))
                .setInvalidatePredicate(living -> !canPerformActions() || isSeenAsEnemy(this, living) || !isProducingCoins())
        ));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MONEY_TYPE, 0);
        entityData.define(PRODUCE_COIN, true);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("MoneyType", getMoneyType());
        tag.putBoolean("ProduceCoin", isProducingCoins());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setMoneyType(tag.getInt("MoneyType"));
        shouldProduceCoins(tag.getBoolean("ProduceCoin"));
    }

    public int getMoneyType() { return entityData.get(MONEY_TYPE); }
    public void setMoneyType(int type) { entityData.set(MONEY_TYPE, type); }

    public boolean isProducingCoins() { return entityData.get(PRODUCE_COIN); }
    public void shouldProduceCoins(boolean produce) { entityData.set(PRODUCE_COIN, produce); }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
//        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
//        setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
//        float f = isAct() ? 1 : -1;
//        setBrightness(f);
        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
        setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
    }

    public LivingEntity getMoneyTarget() { return moneyTarget; }
    public void setMoneyTarget(LivingEntity target) { moneyTarget = target; }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().marigold)
                .babyBb(EntityDimensions.scalable(0.6F, 0.8F))
                ;
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
//                .onGoalTick(mob -> {
//                    if (getMoneyTarget() != null)
//                        getLookControl().setLookAt(getMoneyTarget());
//                })
                .onGoalTick(LookAction::targetAlly)
                .actionPredicate((mob, goal) -> getMoneyTarget() != null)
                .actStatus(true)
                .action(400, 20, 20)
                ;
    }

    @Override
    public void preAction() {
        super.preAction();
        setMoneyType(random.nextIntBetweenInclusive(0, 20) == 0 ? 1 : 0);
    }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        spawnAtLocation(new ItemStack(getMoneyType() == 1 ? FWItems.GOLD_COIN.get() : FWItems.SILVER_COIN.get()));
    }

    public static class MarigoldTargetGoal<T extends LivingEntity, R extends Marigold> extends CustomTargetGoal {
        protected final R plant;
        protected final Class<T> targetType;
        protected final int randomInterval;
        @Nullable
        protected LivingEntity cachedTarget;
        protected TargetGoalConfig<T> goalConfig;
        /** This filter is applied to the Entity search. Only matching entities will be targeted. */
        protected TargetingConditions targetConditions;
        protected double horizontalDistance;
        protected double verticalDistance;
        protected TargetPriority priority;
        int tick;

        public MarigoldTargetGoal(R basePlant) {
            this(basePlant, (TargetGoalConfig<T>) new TargetGoalConfig<>()
                    .setHorizontalRange(8)
                    .setSelectorPredicate(living -> living instanceof Player && !isSeenAsEnemy(basePlant, living))
                    .setInvalidatePredicate(living -> isSeenAsEnemy(basePlant, living) || !basePlant.isProducingCoins())
            );
        }
        private MarigoldTargetGoal(R basePlant, TargetGoalConfig<T> properties) {
            super(basePlant, properties.isMustSee(), properties.isMustReach());
            plant = basePlant;
            targetType = properties.targetType();
            randomInterval = reducedTickDelay(properties.getRandomInterval());
            goalConfig = properties;
            targetConditions = TargetingConditions
                    .forNonCombat()
                    .range(properties.getHorizontalRange())
                    .selector(properties.getSelectorPredicate());
            horizontalDistance = properties.getHorizontalRange();
            verticalDistance = properties.getVerticalRange();
            priority = properties.getPriority();
            setFlags(EnumSet.of(Flag.TARGET));
        }

        @Override
        public boolean isInvalid(LivingEntity entity) {
            return goalConfig.getValidateTargetPredicate().test(entity);
        }

        @Override
        public boolean canUse() {
            if (randomInterval > 0
                    && mob.getRandom().nextInt(randomInterval) != 0
                    || plant.isBaby()
                    || !plant.canPerformActions()
                    || plant.hasPlantPose(PlantPose.SPAWN)
                    || !plant.isProducingCoins())
                return false;
            else {
                findTarget();
                return cachedTarget != null;
            }
        }

        protected AABB getTargetSearchArea() {
            return mob.getBoundingBox().inflate(horizontalDistance, verticalDistance, horizontalDistance);
        }

        protected void findTarget() {
            if (targetType != Player.class && targetType != ServerPlayer.class)
                setTarget(mob.level().getNearestEntity(mob.level().getEntitiesOfClass(targetType, getTargetSearchArea(),
                        entity -> true), targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
            else setTarget(mob.level().getNearestPlayer(targetConditions, mob, mob.getX(), mob.getEyeY(), mob.getZ()));
        }

        @Override
        public void start() {
            setTarget(cachedTarget);
            tick = reducedTickDelay(randomInterval);
            super.start();
        }

        @Override protected double getFollowDistance() { return plant.getFollowRange(); }

        @Override protected LivingEntity getTarget() { return plant.getMoneyTarget(); }

        @Override
        protected void setTarget(LivingEntity entity) {
            plant.setMoneyTarget(entity);
            cachedTarget = entity;
        }
    }
}
package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.LookAction;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetPriority;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.supportPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class Marigold extends BasePlant {
    private static final EntityDataAccessor<Integer> MONEY_TYPE = SynchedEntityData.defineId(Marigold.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> PRODUCE_COIN = SynchedEntityData.defineId(Marigold.class, EntityDataSerializers.BOOLEAN);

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
        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, supportPlant(this)
                .setHorizontalRange(8)
                .setPriority(TargetPriority.CLOSEST_ANY)
                .setSelector(living -> living instanceof Player && !TargetUtil.isSeenAsEnemyByPlant(this, living))
                .setInvalidateTarget(living -> !canPerformActions() || TargetUtil.isSeenAsEnemyByPlant(this, living) || !isProducingCoins())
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
        if (!level().isClientSide()) {
            float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
            setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
        }
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().marigold)
                .babyBb(EntityDimensions.scalable(0.6F, 0.8F))
                ;
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .onGoalTick(LookAction::targetAlly)
                .actionPredicate((mob, goal) -> isProducingCoins())
                .actStatus(true)
                .action(400, 20, 20)
                ;
    }

    @Override
    public void preAction() {
        super.preAction();
        int chance = Math.round((float) getExp() / getMaxLevel()) * 10;
        setMoneyType(random.nextIntBetweenInclusive(0, 20 - chance) == 0 ? 1 : 0);
    }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        boolean gold = getMoneyType() == 1;
        dropCoin(new ItemStack(gold ? FWItems.GOLD_COIN.get() : FWItems.SILVER_COIN.get()));
        if (gold) gainExp(random.nextIntBetweenInclusive(1, 5));
    }

    private void dropCoin(ItemStack stack) {
        var item = new ItemEntity(level(), getX(), getEyeY(), getZ(), stack);
        var xRot = getViewXRot(0);
        var yRot = getViewYRot(0);

        float f7 = 0.3F;
        float f8 = Mth.sin(xRot * Mth.DEG_TO_RAD);
        float f2 = Mth.cos(xRot * Mth.DEG_TO_RAD);
        float f3 = Mth.sin(yRot * Mth.DEG_TO_RAD);
        float f4 = Mth.cos(yRot * Mth.DEG_TO_RAD);
        float f5 = getRandom().nextFloat() * Mth.TWO_PI;
        float f6 = 0.02F * getRandom().nextFloat();
        item.setDeltaMovement(
                (double) (-f3 * f2 * f7) + Math.cos(f5) * (double) f6,
                -f8 * f7 + 0.1F + (getRandom().nextFloat() - getRandom().nextFloat()) * 0.1F,
                (double) (f4 * f2 * f7) + Math.sin(f5) * (double) f6
        );
        level().addFreshEntity(item);
    }
}
package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.LookAction;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetPriority;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemyByPlant;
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
        targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, supportPlant(this)
                .setHorizontalRange(8)
                .setPriority(TargetPriority.CLOSEST_ANY)
                .setSelectorPredicate(living -> living instanceof Player && !isSeenAsEnemyByPlant(this, living))
                .setInvalidatePredicate(living -> !canPerformActions() || isSeenAsEnemyByPlant(this, living) || !isProducingCoins())
        ));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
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
//        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
//        setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
//        float f = isAct() ? 1 : -1;
//        setBrightness(f);
            float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
            setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
        }
    }

    public LivingEntity getMoneyTarget() { return moneyTarget; }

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
                .actionPredicate((mob, goal) -> getAllyTarget() != null)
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
//        spawnAtLocation(new ItemStack(getMoneyType() == 1 ? FWItems.GOLD_COIN.get() : FWItems.SILVER_COIN.get()));
        dropCoin(new ItemStack(getMoneyType() == 1 ? FWItems.GOLD_COIN.get() : FWItems.SILVER_COIN.get()));
    }

    private void dropCoin(ItemStack stack) {
        var item = new ItemEntity(level(), getX(), getEyeY(), getZ(), stack);
        var xRot = getViewXRot(0);
        var yRot = getViewYRot(0);

//        item.setPickUpDelay(40);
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

//        float pX = getXRot(), pY = getYRot(), pZ = 0;
//        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
//        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
//        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
//        var vec3 = new Vec3(f, f1, f2);
//        Vec3 vec3 = pShooter.getDeltaMovement();
//        setDeltaMovement(getDeltaMovement().add(vec3.x, pShooter.onGround() ? 0.0D : vec3.y, vec3.z));
//        item.setDeltaMovement(vec3);
        level().addFreshEntity(item);
    }
}
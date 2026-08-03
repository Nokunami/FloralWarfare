package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IConcealMint;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.HideGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;

public class ShadowPea extends AbstractPeashooter implements IConcealMint, IHidablePlant {
    private static final EntityDataAccessor<Boolean> SHOW_SHADOW = SynchedEntityData.defineId(ShadowPea.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Float> HIDE_TICK = SynchedEntityData.defineId(ShadowPea.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> HIDE_TICK_OLD = SynchedEntityData.defineId(ShadowPea.class, EntityDataSerializers.FLOAT);

    float shadowFallO, shadowFall;

    public ShadowPea(EntityType<? extends ShadowPea> type, Level level) { super(type, level); }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(1, (new HurtByTargetGoal(this) {
            @Override public boolean canUse() { return super.canUse() && canPerformActions(); }
        }).setAlertOthers());
        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setInvalidatePredicate(entity -> !hasPlantPose(PlantPose.HIDING))));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HideGoal<>(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SHOW_SHADOW, true);
        entityData.define(HIDE_TICK, 0F);
        entityData.define(HIDE_TICK_OLD, 0F);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ShowShadow", isShadowVisible());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setShadowVisibility(tag.getBoolean("ShowShadow"));
    }

    public boolean isShadowVisible() { return entityData.get(SHOW_SHADOW); }
    public void setShadowVisibility(boolean visibility) { entityData.set(SHOW_SHADOW, visibility); }

    public float getHideTick() { return entityData.get(HIDE_TICK); }
    public void setHideTick(float tick) { entityData.set(HIDE_TICK, tick); }

    public float getHideTickO() { return entityData.get(HIDE_TICK_OLD); }
    public void setHideTickO(float tick) { entityData.set(HIDE_TICK_OLD, tick); }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantPropertiesConfig().shadowPea)
                .hideAnimDuration(15)
                ;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide()) {
            if (tickCount % 20 == 0) checkForMoonFlower(this);
        }
    }

    @Override public boolean secondaryInteract(Player player, ItemStack stack) {
        return !(stack.is(ItemTags.SWORDS) || stack.is(ItemTags.AXES)) && player.isSecondaryUseActive();
    }
    @Override public InteractionResult secondaryResult(Player player, ItemStack stack) {
        setShadowVisibility(!isShadowVisible());
        return InteractionResult.SUCCESS;
    }

    @Override
    public void animationTick() {
        super.animationTick();
        boolean shadow = isShadowVisible() || hasPlantPose(PlantPose.SPAWN) || hasPlantPose(PlantPose.HIDING);
        actionAnim2.animateWhen(shadow, tickCount);
        actionAnim3.animateWhen(!shadow, tickCount);
        actionAnim4.animateWhen(shadow, tickCount);
        actionAnim5.animateWhen(!shadow, tickCount);

        boolean hasShadow = isShadowVisible() || hasPlantPose(PlantPose.SPAWN) || hasPlantPose(PlantPose.HIDING);
        float i1 = onGround() && hasShadow ? 1 : -1;
        shadowFallO = shadowFall;
        shadowFall = Mth.clamp(shadowFall + (i1 / 10), 0, 1);
    }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        float f = isShadowVisible() ? 1 : -1;
        setBrightness(Mth.clamp(getBrightness() + (f / 10), 0, 1));
        float i = hasPlantPose(PlantPose.HIDING) ? 1 : -1;
        setHideTickO(getHideTick());
        setHideTick(Mth.clamp(getHideTick() + (i / 5), 0, 1));
    }

    public float shadowFall(float partialTick) { return Mth.lerp(partialTick, shadowFallO, shadowFall); }

    @Override public ConcealMintPowered getConcealMint() { return ConcealMintPowered.instance(this); }

    @Override public PlantHiding getHidingCap() { return PlantHiding.instance(this); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actionPredicate(super.actConfig().canUseGoal()
                        .and(mob -> !hasPlantPose(PlantPose.HIDING)));
    }
}
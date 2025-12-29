package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.PlantSupportGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class AbstractSupportPlant extends BasePlant implements ISupportPlant {
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SUPPORT = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.BOOLEAN);
    public int particleType = 0;
    public int defaultHealTick = 120;
    protected List<LivingEntity> supportList = new ArrayList<>();
    @Nullable public LivingEntity healingTarget;

    public AbstractSupportPlant(EntityType<? extends AbstractSupportPlant> type, Level level) {
        super(type, level);
        setActTick(getDefaultActionDelay());
        setSupportState(true);
    }

    @Override public void targetingGoals() { }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SOLAR_BANK, 0);
        entityData.define(ACCUMULATE_TICK, 800);
        entityData.define(SUPPORT, true);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulateTick", getAccumulateTick());
        tag.putBoolean("SupportState", getSupportState());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSolarBank(tag.getInt("SolarBank"));
        setAccumulateTick(tag.getInt("AccumulateTick"));
        setSupportState(tag.getBoolean("SupportState"));
    }

    @Override
    public void tick() {
        super.tick();

        float f = getActTick() < getAnimDelay() ? 1 : -2;
        brightnessLayerO = brightnessLayer;
        brightnessLayer = Mth.clamp(brightnessLayer + (f / (getAnimDelay())), 0, 1);
    }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulateTick", getAccumulateTick());
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("SolarBank")) setSolarBank(tag.getInt("SolarBank"));
        if (tag.contains("AccumulateTick")) setAccumulateTick(tag.getInt("AccumulateTick"));
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (player.isSecondaryUseActive()) {
            setSupportState(!getSupportState());
            return InteractionResult.SUCCESS;
        }
        if ((itemStack.is(FWItems.SUN.get()) || itemStack.is(FWItems.SUN_POUCH.get())) && getHealth() >= getMaxHealth() && getSolarBank() < 64) {
            playSound(FWSounds.COLLECT_SUN.get(), 1, 0.9F);
            setSolarBank(getSolarBank() + 1);
            if (!player.getAbilities().instabuild) {
                if (itemStack.is(FWItems.SUN_POUCH.get())) SunPouchItem.removeSun(itemStack, 1);
                else itemStack.shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override public int getMaxSolarBank() { return 64; }
    @Override public int getSolarBank() { return entityData.get(SOLAR_BANK); }
    @Override public void setSolarBank(int solarBank) { entityData.set(SOLAR_BANK, solarBank); }

    @Override public int getAccumulateTick() { return entityData.get(ACCUMULATE_TICK); }
    @Override public void setAccumulateTick(int accumulateTick) { entityData.set(ACCUMULATE_TICK, accumulateTick); }

    @Override public boolean requestForSun() { return getSolarBank() < 20; }

    @Override public boolean isAbleToSupport() { return getSupportState() && getSolarBank() > 0; }

    @Override public boolean shouldPathToTarget() { return false; }

    @Override public boolean getSupportState() { return entityData.get(SUPPORT); }
    @Override public void setSupportState(boolean state) { entityData.set(SUPPORT, state); }

    @Override public void healTargets() { }

    @Override public void clearEffects() { }

    @Override public void reviveTargets() { }

    @Override public List<LivingEntity> getSearchTarget() { return supportList; }

    @Override public @Nullable LivingEntity getSupportTarget() { return healingTarget; }
    @Override public void setSupportTarget(@Nullable LivingEntity target) { healingTarget = target; }

    @Override public boolean targetsForHeal() { return getSupportState(); }

    @Override public boolean targetsForEffect() { return getSupportState(); }

    @Override public boolean targetsForRevive() { return getSupportState(); }

    @Override public ActionProperties actConfig() { return new ActionProperties().actStatus(true).animDelay(15).actionDelay(60); }
}
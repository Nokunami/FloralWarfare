package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.PlantSupportGoal;
import nokunami.floral_warfare.common.entity.plants.abstracts.ActionPerformingPlant;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractSupportPlant extends ActionPerformingPlant implements ISupportPlant {
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SUPPORT = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.BOOLEAN);
    public int particleType = 0;
    public int defaultHealTick = 120;
    protected List<LivingEntity> supportList = new ArrayList<>();
    @Nullable public LivingEntity supportTarget;

    public AbstractSupportPlant(EntityType<? extends AbstractSupportPlant> type, Level level) {
        super(type, level);
        setActTick(getDefaultDelay());
        setSupportState(true);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        supportGoals();
    }

    @Override public void targetingGoals() { }

    // ----- [ SUPPORT LOGIC ]

    public void supportGoals() {
        goalSelector.addGoal(2, new PlantSupportGoal<>(this));
        goalSelector.addGoal(3, new AccumulateSolarBankGoal<>(this));
    }

    @Override public SolarBank getBank() { return SolarBank.instance(this); }

    @Override public boolean requestForSun() { return getSupportTarget() != null; }

//    @Override public boolean isAbleToSupport() { return getSupportState() && getSolarBank() > 0; }
    @Override public boolean isAbleToSupport() { return getSupportState() && getBank().hasSun(); }

    @Override public boolean shouldPathToTarget() { return false; }

    @Override public void healTargets() { }

    @Override public void effectTargets() { }

    @Override public void reviveTargets() { }

    @Override public List<LivingEntity> getSearchTarget() { return supportList; }

    @Override public @Nullable LivingEntity getSupportTarget() { return supportTarget; }
    @Override public void setSupportTarget(@Nullable LivingEntity target) { supportTarget = target; }

    @Override public boolean targetsForHeal() { return getSupportState(); }

    @Override public boolean targetsForEffect() { return getSupportState(); }

    @Override public boolean targetsForRevive() { return getSupportState(); }

    @Override public ActionConfig actConfig() {
        return new ActionConfig(this)
                .actStatus(true);
    }

    @Override public boolean canUseActionGoal(Entity target) { return true; }

    @Override public void preAction() { }
    @Override public void performAction(double damage) { }
    @Override public void postActionTick() { }

    @Override public void invalidateAction() { }

    // ----- [ DATA ]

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
//        tag.putInt("SolarBank", getSolarBank());
//        tag.putInt("AccumulateTick", getAccumulateTick());
        tag.putBoolean("SupportState", getSupportState());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        setSolarBank(tag.getInt("SolarBank"));
//        setAccumulateTick(tag.getInt("AccumulateTick"));
        setSupportState(tag.getBoolean("SupportState"));
    }

//    @Override public int getMaxSolarBank() { return 64; }
//    @Override public int getSolarBank() { return entityData.get(SOLAR_BANK); }
//    @Override public void setSolarBank(int solarBank) { entityData.set(SOLAR_BANK, solarBank); }

//    @Override public int getAccumulateTick() { return entityData.get(ACCUMULATE_TICK); }
//    @Override public void setAccumulateTick(int accumulateTick) { entityData.set(ACCUMULATE_TICK, accumulateTick); }

    @Override public boolean getSupportState() { return entityData.get(SUPPORT); }
    @Override public void setSupportState(boolean state) { entityData.set(SUPPORT, state); }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
//        tag.putInt("SolarBank", getSolarBank());
//        tag.putInt("AccumulateTick", getAccumulateTick());
        SolarBank.saveToPacket(this, tag);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
//        if (tag.contains("SolarBank")) setSolarBank(tag.getInt("SolarBank"));
//        if (tag.contains("AccumulateTick")) setAccumulateTick(tag.getInt("AccumulateTick"));
        SolarBank.loadFromPacket(this, tag);
    }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void tick() {
        super.tick();

        float f = getActTick() < this.getStartAnimDelay() && getSupportTarget() != null ? 1 : -2;
        brightnessLayerO = brightnessLayer;
        brightnessLayer = Mth.clamp(brightnessLayer + (f / (this.getStartAnimDelay())), 0, 1);
    }

    // ----- [ INTERACTION ]

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (player.isSecondaryUseActive()) {
            setSupportState(!getSupportState());
            return InteractionResult.SUCCESS;
        }
//        if ((itemStack.is(FWItems.SUN.get()) || itemStack.is(FWItems.SUN_POUCH.get())) && getHealth() >= getMaxHealth() && getSolarBank() < 64) {
        if ((itemStack.is(FWItems.SUN.get()) || itemStack.is(FWItems.SUN_POUCH.get())) && getHealth() >= getMaxHealth() && getBank().lessThan(64)) {
            playSound(FWSounds.COLLECT_SUN.get(), 1, 0.9F);
//            setSolarBank(getSolarBank() + 1);
            getBank().addSolarBank(1);
            if (!player.getAbilities().instabuild) {
                if (itemStack.is(FWItems.SUN_POUCH.get())) SunPouchItem.removeSun(itemStack, 1);
                else itemStack.shrink(1);
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    // ----- [ CLIENT ]
}
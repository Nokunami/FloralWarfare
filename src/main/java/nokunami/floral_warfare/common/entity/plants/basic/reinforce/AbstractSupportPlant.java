package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.ISupportPlant;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static nokunami.floral_warfare.api.util.MobUtil.isEntityHurt;
import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;

public abstract class AbstractSupportPlant extends BasePlant implements ISupportPlant {
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SUPPORT = SynchedEntityData.defineId(AbstractSupportPlant.class, EntityDataSerializers.BOOLEAN);
    public int particleType = 0;
    public int defaultHealTick = 120;
    protected List<LivingEntity> supportList = new ArrayList<>();
    @Nullable public LivingEntity supportTarget;

    public AbstractSupportPlant(EntityType<? extends AbstractSupportPlant> type, Level level) {
        super(type, level);
//        setActTick(getDefaultDelay());
//        setSupportState(true);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        supportGoals();
    }

    @Override public void targetingGoals() { }

    // ----- [ SUPPORT LOGIC ]

    public void supportGoals() {
//        goalSelector.addGoal(2, new PlantSupportGoal<>(this));
        goalSelector.addGoal(3, new AccumulateSolarBankGoal<>(this));
    }

    @Override public boolean pauseSolarGeneration() { return level().isNight() || !isPlantAlive() || !getBank().shouldAccumulate(); }

    @Override public SolarBank getBank() { return SolarBank.instance(this); }

    @Override public boolean requestForSun() { return getSupportTarget() != null; }

//    @Override public boolean isAbleToSupport() { return getSupportState() && getSolarBank() > 0; }
    @Override public boolean isAbleToSupport() { return getSupportState() && getBank().hasSun(); }

    @Override public boolean shouldPathToTarget() { return false; }

//    @Override public void healTargets() { }

//    @Override public void effectTargets() { }

//    @Override public void reviveTargets() { }

//    @Override public List<LivingEntity> getSearchTarget() { return supportList; }

    @Override public @Nullable LivingEntity getSupportTarget() { return supportTarget; }
    @Override public void setSupportTarget(@Nullable LivingEntity target) { supportTarget = target; }

//    @Override public boolean targetsForHeal() { return getSupportState(); }

//    @Override public boolean targetsForEffect() { return getSupportState(); }

//    @Override public boolean targetsForRevive() { return getSupportState(); }

    @Override public ActionConfig actConfig() {
        return new ActionConfig()
                .actionPredicate(plant -> {
                    if (getSupportTarget() instanceof AbstractPlant target && !target.isPlantAlive()) {
                        if (target.getSwoonTime() < 2400) {
                            return getBank().lessThan(5);
                        } else {
                            return getBank().hasSun();
                        }
                    }
                    return getBank().hasSun() && getSupportState() && getSupportTarget() != null;
                })
                .actStatus(getSupportState() || getSupportTarget() != null)
                ;
    }

    @Override public void preAction() { }
    @Override public void performAction(double damage) {
        broadcastSyncedActionsEvent();
        broadcastAnimEvent(1);
    }
    @Override public void postActionTick() { }

    @Override public void resetAction() { }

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
        tag.putBoolean("SupportState", getSupportState());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSupportState(tag.getBoolean("SupportState"));
    }

    @Override public boolean getSupportState() { return entityData.get(SUPPORT); }
    @Override public void setSupportState(boolean state) { entityData.set(SUPPORT, state); }

    @Override
    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
        super.saveToPacketTag(stack, tag, isTamed, isBaby);
//        CompoundTag tag = tag.getOrCreateTag();
        SolarBank.saveToPacket(this, tag, isTamed, isBaby);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        SolarBank.loadFromPacket(this, tag);
    }

    @Override
    public void displayInfo(Player player, List<AlmanacText> almanacTexts) {
        super.displayInfo(player, almanacTexts);
        if (getSupportTarget() != null)
            almanacTexts.add(AlmanacText.component(getSupportTarget().getName())
                    .setAdminOnly(true));
    }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void tick() {
        super.tick();

//        float f = getActTick() < getStartAnimDelay() && getSupportTarget() != null ? 1 : -1;
//        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
//        brightnessLayerO = brightnessLayer;
//        brightnessLayer = Mth.clamp(brightnessLayer + (f / (this.getStartAnimDelay())), 0, 1);
//        brightnessLayer = (float) Mth.clamp(brightnessLayer + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1);
    }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -1;
        setBrightness((float) Mth.clamp(getBrightness() + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1));
    }

    @Override
    public void syncedActions(int id) {
        if (getSyncedActId() == 10) {
            level().addParticle(FWParticles.ACCUMULATE_SUN.get(), getX(), getEyeY(), getZ(), 0, 0, 0);
            int i = getStartAnimDelay();
            boolean producingSun = getActTick() <= i && isAct();
            if (!producingSun) blink(true, i);
        }
        super.syncedActions(id);
    }

    // ----- [ INTERACTION ]

//    @Override
//    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
//        ItemStack itemStack = player.getItemInHand(hand);
//        if (player.isSecondaryUseActive()) {
//            setSupportState(!getSupportState());
//            return InteractionResult.SUCCESS;
//        }
//        if ((itemStack.is(FWItems.SUN.get()) || itemStack.is(FWItems.SUN_POUCH.get())) && getHealth() >= getMaxHealth() && getBank().lessThan(64)) {
//            playSound(FWSounds.COLLECT_SUN.get(), 1, 0.9F);
//            getBank().addSolarBank(1);
//            if (!playerInstaBuild(player)) {
//                if (itemStack.is(FWItems.SUN_POUCH.get())) SunPouchItem.removeSun(itemStack, 1);
//                else itemStack.shrink(1);
//            }
//            return InteractionResult.SUCCESS;
//        }
//        return super.mobInteract(player, hand);
//    }

    @Override
    public boolean secondaryInteract(Player player, ItemStack stack) {
        return hasSunInHand(stack) ? !getBank().capReached() && !isEntityHurt(this) : player.isSecondaryUseActive();
    }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        if (!hasSunInHand(stack)) {
            setSupportState(!getSupportState());
        } else {
//            playSound(FWSounds.COLLECT_SUN_OLD.get(), 1, 0.9F);
            playSound(FWSounds.COLLECT_SUN.get(), 1, 0.9F);
            getBank().addSolarBank(1);
            if (!playerInstaBuild(player)) {
                if (stack.is(FWItems.SUN_POUCH.get())) SunPouchItem.removeSun(stack, 1);
                else stack.shrink(1);
            }
        }
        return InteractionResult.SUCCESS;
    }

    public boolean hasSunInHand(ItemStack stack) { return stack.is(FWItems.SUN.get()) || stack.getItem() instanceof SunPouchItem; }

    // ----- [ CLIENT ]
}
package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.api.common.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.SunProducerGoal;
import nokunami.floral_warfare.common.entity.plants.abstracts.ActionPerformingPlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractSunProducer extends ActionPerformingPlant implements ISunProducer {
    private static final EntityDataAccessor<Boolean> PRODUCE_SUN = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DOUBLE_SUN = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.BOOLEAN);
    @Nullable public LivingEntity sunRequesterTarget;

    public AbstractSunProducer(EntityType<? extends ActionPerformingPlant> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        sunGoals();
    }

    @Override public void targetingGoals() { }

    // ----- [ SUN PRODUCER LOGIC ]

    @Override public LivingEntity getSunTarget() { return sunRequesterTarget; }
    @Override public void setSunTarget(LivingEntity target) { sunRequesterTarget = target; }

    protected void sunGoals() {
        goalSelector.addGoal(0, new SunProducerGoal<>(this));
//        goalSelector.addGoal(1, new SunDonatorGoal<>(this, LivingEntity.class, false, 8, 4, e -> e instanceof ISolarPower solarPower && solarPower.requestForSun()));
//        goalSelector.addGoal(2, new SunDonatorGoal<>(this, LivingEntity.class, false, 8, 4, e -> e instanceof Player && isProducingSun()));
        goalSelector.addGoal(3, new AccumulateSolarBankGoal<>(this));
    }

    @Override public SolarBank getBank() { return SolarBank.instance(this); }

    @Override public boolean pauseSunProduction() {
        boolean pause = getBank().capReached() && !isProducingSun();
        if (getSunTarget() != null && getSunTarget() instanceof ISolarPower sp) {
            return !sp.requestForSun();
        } else {
            return level().isNight() && !isProducingSun() || pause;
        }
    }

    @Override
    public boolean canUseActionGoal(Entity target) {
        return (canPerformActions() || getSunTarget() != null && getBank().hasSun()) && !isPlantBaby();
    }

    @Override public ActionConfig actConfig() {
        boolean sunDonator = getSunTarget() != null && getSunTarget() instanceof ISolarPower && getBank().hasSun();
        return new ActionConfig(this)
                .actStatus(true)
                .action(sunDonator ? 40 : 400, 20, 20)
                ;
    }

    @Override
    public void preAction() {
        super.preAction();
        setAct(true);
        if (getMaxLevel() > 0) {
            boolean chanceToSpawn2 = Mth.randomBetweenInclusive(random, 0, 50 - (Mth.clamp((getExp() / getMaxLevel()), 0, 1) * 45)) == 0 && getExp() > 0;
            if (chanceToSpawn2) setDoubleSun(true);
        }
        broadcastSyncedActionsEvent();
    }

    @Override
    public void performAction(double damage) {
        if (getExp() < getMaxLevel()) setExp(Mth.clamp(getExp() + random.nextIntBetweenInclusive(0, 5), 0, 100));
        int sunCount = isDoubleSun() ? 4 : 2;
        if (level() instanceof ServerLevel) {
            if (isProducingSun() || getSunTarget() != null && getSunTarget() instanceof ISolarPower sp && sp.requestForSun()) {
                if (getSunTarget() != null && getSunTarget() instanceof ISolarPower)
                    PlantSunOrb.spawnSun((ServerLevel) level(), position(), this, getSunTarget(), sunCount);
                else SunOrb.spawnSun((ServerLevel) level(), this, position(), sunCount);
            } else {
                getBank().addSolarBank(1);
                broadcastSyncedActionsEvent();
            }
        }
    }

    @Override
    public void invalidateAction() {
        setAct(false);
        setDoubleSun(false);
    }

    // ----- [ DATA ]

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PRODUCE_SUN, true);
        entityData.define(DOUBLE_SUN, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsAbleToProduceSun", isProducingSun());
        tag.putBoolean("DoubleSun", isDoubleSun());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        shouldProduceSun(tag.getBoolean("IsAbleToProduceSun"));
        setDoubleSun(tag.getBoolean("DoubleSun"));
    }

    @Override public boolean isProducingSun() { return entityData.get(PRODUCE_SUN); }
    public void shouldProduceSun(boolean produce) { entityData.set(PRODUCE_SUN, produce); }

    public boolean isDoubleSun() { return entityData.get(DOUBLE_SUN); }
    public void setDoubleSun(boolean doubleSun) { entityData.set(DOUBLE_SUN, doubleSun); }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
        SolarBank.saveToPacket(this, tag);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        SolarBank.loadFromPacket(this, tag);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .maxLevel(100);
    }

    // ----- [ ENTITY LOGIC ]

    @Override public void syncedActions(int id) {
        if (getSyncedActId() == 10) {
            level().addParticle(FWParticles.ACCUMULATE_SUN.get(), getX(), getEyeY(), getZ(), 0, 0, 0);
            boolean producingSun = getActTick() <= getStartAnimDelay() && isProducingSun();
            if (!producingSun) blink(true, getStartAnimDelay());
        } else super.syncedActions(id);
    }

    @Override
    public void tick() {
        super.tick();
        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && isAct()) && isProducingSun() && !isPlantSleeping() ? 1 : -1;
        brightnessLayerO = brightnessLayer;
        brightnessLayer = Mth.clamp(brightnessLayer + (f / getPreAnimDelay()), 0, 1);
    }

    @Override public boolean sleepingConditions() { return getType().is(FWEntityTypeTags.SOLAR_SLEEPER) ? getBank().shouldAccumulate() && super.sleepingConditions() : super.sleepingConditions(); }

    @Override
    public void onSleepStart() {
        super.onSleepStart();
        setActTick(getDefaultDelay());
    }

    // ----- [ INTERACTION ]

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        shouldProduceSun(!isProducingSun());
        return super.secondaryResult(player, stack);
    }

    // ----- [ CLIENT ]

    @Override
    public void idleTick() {
        ageIdleTick++;
        idleTickO = idleTick;
//        float f1 = isAct() && isProducingSun() && getActTick() > getPreAnimDelay() || walkAnimation.isMoving() || sleepDelay > 0 ? 1 : -1;
        float f1 = isAct() && isProducingSun() && getActTick() > getPreAnimDelay() || walkAnimation.isMoving() || isPlantSleeping() ? 1 : -1;
        idleTick = Mth.clamp(idleTick + (f1 * 0.1F), 0, 1);
    }

    @Override public void playAttackSound() {
        playSound(FWSounds.PRODUCE_SUN.get(), isProducingSun() && getSunTarget() != null ? 1 : 0.15F, 1);
    }

    @Override public boolean playIdleAnim() { return !(brightnessLayer > 0) && super.playIdleAnim(); }
}
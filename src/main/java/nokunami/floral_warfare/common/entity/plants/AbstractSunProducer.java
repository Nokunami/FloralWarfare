package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.api.plantTypes.ISunProducer;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.SunDonatorGoal;
import nokunami.floral_warfare.common.entity.sunOrb.PlantSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.ProduceSunGoal;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AbstractSunProducer extends BasePlant implements ISunProducer {
    private static final EntityDataAccessor<Boolean> PRODUCE_SUN = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SUN_AMOUNT = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(AbstractSunProducer.class, EntityDataSerializers.INT);
    private int sunProduceDefaultDelay = 600;
    public int startSunAnim = 0;
    public int defaultSunAmount = 1;
    @Nullable public LivingEntity sunRequesterTarget;

    public AbstractSunProducer(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        sunGoals();
    }

    @Override public void targetingGoals() { }

    protected void sunGoals() {
        goalSelector.addGoal(0, new ProduceSunGoal<>(this));
        goalSelector.addGoal(1, new SunDonatorGoal<>(this, LivingEntity.class, false, 8, 4, e -> e instanceof ISolarPower solarPower && solarPower.requestForSun()));
        goalSelector.addGoal(2, new SunDonatorGoal<>(this, LivingEntity.class, false, 8, 4, e -> e instanceof Player && isProducingSun()));
        goalSelector.addGoal(3, new AccumulateSolarBankGoal<>(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PRODUCE_SUN, true);
        entityData.define(SOLAR_BANK, 0);
        entityData.define(SUN_AMOUNT, 1);
        entityData.define(ACCUMULATE_TICK, 100);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsAbleToProduceSun", isProducingSun());
        tag.putInt("SunAmount", getSunAmount());
        tag.putInt("DefaultSunAmount", getDefaultSunAmount());
        tag.putDouble("DefaultSunDelay", getDefaultSunDelay());
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulateTick", getAccumulateTick());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        shouldProduceSun(tag.getBoolean("IsAbleToProduceSun"));
        setSunAmount(tag.getInt("SunAmount"));
        setDefaultSunAmount(tag.getInt("DefaultSunAmount"));
        setSunDefaultDelay(tag.getInt("DefaultSunDelay"));
        setSolarBank(tag.getInt("SolarBank"));
        setAccumulateTick(tag.getInt("AccumulateTick"));
    }

    @Override public void syncedActions() {
        ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 5));
    }

    @Override public void playAttackSound() {
        playSound(FWSounds.PRODUCE_SUN.get(), isProducingSun() && getSunTarget() != null ? 1 : 0.15F, 1);
    }

    @Override public boolean pauseSunProduction() {
        if (getSunTarget() != null && getSunTarget() instanceof ISolarPower sp) {
            return !sp.requestForSun();
        } else {
            return level().isNight() && !isProducingSun() || ISunProducer.super.pauseSunProduction();
        }
//        return (level().isNight() && !isProducingSun() || ISunProducer.super.pauseSunProduction()) && getSunTarget() == null;
    }

    @Override public boolean isProducingSun() { return entityData.get(PRODUCE_SUN); }
    public void shouldProduceSun(boolean produce) { entityData.set(PRODUCE_SUN, produce); }

    @Override public int getSolarBank() { return entityData.get(SOLAR_BANK); }
    @Override public void setSolarBank(int solarBank) { entityData.set(SOLAR_BANK, solarBank); }

    @Override public int getAccumulateTick() { return entityData.get(ACCUMULATE_TICK); }
    @Override public void setAccumulateTick(int accumulateTick) { entityData.set(ACCUMULATE_TICK, accumulateTick); }

    @Override public int getDefaultSunDelay() { return sunProduceDefaultDelay; }
    public void setSunDefaultDelay(int sunDelay) { sunProduceDefaultDelay = sunDelay; }

    public int getSunAmount() { return entityData.get(SUN_AMOUNT); }
    public void setSunAmount(int amount) { entityData.set(SUN_AMOUNT, amount); }

    public int getDefaultSunAmount() { return defaultSunAmount; }
    public void setDefaultSunAmount(int amount) { defaultSunAmount = amount; }

    @Override
    public void tick() {
        super.tick();
        float f = getActTick() < getAnimDelay() && isProducingSun() && !isPlantSleeping() ? 1 : -2;
        brightnessLayerO = brightnessLayer;
        brightnessLayer = Mth.clamp(brightnessLayer + (f / (getAnimDelay())), 0, 1);
//        if (getSunTarget() != null) addEffect(new MobEffectInstance(MobEffects.GLOWING, 10));
    }

    @Override public boolean sleepingConditions() { return getType().is(FWEntityTypeTags.SOLAR_SLEEPER) ? getSolarBank() <= 0 && super.sleepingConditions() : super.sleepingConditions(); }

    @Override public boolean playIdleAnim() { return !(brightnessLayer > 0) && super.playIdleAnim(); }

    public void dropSun() {
        if (getExp() < 100) setExp(Mth.clamp(getExp() + random.nextIntBetweenInclusive(0, 5), 0, 100));
        if (isProducingSun() || getSunTarget() != null && getSunTarget() instanceof ISolarPower sp && sp.requestForSun()) {
            if (level() instanceof ServerLevel) {
                boolean chanceToSpawn2 = Mth.randomBetweenInclusive(random, 0, 50 - (Mth.clamp((getExp() / 100), 0, 1) * 45)) == 0 && getExp() > 0;
                if (getSunTarget() != null && getSunTarget() instanceof ISolarPower) {
                    if (chanceToSpawn2) PlantSunOrb.spawnSun((ServerLevel) level(), position(), this, getSunTarget());
                    PlantSunOrb.spawnSun((ServerLevel) level(), position(), this, getSunTarget());
                } else {
                    if (chanceToSpawn2) SunOrb.spawnSun((ServerLevel) level(), position());
                    SunOrb.spawnSun((ServerLevel) level(), position());
                }
            }
        } else {
            setSolarBank(getSolarBank() + 1);
            sendSyncedActionsEvent();
        }
    }

    @Override public LivingEntity getSunTarget() { return sunRequesterTarget; }
    @Override public void setSunTarget(LivingEntity target) { sunRequesterTarget = target; }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt("SunAmount", getSunAmount());
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulateTick", getAccumulateTick());
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("SunAmount")) setSunAmount(tag.getInt("SunAmount"));
        if (tag.contains("SolarBank")) setSolarBank(tag.getInt("SolarBank"));
        if (tag.contains("AccumulateTick")) setAccumulateTick(tag.getInt("AccumulateTick"));
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        if (player.isSecondaryUseActive()) {
            toggleSunProduction();
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    public void toggleSunProduction() { shouldProduceSun(!this.isProducingSun()); }

    @Override public ActionProperties actConfig() {
        return new ActionProperties()
                .actionDelay(getSunTarget() != null && getSunTarget() instanceof ISolarPower && getSolarBank() > 0 ? 40 : 400);
    }
}
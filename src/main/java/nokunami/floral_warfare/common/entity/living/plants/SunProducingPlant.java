package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISolarBank;
import nokunami.floral_warfare.api.ISunProducer;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.entity.SunOrb;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.ProduceSunGoal;
import org.jetbrains.annotations.NotNull;

public abstract class SunProducingPlant extends AbstractPlant implements ISunProducer, ISolarBank {
    private static final EntityDataAccessor<Boolean> PRODUCE_SUN = SynchedEntityData.defineId(SunProducingPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> SUN_COOLDOWN = SynchedEntityData.defineId(SunProducingPlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(SunProducingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SUN_AMOUNT = SynchedEntityData.defineId(SunProducingPlant.class, EntityDataSerializers.INT);
    private double sunProduceDefaultDelay = 400;
    public int startSunAnim = 0;
    public int defaultSunAmount = 1;

    public SunProducingPlant(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new ProduceSunGoal<>(this));
        this.goalSelector.addGoal(1, new AccumulateSolarBankGoal<>(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PRODUCE_SUN, true);
        this.entityData.define(SUN_COOLDOWN, 400F);
        this.entityData.define(SOLAR_BANK, 0);
        this.entityData.define(SUN_AMOUNT, 1);
    }

    @Override
    public void makeParticles() {
        ModParticleUtil.spawnParticlesOnEntity(level(), position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 5));
    }

    @Override
    public boolean isAbleToProduceSun() {
        return this.entityData.get(PRODUCE_SUN);
    }

    public void shouldProduceSun(boolean produce) {
        this.entityData.set(PRODUCE_SUN, produce);
    }

    @Override
    public int getSolarBank() {
        return this.entityData.get(SOLAR_BANK);
    }

    @Override
    public void setSolarBank(int solarBank) {
        this.entityData.set(SOLAR_BANK, solarBank);
    }

    @Override
    public double getDefaultSunDelay() {
        return sunProduceDefaultDelay;
    }

    public void setSunDefaultDelay(int sunDelay) {
        sunProduceDefaultDelay = sunDelay;
    }

    @Override
    public double getSunProduceCooldown() {
        return this.entityData.get(SUN_COOLDOWN);
    }

    public void setSunProduceCooldown(double cooldown) {
        this.entityData.set(SUN_COOLDOWN, (float) cooldown);
    }

    @Override
    public int getSunAnim() {
        return  startSunAnim;
    }

    public void setSunAnim(int amount) {
        this.startSunAnim = amount;
    }

    public int getSunAmount() {
        return this.entityData.get(SUN_AMOUNT);
    }

    public void setSunAmount(int amount) {
        this.entityData.set(SUN_AMOUNT, amount);
    }

    public int getDefaultSunAmount() {
        return this.defaultSunAmount;
    }

    public void setDefaultSunAmount(int amount) {
        this.defaultSunAmount = amount;
    }

    @Override
    public void tick() {
        super.tick();
        this.canSleep(this.getSolarBank() <= 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsAbleToProduceSun", this.isAbleToProduceSun());
        tag.putInt("SunAmount", this.getSunAmount());
        tag.putInt("DefaultSunAmount", this.getDefaultSunAmount());
        tag.putDouble("SunProduceCooldown", this.getSunProduceCooldown());
        tag.putDouble("SunProduceDefaultCooldown", this.getDefaultSunDelay());
        tag.putInt("SolarBank", this.getSolarBank());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.shouldProduceSun(tag.getBoolean("IsAbleToProduceSun"));
        if (tag.contains("SunAmount"))
            this.setSunAmount(tag.getInt("SunAmount"));
        if (tag.contains("DefaultSunAmount"))
            this.setDefaultSunAmount(tag.getInt("DefaultSunAmount"));
        if (tag.contains("SunProduceCooldown"))
            this.setSunProduceCooldown(tag.getDouble("SunProduceCooldown"));
        if (tag.contains("SunProduceDefaultCooldown"))
            this.setSunDefaultDelay(tag.getInt("SunProduceDefaultCooldown"));
        if (tag.contains("SolarBank", 99))
            this.setSolarBank(tag.getInt("SolarBank"));
    }

    public void dropSun() {
        setSunProduceCooldown(getDefaultSunDelay());
        if (this.level() instanceof ServerLevel) {
            SunOrb.spawnSun((ServerLevel) this.level(), this.position(), 1);
        }
    }
}

package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.PlantSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.common.entity.MobUtil.AttributeUtil.attributeUtil;
import static nokunami.floral_warfare.common.entity.MobUtil.isRequestingSun;

public class SunShroom extends AbstractSunProducer {
    private static final EntityDataAccessor<Integer> GROWTH_TICK = SynchedEntityData.defineId(SunShroom.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> GROWN = SynchedEntityData.defineId(SunShroom.class, EntityDataSerializers.BOOLEAN);

    public SunShroom(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setGrowthTick(2400);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 8)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        return isPlantBaby() ? EntityDimensions.scalable(0.45F, 0.45F) : isGrown() ? EntityDimensions.scalable(0.75F, 0.9F) :  EntityDimensions.scalable(0.45F, 0.6F);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(GROWTH_TICK, 2400);
        entityData.define(GROWN, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("GrowthTick", getGrowthTick());
        tag.putBoolean("Grown", isGrown());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setGrowthTick(tag.getInt("GrowthTick"));
        setGrowth(tag.getBoolean("Grown"));
    }

    public int getGrowthTick() { return entityData.get(GROWTH_TICK); }
    public void setGrowthTick(int tick) { entityData.set(GROWTH_TICK, tick); }

    public boolean isGrown() { return entityData.get(GROWN); }
    public void setGrowth(boolean grown) { entityData.set(GROWN, grown); }

    @Override
    public void tick() {
        super.tick();
        if (!isBaby()) {
            if (getGrowthTick() > 0 && canPerformActions()) setGrowthTick(getGrowthTick() - 1);
            if (getGrowthTick() < 30) {
                if (!isGrown()) playSound(FWSounds.GROWTH.get());
                setGrowth(true);
                refreshDimensions();
                attributeUtil(this, FWAttributes.SOLAR_BANK).modify(32);
            } else {
                refreshDimensions();
            }
        }
    }

    @Override public boolean playIdleAnim() { return (getGrowthTick() <= 0 || getGrowthTick() >= 35) && super.playIdleAnim(); }

    @Override
    public void animationTick() {
        super.animationTick();
        actionAnim2.animateWhen(!isGrown(), tickCount);
        actionAnim3.animateWhen(isGrown(), tickCount);
    }

    @Override
    public void saveToPacketTag(ItemStack stack, boolean isTamed, boolean isBaby) {
        super.saveToPacketTag(stack, isTamed, isBaby);
        CompoundTag tag = stack.getOrCreateTag();
        if (!isGrown()) {
            tag.putInt("GrowthTick", getAge());
        } else {
            tag.putInt("GrowthTick", 36);
            tag.putBoolean("Grown", isGrown());
        }
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("GrowthTick")) setAge(tag.getInt("GrowthTick"));
        if (tag.contains("Grown")) {
            setGrowth(tag.getBoolean("Grown"));
            attributeUtil(this, FWAttributes.SOLAR_BANK).modify(32);
        }
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.sunShroom, PacketCooldown.sunShroom);
    }

    @Override public boolean pauseSunProduction() { return super.pauseSunProduction() && (getGrowthTick() <= 0 || getGrowthTick() >= 35); }

    @Override
    public void spawnSun() {
        int sunCount = (isGrown() ? 2 : 1) * (isDoubleSun() ? 2 : 1);
        if (level() instanceof ServerLevel serverLevel) {
            boolean normalSun = getSunTarget() instanceof Player && isProducingSun();
            boolean plantSun = getSunTarget() instanceof AbstractPlant;

            if (normalSun) SunOrb.spawnSun(serverLevel, this, position(), sunCount);
            else if (plantSun) {
                if (isRequestingSun(getSunTarget())) PlantSunOrb.spawnSun(serverLevel, this, position(), getSunTarget(), sunCount);
                else PlantHealingSunOrb.spawnSun(serverLevel, this, position(), true, sunCount, sunCount);
            }
            else if (!getBank().capReached()) {
                getBank().setSolarBank(1);
                broadcastSyncedActionsEvent();
            }
        }
    }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .action(40, 20, 15)
                ;
    }
}
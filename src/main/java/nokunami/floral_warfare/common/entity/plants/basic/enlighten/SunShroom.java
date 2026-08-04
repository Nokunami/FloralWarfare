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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.api.common.SunSpawner;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;
import static nokunami.floral_warfare.api.common.SunSpawner.produceSun;
import static nokunami.floral_warfare.api.common.SunSpawner.spawnSun;
import static nokunami.floral_warfare.api.util.MobUtil.AttributeUtil.attributeUtil;
import static nokunami.floral_warfare.api.util.MobUtil.isRequestingSun;

public class SunShroom extends AbstractSunProducer {
    private static final EntityDataAccessor<Integer> GROWTH_TICK = SynchedEntityData.defineId(SunShroom.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> GROWN = SynchedEntityData.defineId(SunShroom.class, EntityDataSerializers.BOOLEAN);

    public SunShroom(EntityType<? extends AbstractSunProducer> type, Level level) { super(type, level); }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
//        setGrowthTick(2400);
        if (!isBaby()) {
            setGrowthStage(-1);
            setAge(-2400);
        }
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 16)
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
//        tag.putInt("GrowthTick", getGrowthTick());
//        tag.putBoolean("Grown", isGrown());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        setGrowthTick(tag.getInt("GrowthTick"));
//        setGrowth(tag.getBoolean("Grown"));
    }

    public int getGrowthTick() { return entityData.get(GROWTH_TICK); }
    public void setGrowthTick(int tick) { entityData.set(GROWTH_TICK, tick); }

    public boolean isGrown() { return entityData.get(GROWN); }
    public void setGrowth(boolean grown) { entityData.set(GROWN, grown); }

    @Override
    public void tick() {
        super.tick();
//        if (!isBaby()) {
//            if (getGrowthTick() > 0 && canPerformActions()) setGrowthTick(getGrowthTick() - 1);
//            if (getGrowthTick() < 30) {
//                if (!isGrown()) playSound(FWSounds.GROWTH.get());
//                setGrowth(true);
//                refreshDimensions();
//                attributeUtil(this, FWAttributes.SOLAR_BANK).modify(32);
//            } else {
//                refreshDimensions();
//            }
//        }
    }

    @Override
    public void ageTick() {
        if (!isBaby() && getAge() == 0 && getGrowthStage() == -1) {
            setGrowthStage(0);
            attributeUtil(this, FWAttributes.SOLAR_BANK).modify(48);
            refreshDimensions();
            playSound(FWSounds.GROWTH.get());
        }
        if (getGrowthStage() == -1 && canPerformActions()) {
            if (getAge() <= 0) setAge(getAge() + (getAge() < 0 ? 1 : -1));
        }
        super.ageTick();
    }

    @Override
    public void growUp() {
        if (getAge() <= 0 && getGrowthStage() == 3) {
            setGrowthStage(-1);
            setAge(-2400);
            setPlantBaby(false);
        }
    }

    @Override
    public void growthInteraction(ItemStack stack) {
        if (getGrowthStage() <= 2) super.growthInteraction(stack);
        else {
            setGrowthStage(-1);
            setAge(-2400);
        }
    }

    @Override
    public int getAgeLimit(int offset) {
        return super.getAgeLimit(offset);
    }

    //    @Override public boolean playIdleAnim() { return (getGrowthTick() <= 0 || getGrowthTick() >= 35) && super.playIdleAnim(); }
    @Override public boolean playIdleAnim() { return (getAge() <= -35 || getAge() >= 0) && super.playIdleAnim(); }

    @Override
    public void animationTick() {
        super.animationTick();
//        actionAnim2.animateWhen(!isGrown(), tickCount);
//        actionAnim3.animateWhen(isGrown(), tickCount);
        boolean isGrown = getGrowthStage() == 0;
        actionAnim2.animateWhen(!isGrown, tickCount);
        actionAnim3.animateWhen(isGrown, tickCount);
    }

//    @Override
//    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
//        super.saveToPacketTag(stack, tag, isTamed, isBaby);
//        CompoundTag tag = stack.getOrCreateTag();
//        if (!isGrown()) {
//            tag.putInt("GrowthTick", getAge());
//        } else {
//            tag.putInt("GrowthTick", 36);
//            tag.putBoolean("Grown", isGrown());
//        }
//    }

//    @Override
//    public void loadFromPacketTag(CompoundTag tag) {
//        super.loadFromPacketTag(tag);
//        if (tag.contains("GrowthTick")) setAge(tag.getInt("GrowthTick"));
//        if (tag.contains("Grown")) {
//            setGrowth(tag.getBoolean("Grown"));
//            attributeUtil(this, FWAttributes.SOLAR_BANK).modify(32);
//        }
//    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .setWithConfig(plantPropertiesConfig().sunShroom)
                ;
    }

//    @Override public boolean pauseSunProduction() { return super.pauseSunProduction() && (getGrowthTick() <= 0 || getGrowthTick() >= 35); }
    @Override public boolean pauseSunProduction() { return super.pauseSunProduction() && (getAge() <= -35 || getAge() <= 0); }

    @Override
    public <T extends AbstractPlant> T extraData(T transformingInto) {
        if (transformingInto instanceof SunShroom sunShroom) {
            sunShroom.setGrowthStage(-1);
            sunShroom.setAge(-2400);
        }
        return super.extraData(transformingInto);
    }

    @Override
    public void sun() {
        int sunCount = (isGrown() ? 2 : 1) * (isDoubleSun() ? 2 : 1);
        produceSun(this, sunCount);
    }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .action(400, 20, 15)
                ;
    }
}
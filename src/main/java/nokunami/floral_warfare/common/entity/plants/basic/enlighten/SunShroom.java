package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SunShroom extends AbstractSunProducer {
    private static final EntityDataAccessor<Integer> GROWTH_TICK = SynchedEntityData.defineId(SunShroom.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> GROWN = SynchedEntityData.defineId(SunShroom.class, EntityDataSerializers.BOOLEAN);

    public SunShroom(EntityType<? extends AbstractSunProducer> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.sunShroom);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setGrowthTick(2400);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

//    @Override
//    protected @NotNull AABB makeBoundingBox() {
//        super.makeBoundingBox()
//        return isGrown() ? new AABB();
//        float f1 = this.getType().getWidth() / 2.0F;
//        return new AABB(blockPosition()).move(this.getX() - (double)f1, this.getY(), this.getZ() - (double)f1);
//    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        return isGrown() ? EntityDimensions.scalable(0.75F, 0.9F) :  EntityDimensions.scalable(0.45F, 0.6F);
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
        if (getGrowthTick() > 0 && canPerformActions()) setGrowthTick(getGrowthTick() - 1);
        if (getGrowthTick() < 30) {
            if (!isGrown()) playSound(FWSounds.GROWTH.get());
            setGrowth(true);
            refreshDimensions();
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
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
        if (!isGrown()) tag.putInt("GrowthTick", getAge());
        else tag.putBoolean("Grown", isGrown());
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("GrowthTick")) setAge(tag.getInt("GrowthTick"));
        if (tag.contains("Grown")) setGrowth(tag.getBoolean("Grown"));
    }

    @Override public int getMaxSolarBank() { return isGrown() ? 32 : 8; }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties()
                .actionDelay(getSunTarget() != null && getSunTarget() instanceof ISolarPower && getSolarBank() > 0 ? 60 : 800)
                .animDelay(15);
    }
}
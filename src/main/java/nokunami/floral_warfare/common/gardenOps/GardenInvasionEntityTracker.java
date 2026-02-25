package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class GardenInvasionEntityTracker extends Entity {
    protected static final EntityDataAccessor<Boolean> WAVE_ACTIVE = SynchedEntityData.defineId(GardenInvasionEntityTracker.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Integer> WAVE_TICKS = SynchedEntityData.defineId(GardenInvasionEntityTracker.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> WAVE = SynchedEntityData.defineId(GardenInvasionEntityTracker.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> ENTITY_AMOUNT = SynchedEntityData.defineId(GardenInvasionEntityTracker.class, EntityDataSerializers.INT);

    public GardenInvasionEntityTracker(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean shouldRender(double pX, double pY, double pZ) {
        return false;
    }

    @Override
    protected void defineSynchedData() {
        entityData.define(WAVE_ACTIVE, false);
        entityData.define(WAVE_TICKS, 0);
        entityData.define(WAVE, 0);
        entityData.define(ENTITY_AMOUNT, 0);
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
//        tag.g
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
    }

    public boolean isWaveActive() { return entityData.get(WAVE_ACTIVE); }
    public void setWaveActive(boolean active) { entityData.set(WAVE_ACTIVE, active); }

    public int getWaveTicks() { return entityData.get(WAVE_TICKS); }
    public void setWaveTicks(int tick) { entityData.set(WAVE_TICKS, tick); }

    public int getWave() { return entityData.get(WAVE); }
    public void setWave(int tick) { entityData.set(WAVE, tick); }

    public int getEntityAmount() { return entityData.get(ENTITY_AMOUNT); }
    public void setEntityAmount(int tick) { entityData.set(ENTITY_AMOUNT, tick); }
}

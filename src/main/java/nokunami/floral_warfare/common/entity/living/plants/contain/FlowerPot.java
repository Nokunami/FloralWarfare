package nokunami.floral_warfare.common.entity.living.plants.contain;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IPotPlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

public class FlowerPot extends AbstractPlant implements IPotPlant {
    protected static final EntityDataAccessor<Boolean> IS_POTTED = SynchedEntityData.defineId(FlowerPot.class, EntityDataSerializers.BOOLEAN);

    public FlowerPot(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.flowerPot);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_POTTED, false);
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isPotted() {
        return this.entityData.get(IS_POTTED);
    }

    public void setPotted(boolean set) {
        this.entityData.set(CAN_PERFORM_ACTIONS, set);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsPotted", this.isPotted());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setPotted(tag.getBoolean("IsPotted"));
    }

    @Override
    public boolean canBePlantedOn() {
        return !this.isPotted() && super.canBePlantedOn();
    }
}

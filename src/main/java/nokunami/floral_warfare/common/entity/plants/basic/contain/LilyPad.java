package nokunami.floral_warfare.common.entity.plants.basic.contain;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IPotPlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

public class LilyPad extends BasePlant implements IPotPlant {
    protected static final EntityDataAccessor<Boolean> IS_POTTED = SynchedEntityData.defineId(LilyPad.class, EntityDataSerializers.BOOLEAN);

    public LilyPad(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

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
    public boolean hasPottedPlant() {
        return this.entityData.get(IS_POTTED);
    }

    public void setPotted(boolean set) {
        this.entityData.set(IS_POTTED, set);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsPotted", this.hasPottedPlant());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setPotted(tag.getBoolean("IsPotted"));
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.lilyPad, PacketCooldown.lilyPad);
    }

    @Override
    public boolean canBePlantedOn() {
        return !this.hasPottedPlant() && super.canBePlantedOn();
    }
}

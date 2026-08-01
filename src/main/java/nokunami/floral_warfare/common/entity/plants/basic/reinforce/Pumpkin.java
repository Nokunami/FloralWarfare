package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IVinePlant;
import nokunami.floral_warfare.common.entity.PlantProperties;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class Pumpkin extends AbstractWallPlant implements IVinePlant {
    protected static final EntityDataAccessor<Optional<UUID>> VINED_PLANT_UUID = SynchedEntityData.defineId(Pumpkin.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Boolean> IS_PLANTABLE = SynchedEntityData.defineId(Pumpkin.class, EntityDataSerializers.BOOLEAN);

    public Pumpkin(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);

        // copied form crops and corpses WallNut
        lookControl = new LookControl(this) {
            @Override
            public void tick() {
                if (resetXRotOnTick()) {
                    mob.setXRot(0);
                }
            }

            @Override
            protected boolean resetXRotOnTick() {
                return false;
            }
        };
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(VINED_PLANT_UUID, Optional.empty());
        this.entityData.define(IS_PLANTABLE, true);
    }

    @Override
    public @Nullable UUID getVeinedPlantUUID() {
        return this.entityData.get(VINED_PLANT_UUID).orElse(null);
    }

    public void setVinedPlantUUID(@Nullable UUID uuid) {
        this.entityData.set(VINED_PLANT_UUID, Optional.ofNullable(uuid));
    }

    @Override
    public boolean isPlantable() {
        return this.entityData.get(IS_PLANTABLE);
    }

    public void setPlantable(boolean plantable) {
        this.entityData.set(IS_PLANTABLE, plantable);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.getVeinedPlantUUID() != null)
            tag.putUUID("VinedPlant", this.getVeinedPlantUUID());
        tag.putBoolean("IsPlantable", this.isPlantable());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        UUID uuid1;
        if (tag.hasUUID("VinedPlant")) {
            uuid1 = tag.getUUID("VinedPlant");
        } else {
            String s = tag.getString("VinedPlant");
            uuid1 = OldUsersConverter.convertMobOwnerIfNecessary(this.getServer(), s);
        }
        if (uuid1 != null) this.setVinedPlantUUID(uuid1);
        this.setPlantable(tag.getBoolean("IsPlantable"));
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.pumpkin, PacketCooldown.pumpkin)
                .setWithConfig(plantPropertiesConfig().pumpkin)
                ;
    }

    @Override
    public void baseTick() {
        // copied form crops and corpses WallNut
        if (firstTick) {
            setYRot(Math.round(getYRot()/90) * 90);
            setYHeadRot(Math.round(getYRot()/90) * 90);
            setYBodyRot(Math.round(getYRot()/90) * 90);
        }
        super.baseTick();
    }

    @Override
    public boolean canBePlantedOn() {
        return !this.isPlantable() && super.canBePlantedOn();
    }
}

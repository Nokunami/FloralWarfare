package nokunami.floral_warfare.common.entity.living.plants.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IConcealMint;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;

public class ShadowPea extends AbstractPeashooter implements IConcealMint {
    private static final EntityDataAccessor<Boolean> CONCEAL_MINT_POWER = SynchedEntityData.defineId(ShadowPea.class, EntityDataSerializers.BOOLEAN);

    public ShadowPea(EntityType<? extends ShadowPea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.peashooter);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CONCEAL_MINT_POWER, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ConcealMintPowered", this.isEmpowered());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setEmpowered(tag.contains("ConcealMintPowered"));
    }

    @Override
    public boolean isEmpowered() {
        return this.entityData.get(CONCEAL_MINT_POWER);
    }

    @Override
    public void setEmpowered(boolean power) {
        this.entityData.set(CONCEAL_MINT_POWER, power);
    }


    @Override
    public void tick() {
        super.tick();
        this.checkForMoonFlower(this);
    }
}

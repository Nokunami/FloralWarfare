package nokunami.floral_warfare.common.entity.living.plants.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IConcealMint;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

public class MoonFlower extends AbstractPlant implements IConcealMint {
    private static final EntityDataAccessor<Boolean> CONCEAL_MINT_POWER = SynchedEntityData.defineId(MoonFlower.class, EntityDataSerializers.BOOLEAN);

    public MoonFlower(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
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
        this.checkConcealMints(this);
    }
}

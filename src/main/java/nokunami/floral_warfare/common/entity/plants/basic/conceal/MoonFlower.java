package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IConcealMint;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.plants.AbstractSunProducer;
import org.jetbrains.annotations.NotNull;

public class MoonFlower extends AbstractSunProducer implements IConcealMint {
//    private static final EntityDataAccessor<Boolean> CONCEAL_MINT_POWER = SynchedEntityData.defineId(MoonFlower.class, EntityDataSerializers.BOOLEAN);

    public MoonFlower(EntityType<? extends AbstractSunProducer> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
//        this.entityData.define(CONCEAL_MINT_POWER, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
//        tag.putBoolean("ConcealMintPowered", this.isEmpowered());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        this.setEmpowered(tag.contains("ConcealMintPowered"));
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties();
    }

//    @Override public boolean isEmpowered() {
//        return this.entityData.get(CONCEAL_MINT_POWER);
//    }
//    @Override public void setEmpowered(boolean power) {
//        this.entityData.set(CONCEAL_MINT_POWER, power);
//    }

    @Override
    public ConcealMintPowered getConcealMint() {
        return ConcealMintPowered.instance(this);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide()) {
            checkConcealMints(this);
        }
    }

//    @Override
//    public void aiStep() {
//        super.tick();
//    }
}

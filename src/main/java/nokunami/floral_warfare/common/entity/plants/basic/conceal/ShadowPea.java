package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IConcealMint;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.HideGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPeashooter;

public class ShadowPea extends AbstractPeashooter implements IConcealMint, IHidablePlant {
//    private static final EntityDataAccessor<Boolean> CONCEAL_MINT_POWER = SynchedEntityData.defineId(ShadowPea.class, EntityDataSerializers.BOOLEAN);

    public ShadowPea(EntityType<? extends ShadowPea> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HideGoal<>(this));
    }

    //    @Override
//    protected void defineSynchedData() {
//        super.defineSynchedData();
//        entityData.define(CONCEAL_MINT_POWER, false);
//    }

//    @Override
//    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
//        super.addAdditionalSaveData(tag);
//        tag.putBoolean("ConcealMintPowered", isEmpowered());
//    }

//    @Override
//    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
//        super.readAdditionalSaveData(tag);
//        setEmpowered(tag.contains("ConcealMintPowered"));
//    }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .packet(PlantSunCost.shadowPea, PacketCooldown.shadowPea)
                ;
    }

//    @Override public boolean isEmpowered() { return entityData.get(CONCEAL_MINT_POWER); }
//    @Override public void setEmpowered(boolean power) { entityData.set(CONCEAL_MINT_POWER, power); }

    @Override
    public void aiStep() {
        super.aiStep();
        checkForMoonFlower(this);
    }

    @Override public ConcealMintPowered getConcealMint() { return ConcealMintPowered.instance(this); }

    @Override public PlantHiding getHidingCap() { return PlantHiding.instance(this); }
}
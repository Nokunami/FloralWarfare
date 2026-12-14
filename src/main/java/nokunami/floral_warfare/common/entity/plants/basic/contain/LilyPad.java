package nokunami.floral_warfare.common.entity.plants.basic.contain;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IPotPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class LilyPad extends BasePlant implements IPotPlant {
    protected static final EntityDataAccessor<Boolean> IS_POTTED = SynchedEntityData.defineId(LilyPad.class, EntityDataSerializers.BOOLEAN);

    public LilyPad(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);

        // copied form crops and corpses WallNut
        lookControl = new LookControl(this) {
            @Override
            public void tick() {
                if (resetXRotOnTick()) mob.setXRot(0);

                if (lookAtCooldown > 0) {
                    lookAtCooldown--;
                    getYRotD().ifPresent(p_287447_ -> mob.yHeadRot = rotateTowards(mob.yHeadRot, p_287447_, yMaxRotSpeed));
                    getXRotD().ifPresent(p_352768_ -> mob.setXRot(rotateTowards(mob.getXRot(), p_352768_, xMaxRotAngle)));
                }
            }

            @Override protected boolean resetXRotOnTick() { return false; }
        };
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        entityData.define(IS_POTTED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsPotted", hasPottedPlant());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPotted(tag.getBoolean("IsPotted"));
    }

    @Override public boolean hasPottedPlant() { return entityData.get(IS_POTTED); }
    public void setPotted(boolean set) { entityData.set(IS_POTTED, set); }

    @Override public boolean isPushable() { return false; }

    @Override
    public void baseTick() {
        super.baseTick();
        if (firstTick) {
            setYRot(Math.round(getYRot()/90) * 90);
            setYHeadRot(Math.round(getYRot()/90) * 90);
            setYBodyRot(Math.round(getYRot()/90) * 90);
        }
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
//                .packet(PlantSunCost.lilyPad, PacketCooldown.lilyPad)
                .setWithConfig(plantInfoConfig().lilyPad)
                ;
    }

    @Override public boolean canBePlantedOn() { return !hasPottedPlant() && super.canBePlantedOn(); }
}
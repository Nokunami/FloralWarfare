package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class MissileToe extends BasePlant {
    private static final EntityDataAccessor<Boolean> MANUAL_MODE = SynchedEntityData.defineId(MissileToe.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> CHARGED = SynchedEntityData.defineId(MissileToe.class, EntityDataSerializers.BOOLEAN);

    public MissileToe(EntityType<? extends BasePlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 120)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.FOLLOW_RANGE, 40)
                ;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        entityData.define(MANUAL_MODE, false);
        entityData.define(CHARGED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ManualMode", isManualMode());
        tag.putBoolean("Charged", isCharged());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setManualMode(tag.getBoolean("ManualMode"));
        setCharged(tag.getBoolean("Charged"));
    }

    public boolean isManualMode() { return entityData.get(MANUAL_MODE); }
    public void setManualMode(boolean manualMode) { entityData.set(MANUAL_MODE, manualMode); }

    public boolean isCharged() { return entityData.get(CHARGED); }
    public void setCharged(boolean charged) { entityData.set(CHARGED, charged); }

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
        tamedHealthStat(this, 30);
    }

    @Override public boolean isAbleToMove() { return !isManualMode() && super.isAbleToMove(); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().missileToe);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actionPredicate(DefaultActionPredicates.attackingPlant
                        .and((m, g) -> isCharged()));
    }
}
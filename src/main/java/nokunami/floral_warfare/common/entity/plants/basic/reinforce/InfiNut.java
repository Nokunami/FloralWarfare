package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IProtector;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import org.jetbrains.annotations.NotNull;

public class InfiNut extends AbstractWallPlant implements IProtector {
    private static final EntityDataAccessor<Float> FORCE_FIELD_HP = SynchedEntityData.defineId(InfiNut.class, EntityDataSerializers.FLOAT);

    public InfiNut(EntityType<? extends AbstractWallPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 50)
                ;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        entityData.define(FORCE_FIELD_HP, 300F);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("ForceFieldHP", getForceFieldHealth());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setForceFieldHealth(tag.getFloat("ForceFieldHP"));
    }

    public float getForceFieldHealth() { return entityData.get(FORCE_FIELD_HP); }
    public void setForceFieldHealth(float hp) { entityData.set(FORCE_FIELD_HP, hp); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo();
    }

    @Override
    public void divertDamage(DamageSource source, float damage) {
    }
}
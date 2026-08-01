package nokunami.floral_warfare.common.entity.plants.basic.conceal;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.IConcealMint;
import nokunami.floral_warfare.api.common.IHidablePlant;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.HideGoal;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantPose;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class ShadowPea extends AbstractPeashooter implements IConcealMint, IHidablePlant {
    private static final EntityDataAccessor<Boolean> SHOW_SHADOW = SynchedEntityData.defineId(ShadowPea.class, EntityDataSerializers.BOOLEAN);

    public ShadowPea(EntityType<? extends ShadowPea> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HideGoal<>(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SHOW_SHADOW, true);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("ShowShadow", isShadowVisible());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setShadowVisibility(tag.getBoolean("ShowShadow"));
    }

    public boolean isShadowVisible() { return entityData.get(SHOW_SHADOW); }
    public void setShadowVisibility(boolean visibility) { entityData.set(SHOW_SHADOW, visibility); }

    @Override
    public PlantProperties plantProperties() {
        return super.plantProperties()
                .setWithConfig(plantPropertiesConfig().shadowPea)
                ;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide()) {
            if (tickCount % 20 == 0) checkForMoonFlower(this);
        }
    }

    @Override
    public void animationTick() {
        super.animationTick();
        boolean shadow = isShadowVisible() || hasPlantPose(PlantPose.SPAWN);
        actionAnim2.animateWhen(shadow, tickCount);
        actionAnim3.animateWhen(!shadow, tickCount);
    }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        float f = isShadowVisible() ? 1 : -1;
        setBrightness(Mth.clamp(getBrightness() + (f / 5), 0, 1));
    }

    @Override public ConcealMintPowered getConcealMint() { return ConcealMintPowered.instance(this); }

    @Override public PlantHiding getHidingCap() { return PlantHiding.instance(this); }
}
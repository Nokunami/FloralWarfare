package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.plantTypes.IHaveDegradationStages;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DistractEnemyGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantFollowOwnerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSitGoal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.living.plants.PlantAttributeValues;
import org.jetbrains.annotations.NotNull;

public class AbstractWallPlant extends BasePlant implements IHaveDegradationStages {
    private static final EntityDataAccessor<Integer> DEGRADATION_STAGE = SynchedEntityData.defineId(AbstractWallPlant.class, EntityDataSerializers.INT);

    public AbstractWallPlant(EntityType<? extends AbstractWallPlant> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100)
                ;
    }

    @Override
    protected void registerGoals() {
//        if (isPlantAlive()) {
//            if (!isSleeping()) {
//                goalSelector.addGoal(1, new FloatGoal(this));
//            }
//            targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal<>(this, true));
//        }
////        goalSelector.addGoal(0, new PlantSleepGoal(this, false));
//        goalSelector.addGoal(1, new PlantSitGoal(this));
////        goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 4, 3, false));
//        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
////        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        super.registerGoals();
        targetingGoals();
        personalityGoals();
        wallGoals();
    }

    public void wallGoals() {
        goalSelector.addGoal(0, new DistractEnemyGoal(this));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DEGRADATION_STAGE, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Degradation", getDegradationStage());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setDegradationStage(tag.getInt("Degradation"));
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        if (tamed) {
            getAttribute(Attributes.MAX_HEALTH).setBaseValue(PlantAttributeValues.reinforceMintTamedHealth);
            setHealth((float) PlantAttributeValues.reinforceMintTamedHealth);
        } else this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(PlantAttributeValues.reinforceMintHealth);
    }

    @Override
    public boolean isAbleToMove() { return false; }

    @Override
    public int getDegradationStage() {
        return entityData.get(DEGRADATION_STAGE);
    }

    @Override
    public void setDegradationStage(int degradationStage) {
        entityData.set(DEGRADATION_STAGE, degradationStage);
    }
}

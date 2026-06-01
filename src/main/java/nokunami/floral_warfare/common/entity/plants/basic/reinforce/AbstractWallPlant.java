package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import com.google.common.collect.ImmutableList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IHaveDegradationStages;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DistractEnemyGoal;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static nokunami.floral_warfare.common.entity.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.reinforceMintHealth;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.reinforceMintTamedHealth;

public abstract class AbstractWallPlant extends BasePlant implements IHaveDegradationStages {
    private static final EntityDataAccessor<Integer> DEGRADATION_STAGE = SynchedEntityData.defineId(AbstractWallPlant.class, EntityDataSerializers.INT);

    public AbstractWallPlant(EntityType<? extends AbstractWallPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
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
//        targetingGoals();
//        personalityGoals();
        wallGoals();
    }

    public void wallGoals() { goalSelector.addGoal(0, new DistractEnemyGoal(this)); }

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
        tamedHealthStat(this, reinforceMintHealth, reinforceMintTamedHealth);
    }

//    @Override public boolean isAbleToMove() { return false; }

    @Override public int getDegradationStage() { return entityData.get(DEGRADATION_STAGE); }
    @Override public void setDegradationStage(int degradationStage) { entityData.set(DEGRADATION_STAGE, degradationStage); }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties().canMove(false);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
//        degradationStage(source, amount);
        return super.hurt(source, amount);
    }

//    @Override
//    public float getHealth() {
//        degradationStage();
//        return super.getHealth();
//    }

    public void degradationStage(DamageSource source, float amount) {
    }

    public Crackiness getCrackiness() { return Crackiness.byFraction(getHealth() / getMaxHealth()); }

    public enum Crackiness {
        NONE(1.0F),
        DAMAGED(0.6F),
        CRACKED(0.3F);

        private static final List<Crackiness> BY_DAMAGE = Stream.of(values()).sorted(Comparator.comparingDouble(
                crackiness -> crackiness.fraction)).collect(ImmutableList.toImmutableList());
        private final float fraction;

        Crackiness(float fraction) {
            this.fraction = fraction;
        }

        public static Crackiness byFraction(float pFraction) {
            for(Crackiness crackiness : BY_DAMAGE) {
                if (pFraction < crackiness.fraction) {
                    return crackiness;
                }
            }

            return NONE;
        }
    }
}
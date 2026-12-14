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
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.plantTypes.IHaveDegradationStages;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DistractEnemyGoal;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.reinforceMintTamedHealth;

public abstract class AbstractWallPlant extends BasePlant implements IHaveDegradationStages {
    private static final EntityDataAccessor<Integer> DEGRADATION_STAGE = SynchedEntityData.defineId(AbstractWallPlant.class, EntityDataSerializers.INT);

    public AbstractWallPlant(EntityType<? extends AbstractWallPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 100)
                ;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        wallGoals();
    }

    public void wallGoals() { goalSelector.addGoal(0, new DistractEnemyGoal(this)); }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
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
        tamedHealthStat(this, reinforceMintTamedHealth);
    }

//    @Override public boolean isAbleToMove() { return false; }

    @Override public int getDegradationStage() { return entityData.get(DEGRADATION_STAGE); }
    @Override public void setDegradationStage(int degradationStage) { entityData.set(DEGRADATION_STAGE, degradationStage); }

//    @Override
//    public PlantInfo plantProperties() {
//        return new PlantInfo().canMove(false);
//    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        var flag = super.hurt(source, amount);
        degradationStage(flag, source, amount);
        return flag;
    }

//    @Override
//    public float getHealth() {
//        degradationStage();
//        return super.getHealth();
//    }

    public void degradationStage(boolean hurt, DamageSource source, float amount) {
    }

//    public Crackiness getCrackiness() { return Crackiness.byFraction(getHealth() / getMaxHealth()); }
    public Crackiness getCrackiness() {
        float fraction = getHealth() / getMaxHealth();
        for (Crackiness crackiness : Crackiness.BY_DAMAGE)
            if (fraction < crackiness.fraction) return crackiness;

        return Crackiness.NONE;
    }

    public enum Crackiness {
        NONE(1.0F),
        DAMAGED(0.6F),
        CRACKED(0.3F);

        private static final List<Crackiness> BY_DAMAGE = Stream.of(values()).sorted(Comparator.comparingDouble(
                crackiness -> crackiness.fraction)).collect(ImmutableList.toImmutableList());
        private final float fraction;

        Crackiness(float fraction) { this.fraction = fraction; }

        public static Crackiness byFraction(float pFraction) {
            for(Crackiness crackiness : BY_DAMAGE) {
                if (pFraction < crackiness.fraction) {
                    return crackiness;
                }
            }

            return NONE;
        }
//        public static IronGolem.Crackiness byFraction(float pFraction) {
//            for(IronGolem.Crackiness irongolem$crackiness : BY_DAMAGE) {
//                if (pFraction < irongolem$crackiness.fraction) {
//                    return irongolem$crackiness;
//                }
//            }
//
//            return NONE;
//        }
    }

    // copied form crops and corpses WallNut
    public static class WallLookControl extends LookControl {

        public WallLookControl(Mob mob) { super(mob); }

        @Override
        public void tick() {
            if (resetXRotOnTick()) mob.setXRot(0);

            if (lookAtCooldown > 0) {
                lookAtCooldown--;
                getYRotD().ifPresent(f -> mob.yHeadRot = rotateTowards(mob.yHeadRot, f, yMaxRotSpeed));
                getXRotD().ifPresent(f -> mob.setXRot(rotateTowards(mob.getXRot(), f, xMaxRotAngle)));
            }
        }

        @Override protected boolean resetXRotOnTick() { return false; }
    }
}
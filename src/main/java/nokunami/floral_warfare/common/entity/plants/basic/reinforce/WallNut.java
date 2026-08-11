package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class WallNut extends AbstractWallPlant {
    private static final EntityDataAccessor<Boolean> IS_BEING_PUSHED = SynchedEntityData.defineId(WallNut.class, EntityDataSerializers.BOOLEAN);

    public WallNut(EntityType<? extends AbstractWallPlant> type, Level level) {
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

//    @Override public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        return isBaby() ? EntityDimensions.scalable(0.5F, 0.625F) : super.getDimensions(pose);
//    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new BodyRotationControl(this) {
            @Override
            public void clientTick() { }
        };
    }

    @Override protected void registerGoals() { super.registerGoals(); }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(IS_BEING_PUSHED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsBeingPushed", isBeingPushed());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setBeingPushed(tag.getBoolean("IsBeingPushed"));
    }

    public boolean isBeingPushed() { return entityData.get(IS_BEING_PUSHED); }
    public void setBeingPushed(boolean push) { entityData.set(IS_BEING_PUSHED, push); }

    @Override
    public void push(@NotNull Entity entity) {
        super.push(entity);
        setBeingPushed(true);
    }

    @Override
    public boolean isPushable() {
        setBeingPushed(true);
        return super.isPushable();
    }

    @Override
    public void baseTick() {
        // copied form crops and corpses WallNut
        if (firstTick) {
            setYRot(Math.round(getYRot()/90) * 90);
            setYHeadRot(Math.round(getYRot()/90) * 90);
            setYBodyRot(Math.round(getYRot()/90) * 90);
        }
        setBeingPushed(false);
        super.baseTick();
    }

//    @Override
//    public void syncedActions() {
//        ModParticleUtil.particleSpawner(level(), position(), FWParticles.NUT_CHIP.get(), this, UniformInt.of(2, 4));
//    }

    @Override
    public void degradationStage(DamageSource source, float amount) {
        Crackiness irongolem$crackiness = getCrackiness();
        boolean flag = hurt(source, amount);
        if (flag && getCrackiness() != irongolem$crackiness) {
//            FWParticleUtil.particleSpawner(level(), position(), FWParticles.NUT_CHIP.get(), this, UniformInt.of(2, 4));
            particleUtil(level(), FWParticles.NUT_CHIP.get(), position()).spread(false, this, UniformInt.of(2, 4));
            playSound(SoundEvents.IRON_GOLEM_DAMAGE, 1.0F, 1.0F);
        }
    }


//    // Copied from Crops and Corpses WallNut
//    @Override
//    public void setHealth(float health) {
//        super.setHealth(health);
////        if (getHealth() / getMaxHealth() < 0.25) {
////            setDegradationStage(2);
////        } else if (getHealth() / getMaxHealth() < 0.50) {
////            setDegradationStage(1);
////        } else if (getHealth() / getMaxHealth() < 0.75) {
////            setDegradationStage(0);
////        }
//        setDegradationStage(getCrackiness().ordinal());
//    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 20 && !isRemoved()) {
            broadcastSyncedActionsEvent();
            if (!level().isClientSide) {
                level().broadcastEntityEvent(this, (byte)60);
                remove(Entity.RemovalReason.KILLED);
            }
        }
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
//                .packet(PlantSunCost.wallNut, PacketCooldown.wallNut)
                .setWithConfig(plantInfoConfig().wallNut)
                .babyBb(EntityDimensions.scalable(0.5F, 0.625F))
                ;
    }
}

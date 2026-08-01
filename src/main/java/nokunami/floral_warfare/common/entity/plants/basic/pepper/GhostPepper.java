package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantFollowOwnerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSleepGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.entity.plants.PlantRandomLookAroundGoal;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FWConfig.plantPropertiesConfig;

public class GhostPepper extends AbstractExplodingPlant {
    protected static final EntityDataAccessor<Integer> LIFETIME = SynchedEntityData.defineId(GhostPepper.class, EntityDataSerializers.INT);

    public GhostPepper(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        moveControl = new FlyingMoveControl(this, 20, true);
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (isBaby()) return EntityDimensions.scalable(0.5F, 0.9F);
        return super.getDimensions(pose);
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.65F;
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        FlyingPathNavigation flyingpathnavigation = new FlyingPathNavigation(this, level);
        flyingpathnavigation.setCanOpenDoors(false);
        flyingpathnavigation.setCanFloat(true);
        flyingpathnavigation.setCanPassDoors(true);
        return flyingpathnavigation;
    }

    @Override
    public void travel(@NotNull Vec3 travelVector) {
        if (isControlledByLocalInstance()) {
            if (isInWater()) {
                moveRelative(0.02F, travelVector);
                move(MoverType.SELF, getDeltaMovement());
                setDeltaMovement(getDeltaMovement().scale(0.8F));
            } else if (isInLava()) {
                moveRelative(0.02F, travelVector);
                move(MoverType.SELF, getDeltaMovement());
                setDeltaMovement(getDeltaMovement().scale(0.5D));
            } else {
                moveRelative(getSpeed(), travelVector);
                move(MoverType.SELF, getDeltaMovement());
//                setDeltaMovement(getDeltaMovement().scale(0.91F));
                setDeltaMovement(getDeltaMovement().scale(0.9F));
            }
        }
        calculateEntityAnimation(false);
    }

    @Override
    protected boolean isFlapping() {
        return !onGround();
    }

    @Override
    protected void registerGoals() {
        if (isPlantAlive()) {
            if (!isPlantSleeping()) {
                goalSelector.addGoal(1, new FloatGoal(this));
            }
        }
        goalSelector.addGoal(0, new PlantSleepGoal<>(this, false));
//        goalSelector.addGoal(1, new FollowOwnerVehicleGoal(this));
        goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 4, 3));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        personalityGoals();
        explodeGoals();
    }

    @Override
    protected void checkFallDamage(double pY, boolean pOnGround, @NotNull BlockState state, @NotNull BlockPos pos) { }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.FLYING_SPEED, 0.25)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(LIFETIME, 201);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HauntTimeLeft", getLifetime());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setLifetime(tag.getInt("HauntTimeLeft"));
    }

    public int getLifetime() { return entityData.get(LIFETIME); }
    public void setLifetime(int time) { entityData.set(LIFETIME, time); }

    @Override public boolean canBeAffected(@NotNull MobEffectInstance instance) { return false; }
    @Override public boolean attackable() { return false; }
    @Override public boolean canBeSeenAsEnemy() { return false; }
    @Override public boolean isInvulnerable() { return true; }
    @Override public boolean isInvulnerableTo(@NotNull DamageSource source) { return true; }

    @Override
    public void tick() {
        super.tick();
        if (getLifetime() < 200) {
            setLifetime(getLifetime() - 1);
            setPrimed(true);
        }
        if (getLifetime() <= 0) tickDeath();
    }

    @Override
    public void die(@NotNull DamageSource source) {
        explode(45);
        super.die(source);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
//                .packet(PlantSunCost.ghostPepper, PacketCooldown.ghostPepper)
//                .canMove(true, false)
                .setWithConfig(plantPropertiesConfig().ghostPepper)
                ;
    }

    @Override
    protected void tickDeath() {
        super.tickDeath();
    }

    @Override
    public void fuseSound() {

    }
}
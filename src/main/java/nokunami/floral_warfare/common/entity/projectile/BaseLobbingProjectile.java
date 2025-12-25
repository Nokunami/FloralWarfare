package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class BaseLobbingProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<BlockPos> TARGET_POS = SynchedEntityData.defineId(BaseLobbingProjectile.class, EntityDataSerializers.BLOCK_POS);
    private boolean isSplash = false;
    private double splashDamage = 1;
    private double splashRadius = 1;
    private double friction = 0.05;
    private double weight = 0.005;

    public BaseLobbingProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected BaseLobbingProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public BaseLobbingProjectile(EntityType<? extends Projectile> type, LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), level);
        this.setOwner(shooter);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(TARGET_POS, BlockPos.ZERO);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TargetPosX", getTargetPos().getX());
        tag.putInt("TargetPosY", getTargetPos().getY());
        tag.putInt("TargetPosZ", getTargetPos().getZ());
        tag.putBoolean("SplashProjectile", isSplash());
        tag.putDouble("SplashDamage", getSplashDamage());
        tag.putDouble("SplashRadius", getSplashRadius());
        tag.putDouble("Friction", getFriction());
        tag.putDouble("Weight", getWeight());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        int tX = tag.getInt("TargetPosX");
        int tY = tag.getInt("TargetPosY");
        int tZ = tag.getInt("TargetPosZ");
        setTargetPos(new BlockPos(tX, tY, tZ));
        shouldSplash(tag.getBoolean("SplashProjectile"));
        setSplashDamage(tag.getDouble("SplashDamage"));
        setSplashRadius(tag.getDouble("SplashRadius"));
        setFriction(tag.getDouble("Friction"));
        setWeight(tag.getDouble("Weight"));
    }

    protected float getEyeHeight(@NotNull Pose pPose, @NotNull EntityDimensions pSize) {
        return 0.13F;
    }

    public void lobProjectile(Entity shooter, float velocity, double damage, double distToShooter) {
        setBaseDamage(damage);
        Vec3 eyePos = shooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(1));
        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = 0;
        double range = 1;

        if (shooter instanceof BasePlant plant) {
            double f = plant.getAttributeValue(Attributes.FOLLOW_RANGE);
            range = (f / 2);
            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(1)) {
                scale = -0.5;
                setBlockCollision(false);
            }
//            range *= getWeight();
        }

        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));
//        float pX = shooter.getViewXRot(shooter.tickCount);
//        float pX = (float) (shooter.getViewXRot(shooter.tickCount) - (range));
        float pX = (float) (shooter.getViewXRot(shooter.tickCount) - (distToShooter));
//        pX = (float) (-85 + (distToShooter * 2));

//        pX = Mth.clamp(pX, -85, 0);
        float pY = shooter.getViewYRot(shooter.tickCount);
        float pZ = 0;

        float vX = -Mth.sin(pY * ((float) Math.PI / 180)) * Mth.cos(pX * ((float) Math.PI / 180));
        float vY = -Mth.sin((pX + pZ) * ((float)Math.PI / 180));
        float vZ = Mth.cos(pY * ((float) Math.PI / 180)) * Mth.cos(pX * ((float) Math.PI / 180));
        shoot(vX, vY, vZ, (float) Math.max(velocity * (distToShooter / range), 0.5), 0);
        Vec3 vec3 = shooter.getDeltaMovement();
        setDeltaMovement(getDeltaMovement().add(vec3.x, 0, vec3.z));
        setPos(pos.x(), pos.add(0, 0.5, 0).y(), pos.z());
        setXRot(pX);
        setYRot(pY);
    }

    public void setup(int i) {
    }

    public BlockPos getTargetPos() { return entityData.get(TARGET_POS); }
    public void setTargetPos(BlockPos pos) { entityData.set(TARGET_POS, pos); }

    public boolean isSplash() { return isSplash; }
    public void shouldSplash(boolean splash) { isSplash = splash; }

    public double getSplashDamage() { return splashDamage; }
    public void setSplashDamage(double damage) { splashDamage = damage; }

    public double getSplashRadius() { return splashRadius; }
    public void setSplashRadius(double radius) { this.splashRadius = radius; }

    public double getFriction() { return friction; }
    public void setFriction(double friction) { this.friction = friction; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public void tick() {
        BlockPos blockpos = blockPosition();
        BlockState blockstate = level().getBlockState(blockpos);
        if (!blockstate.isAir()) {
            VoxelShape voxelshape = blockstate.getCollisionShape(level(), blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 vec31 = position();

                for(AABB aabb : voxelshape.toAabbs()) {
                    if (aabb.move(blockpos).contains(vec31)) {
                        inGround = true;
                        break;
                    }
                }
            }
        }

        if (isInWaterOrRain() || blockstate.is(Blocks.POWDER_SNOW) || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType))) {
            clearFire();
        }

        if (inGround) {
            if (lastState != blockstate && shouldFall()) {
                startFalling();
            } else if (!level().isClientSide) {
                tickDespawn();
            }

            ++inGroundTime;
        } else {
            inGroundTime = 0;

            if (isRemoved())
                return;

            Vec3 vec3 = getDeltaMovement();
            double d5 = vec3.x;
            double d6 = vec3.y;
            double d1 = vec3.z;
//            if (isCritArrow()) {
//                for(int i = 0; i < 4; ++i) {
//                    level().addParticle(ParticleTypes.CRIT, getX() + d5 * (double)i / 4.0D, getY() + d6 * (double)i / 4.0D, getZ() + d1 * (double)i / 4.0D, -d5, -d6 + 0.2D, -d1);
//                }
//            }

            double d7 = getX() + d5;
            double d2 = getY() + d6;
            double d3 = getZ() + d1;

            float f = 0.99F;
//            float f1 = 0.05F;
            if (isInWater()) {
                for(int j = 0; j < 4; ++j) {
                    float f2 = 0.25F;
                    level().addParticle(ParticleTypes.BUBBLE, d7 - d5 * f2, d2 - d6 * f2, d3 - d1 * f2, d5, d6, d1);
                }

                f = getWaterInertia();
            }

            setDeltaMovement(vec3.scale(f));
            if (!isNoGravity() && !isNoPhysics()) {
                Vec3 vec34 = getDeltaMovement();
                Vec3 vec35 = new Vec3(0, vec34.y - (vec34.y + getWeight()), 0);
//                Vec3 vec35 = new Vec3(0, getWeight(), 0);
//                setDeltaMovement(vec34.x, vec34.y - getWeight(), vec34.z);
                setDeltaMovement(vec34.scale(1).add(vec35.normalize().scale(0.05)));
            }

            setPos(d7, d2, d3);
//            setPos(position().add(getDeltaMovement()));
            checkInsideBlocks();
        }

        super.tick();
    }

    protected float getWaterInertia() {
        return 0.85F;
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(level(), this, startVec, endVec, getBoundingBox().expandTowards(getDeltaMovement()).inflate(1), this::canHitEntity);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        if (!getHitTrigger()) {
//            setBaseDamage(4);
            Entity entity = result.getEntity();
            if (isSplash()) {
                List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(getSplashRadius()), c -> MobUtil.canHitTarget(this, c));
                for (Mob mob : list)
                    if (mob != entity)
                        MobUtil.customHurt(mob, getDamageSource(), (float) getSplashDamage());
            }
            MobUtil.customHurt(entity, getDamageSource(), (float) getBaseDamage());
            super.onHitEntity(result);
        }
    }
}
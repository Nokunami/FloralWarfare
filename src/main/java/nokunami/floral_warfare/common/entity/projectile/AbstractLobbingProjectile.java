package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.entity.MobUtil;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class AbstractLobbingProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Float> TARGET_POS_X = SynchedEntityData.defineId(AbstractLobbingProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TARGET_POS_Y = SynchedEntityData.defineId(AbstractLobbingProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TARGET_POS_Z = SynchedEntityData.defineId(AbstractLobbingProjectile.class, EntityDataSerializers.FLOAT);
    private boolean isSplash = false;
    private double splashDamage = 1;
    private double splashRadius = 1;
    private double friction = 0.05;
    private double weight = 0.005;

    public AbstractLobbingProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected AbstractLobbingProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public AbstractLobbingProjectile(EntityType<? extends Projectile> type, LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), level);
        this.setOwner(shooter);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(TARGET_POS_X, 0F);
        entityData.define(TARGET_POS_Y, 0F);
        entityData.define(TARGET_POS_Z, 0F);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putFloat("TargetPosX", (float) getTargetPos().x());
        tag.putFloat("TargetPosY", (float) getTargetPos().y());
        tag.putFloat("TargetPosZ", (float) getTargetPos().z());
        tag.putBoolean("SplashProjectile", isSplash());
        tag.putDouble("SplashDamage", getSplashDamage());
        tag.putDouble("SplashRadius", getSplashRadius());
        tag.putDouble("Friction", getFriction());
        tag.putDouble("Weight", getWeight());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        float tX = tag.getFloat("TargetPosX");
        float tY = tag.getFloat("TargetPosY");
        float tZ = tag.getFloat("TargetPosZ");
        setTargetPos(new Vec3(tX, tY, tZ));
        shouldSplash(tag.getBoolean("SplashProjectile"));
        setSplashDamage(tag.getDouble("SplashDamage"));
        setSplashRadius(tag.getDouble("SplashRadius"));
        setFriction(tag.getDouble("Friction"));
        setWeight(tag.getDouble("Weight"));
    }

    protected float getEyeHeight(@NotNull Pose pPose, @NotNull EntityDimensions pSize) {
        return 0.13F;
    }

//    public void lobProjectile(Entity shooter, float velocity, double damage, double distToShooter) {
//        setBaseDamage(damage);
//        Vec3 eyePos = shooter.getEyePosition();
//        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(1));
//        Vec3 offsetToTarget = target.subtract(eyePos);
//
//        double scale = 0;
//        double range = 1;
//        double height = 0;
//
//        if (shooter instanceof BasePlant plant) {
//            double f = plant.getFollowRange();
//            range = distToShooter / (f / 2);
//            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(2)) {
//                scale = -1;
//                setBlockCollision(false);
//            }
//            if (plant.getTarget() != null) {
//                LivingEntity entity = plant.getTarget();
//                setTargetPos(new Vec3(
//                        entity.getX() + entity.getDeltaMovement().x,
//                        entity.getY() + entity.getDeltaMovement().y,
//                        entity.getZ() + entity.getDeltaMovement().z
//                ));
//                double tY = entity.getY() + entity.getDeltaMovement().y;
//                height = tY - shooter.getY();
//            }
//        }
//        velocity = (float) Mth.clamp(velocity * range, 1, 10);
//
//        Vec3 pos = eyePos.add(offsetToTarget.normalize().multiply(scale, 0, scale));
//
//        float pX = shooter.getViewXRot(shooter.tickCount);
//        pX = (float) MinecraftPhysics.findAngle(distToShooter, height, velocity, getWeight(), 0);
////        pX = Mth.clamp(pX, -90, 90);
//        float pX1 = shooter.getViewXRot(shooter.tickCount);
//        float pY = shooter.getViewYRot(shooter.tickCount);
//        float pZ = 0;
//        float f = -Mth.sin(pY * ((float) Math.PI / 180)) * Mth.cos(pX * ((float) Math.PI / 180));
//        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180));
//        float f2 = Mth.cos(pY * ((float) Math.PI / 180)) * Mth.cos(pX * ((float) Math.PI / 180));
////        shoot(f, f1, f2, velocity, 0);
//        var v = MinecraftPhysics.test(shooter.getEyePosition(), target);
//        shoot(v.x, v.y, v.z, 1, 0);
//
//        setPos(pos.x(), pos.add(0, 0.75, 0).y(), pos.z());
//        setXRot(pX);
//        setYRot(pY);
//    }

//    public void lobProjectile(Entity shooter, float velocity, double damage, double distToShooter) {
//        setBaseDamage(damage);
//        LivingEntity enemy;
//        if (shooter instanceof Mob entity && entity.getTarget() != null) {
//            enemy = entity.getTarget();
//            // Aim a full-power arrow from a mob's eye at a player
//            Vec3 eye = TrajectoryUtil.getEyePosition(shooter);
//            Vec3 targetPos = enemy.position().add(0, enemy.getBbHeight() / 2, 0);
//            Vec3 vel = TrajectoryUtil.aimArrow(eye, targetPos, 1.0f);
//
//            setPos(eye.x, eye.y, eye.z);
//            setDeltaMovement(vel);
//        }
//    }

    protected double launchAngle(double distance, double velocity, double height) {
        double initialAngle = -90;
        double weight = -getWeight();

        return initialAngle + distance + velocity + weight;
    }

    public void setup(int i) {
    }

    public Vec3 getTargetPos() { return new Vec3(entityData.get(TARGET_POS_X), entityData.get(TARGET_POS_Y), entityData.get(TARGET_POS_Z)); }
    public void setTargetPos(Vec3 pos) {
        entityData.set(TARGET_POS_X, (float) pos.x);
        entityData.set(TARGET_POS_Y, (float) pos.y);
        entityData.set(TARGET_POS_Z, (float) pos.z);
    }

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
                Vec3 vec4 = new Vec3(0, -getWeight(), 0);
                setDeltaMovement(getDeltaMovement().add(vec4.normalize().scale(0.05)));
            }
//            else setPos(d7, d2, d3);
//            setPos(d7, d2, d3);
            setPos(position().add(getDeltaMovement()));
            checkInsideBlocks();
        }

        super.tick();
    }

    protected float getWaterInertia() { return 0.85F; }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(level(), this, startVec.add(getBoundingBox().deflate(0.25).getCenter()), endVec, getBoundingBox().inflate(0.75).expandTowards(getDeltaMovement()).inflate(1), this::canHitEntity);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        if (!getHitTrigger()) {
            double damage = getBaseDamage();
            Entity entity = result.getEntity();
            if (isSplash()) {
                List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(getSplashRadius()), c -> MobUtil.canHitTarget(this, c));
                for (Mob mob : list)
                    if (mob != entity) {
                        MobUtil.customHurt(mob, getDamageSource(), (float) getSplashDamage());
                    }
            }
            super.onHitEntity(result);
//            MobUtil.customHurt(entity, getDamageSource(), (float) damage);
        }
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        if (!getHitTrigger()) {
            super.onHitBlock(result);
            if (isSplash()) {
                List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(getSplashRadius()), c -> MobUtil.canHitTarget(this, c));
                for (Mob mob : list) MobUtil.customHurt(mob, getDamageSource(), (float) getSplashDamage());
            }
        }
    }
}
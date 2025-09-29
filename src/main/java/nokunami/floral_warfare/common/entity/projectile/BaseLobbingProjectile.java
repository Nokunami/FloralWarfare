package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class BaseLobbingProjectile extends BasePlantProjectile {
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

    protected float getEyeHeight(@NotNull Pose pPose, @NotNull EntityDimensions pSize) {
        return 0.13F;
    }

    public void lobProjectile(Entity shooter, float velocity, double damage, double distanceToShooter) {
        if (distanceToShooter < 4) distanceToShooter = 1;
        this.setBaseDamage(damage);
        Vec3 eyePos = shooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(shooter.getViewXRot(shooter.tickCount), shooter.getViewYRot(shooter.tickCount)).scale(1));
        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = -0.25;
        float speed = 1;

        if (shooter instanceof AbstractPlant plant) {
            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) > Mth.square(3))
                speed += Math.min(plant.distanceTo(plant.getTarget()) / 8, 1);

            if (plant.getTarget() != null && plant.distanceToSqr(plant.getTarget()) < Mth.square(1)) {
                scale = -0.5;
                speed = 0.9F;
                this.setBlockCollision(false);
            }
        }

        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));
        float pX = shooter.getViewXRot(shooter.tickCount);
//        float pX = (float) (-20 - Mth.square((float) (0.15F * distanceToShooter)));
        float pY = shooter.getViewYRot(shooter.tickCount);
//        float pY = 60;
        float pZ = -Mth.wrapDegrees((float) (0.25F * distanceToShooter));

        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        this.shoot(f, f1, f2, velocity, 1);
        Vec3 vec3 = shooter.getDeltaMovement();
        this.setDeltaMovement(this.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        this.setPos(pos.x(), pos.add(0, 1, 0).y(), pos.z());
        this.setXRot(pX);
        this.setYRot(pY);
    }

    public boolean isSplash() {
        return isSplash;
    }

    public void shouldSplash(boolean splash) {
        this.isSplash = splash;
    }

    public double getSplashDamage() {
        return splashDamage;
    }

    public void setSplashDamage(double damage) {
        this.splashDamage = damage;
    }

    public double getSplashRadius() {
        return splashRadius;
    }

    public void setSplashRadius(double splashRadius) {
        this.splashRadius = splashRadius;
    }

    public double getFriction() {
        return friction;
    }

    public void setFriction(double friction) {
        this.friction = friction;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void tick() {
        BlockPos blockpos = this.blockPosition();
        BlockState blockstate = this.level().getBlockState(blockpos);
        if (!blockstate.isAir()) {
            VoxelShape voxelshape = blockstate.getCollisionShape(this.level(), blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 vec31 = this.position();

                for(AABB aabb : voxelshape.toAabbs()) {
                    if (aabb.move(blockpos).contains(vec31)) {
                        this.inGround = true;
                        break;
                    }
                }
            }
        }

        if (this.isInWaterOrRain() || blockstate.is(Blocks.POWDER_SNOW) || this.isInFluidType((fluidType, height) -> this.canFluidExtinguish(fluidType))) {
            this.clearFire();
        }

        if (this.inGround) {
            if (this.lastState != blockstate && this.shouldFall()) {
                this.startFalling();
            } else if (!this.level().isClientSide) {
                this.tickDespawn();
            }

            ++this.inGroundTime;
        } else {
            this.inGroundTime = 0;

            if (this.isRemoved())
                return;

            Vec3 vec3 = this.getDeltaMovement();
            double d5 = vec3.x;
            double d6 = vec3.y;
            double d1 = vec3.z;
//            if (this.isCritArrow()) {
//                for(int i = 0; i < 4; ++i) {
//                    this.level().addParticle(ParticleTypes.CRIT, this.getX() + d5 * (double)i / 4.0D, this.getY() + d6 * (double)i / 4.0D, this.getZ() + d1 * (double)i / 4.0D, -d5, -d6 + 0.2D, -d1);
//                }
//            }

            double d7 = this.getX() + d5;
            double d2 = this.getY() + d6;
            double d3 = this.getZ() + d1;

            float f = 0.99F;
//            float f1 = 0.05F;
            if (this.isInWater()) {
                for(int j = 0; j < 4; ++j) {
                    float f2 = 0.25F;
                    this.level().addParticle(ParticleTypes.BUBBLE, d7 - d5 * f2, d2 - d6 * f2, d3 - d1 * f2, d5, d6, d1);
                }

                f = this.getWaterInertia();
            }

            this.setDeltaMovement(vec3.scale(f));
            if (!this.isNoGravity() && !isNoPhysics()) {
                Vec3 vec34 = this.getDeltaMovement();
                this.setDeltaMovement(vec34.x, vec34.y - this.getWeight(), vec34.z);
            }

            this.setPos(d7, d2, d3);
            this.checkInsideBlocks();
        }

        super.tick();
    }

    protected float getWaterInertia() {
        return 0.6F;
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        Entity entity = result.getEntity();
        if (this.isSplash()) {
            List<Mob> list = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(this.getSplashRadius()), c -> MobUtil.canHitEnemy(this, c));
            for (Mob mob : list)
                if (mob != entity)
                    MobUtil.customHurt(mob, this.getDamageSource(), (float) this.getSplashDamage());
        }
        MobUtil.customHurt(entity, this.getDamageSource(), (float) this.getSplashDamage());
        super.onHitEntity(result);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("SplashProjectile", this.isSplash());
        tag.putDouble("SplashDamage", this.getSplashDamage());
        tag.putDouble("SplashRadius", this.getSplashRadius());
        tag.putDouble("Friction", this.getFriction());
        tag.putDouble("Weight", this.getWeight());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.shouldSplash(tag.getBoolean("SplashProjectile"));
        this.setSplashDamage(tag.getDouble("SplashDamage"));
        this.setSplashRadius(tag.getDouble("SplashRadius"));
        this.setFriction(tag.getDouble("Friction"));
        this.setWeight(tag.getDouble("Weight"));
    }
}
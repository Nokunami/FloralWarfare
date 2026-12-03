package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cactus;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cattail;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class NeedleProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Boolean> HOMING = SynchedEntityData.defineId(NeedleProjectile.class, EntityDataSerializers.BOOLEAN);

    public NeedleProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

//    public static NeedleProjectile instance(LivingEntity shooter, Level level) {
//        NeedleProjectile projectile = new NeedleProjectile(FWEntityTypes.Projectiles.NEEDLE.get(), level);
//        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
//        projectile.setOwner(shooter);
//        return projectile;
//    }

//    public void shootStinger(BasePlant pShooter, boolean homing, float velocity, double damage, double yOffset) {
//        setBaseDamage(damage);
////        setup(homing);
//        shootStraightProjectile(pShooter, velocity, yOffset);
//    }

    public static void defaultNeedle(AbstractPlant plant, Level level, double damage) {
        var needle = new NeedleProjectile(FWEntityTypes.Projectiles.NEEDLE.get(), level);
        needle.setup(plant, damage, plant.getEyePosition());
        needle.shootStraightProjectile(plant, 1, 0);
        needle.addProjectileToLevel();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(HOMING, false);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Homing", isHoming());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setHoming(tag.getBoolean("Homing"));
    }

    public boolean isHoming() { return entityData.get(HOMING); }
    public void setHoming(boolean type) { entityData.set(HOMING, type); }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        if (owner instanceof Cattail) setHoming(true);
        if (owner instanceof Cactus) setPierceLevel(2);
        setNoGravity(true);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDamageType(FWDamageTypes.PLANT_PIERCE)
                ;
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = getDeltaMovement();
        if (isHoming()) {
            if (xRotO == 0.0F && yRotO == 0.0F) {
                double d0 = vec3.horizontalDistance();
                setYRot((float) (Mth.atan2(vec3.x, vec3.z) * (double) (180F / (float) Math.PI)));
                setXRot((float) (Mth.atan2(vec3.y, d0) * (double) (180F / (float) Math.PI)));
                yRotO = getYRot();
                xRotO = getXRot();
            }

            double d5 = vec3.x;
            double d6 = vec3.y;
            double d1 = vec3.z;

            double d4 = vec3.horizontalDistance();
            if (isNoPhysics()) setYRot((float) (Mth.atan2(-d5, -d1) * (double) (180 / (float) Math.PI)));
            else setYRot((float) (Mth.atan2(d5, d1) * (double) (180 / (float) Math.PI)));

            setXRot((float) (Mth.atan2(d6, d4) * (double) (180 / (float) Math.PI)));
            setXRot(lerpRotation(xRotO, getXRot()));
            setYRot(lerpRotation(yRotO, getYRot()));
        }
        var owner = getOwner();
        if (isNoPhysics() && !isHoming() && owner != null && distanceToSqr(owner) > Mth.square(4)) setNoPhysics(false);

        if (isHoming() && owner instanceof Mob mob && mob.getTarget() != null) {
            Entity target = mob.getTarget();
            Vec3 vec3d = new Vec3(target.getX() - getX(), target.getEyeY() - getY(), target.getZ() - getZ());
            boolean close = target.distanceTo(this) < 4;
            boolean close1 = target.distanceTo(this) < 2;
//            setDeltaMovement(getDeltaMovement().scale(target.onGround() ? 0.99 : 0.9).add(vec3d.normalize().scale(target.onGround() ? 0.05 : 0.075)));
            setDeltaMovement(getDeltaMovement().scale(close1 ? 0.25 : close ? 0.85 : 0.9).add(vec3d.normalize().scale(target.onGround() ? 0.05 : 0.075)));
//            setPos(position().add(getDeltaMovement()));
        }
//        else setPos(position().add(getDeltaMovement()));
    }

    @Override protected ParticleOptions getImpactParticle() { return ParticleTypes.CRIT; }

    //    @Override
//    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
////        if (isHoming())
//            return ProjectileUtil.getEntityHitResult(level(), this, startVec.add(new Vec3(1, 1, 1)), endVec, new AABB(blockPosition()).inflate(1.5), this::canHitEntity);
////        return super.findHitEntity(startVec, endVec);
//    }
}
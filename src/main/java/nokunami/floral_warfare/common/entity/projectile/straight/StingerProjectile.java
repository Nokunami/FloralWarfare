package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import org.jetbrains.annotations.NotNull;

public class StingerProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Boolean> HOMING = SynchedEntityData.defineId(StingerProjectile.class, EntityDataSerializers.BOOLEAN);

    public StingerProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected StingerProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        setPos(pX, pY, pZ);
    }

    public StingerProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        setOwner(pShooter);
    }

    public void shootStinger(BasePlant pShooter, boolean homing, float velocity, double damage) {
        setBaseDamage(damage);
        setup(homing);
        shootStraightProjectile(pShooter, velocity, 0.25);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(HOMING, false);
    }

    public void setup(boolean type) {
        setHoming(type);
        setDamageSource(FWDamageTypes.SPEAR);
    }

    public boolean isHoming() {
        return entityData.get(HOMING);
    }

    public void setHoming(boolean type) {
        entityData.set(HOMING, type);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = getDeltaMovement();
        if (xRotO == 0.0F && yRotO == 0.0F) {
            double d0 = vec3.horizontalDistance();
            setYRot((float)(Mth.atan2(vec3.x, vec3.z) * (double)(180F / (float)Math.PI)));
            setXRot((float)(Mth.atan2(vec3.y, d0) * (double)(180F / (float)Math.PI)));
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

        if (isNoPhysics() && !isHoming() && distanceToSqr(getBackupOwner()) > Mth.square(4)) setNoPhysics(false);

        if (isHoming() && getBackupOwner() != null && getBackupOwner() instanceof Mob mob && mob.getTarget() != null) {
            Entity target = mob.getTarget();
            Vec3 vec3d = new Vec3(target.getX() - getX(), target.getEyeY() - getY(), target.getZ() - getZ());
            setDeltaMovement(getDeltaMovement().scale(target.onGround() ? 0.99 : 0.9).add(vec3d.normalize().scale(target.onGround() ? 0.05 : 0.075)));
            setPos(position().add(getDeltaMovement()));
        } else setPos(position().add(getDeltaMovement()));
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        if (isHoming())
            return ProjectileUtil.getEntityHitResult(level(), this, startVec, endVec, new AABB(blockPosition()).inflate(1.5), this::canHitEntity);
        return super.findHitEntity(startVec, endVec);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        if (!getHitTrigger()) {
            super.onHitEntity(result);
            Entity entity = result.getEntity();
            MobUtil.customHurt(entity, getDamageSource(), (float) getBaseDamage());
        }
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
}
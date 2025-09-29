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
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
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
        this.setPos(pX, pY, pZ);
    }

    public StingerProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void shootStinger(AbstractPlant pShooter, boolean homing, float velocity, double damage) {
        this.setBaseDamage(damage);
        this.setup(homing);
        this.shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(HOMING, false);
    }

    public void setup(boolean type) {
        this.setHoming(type);
        this.setDamageSource(FWDamageTypes.SPEAR);
    }

    public boolean isHoming() {
        return this.entityData.get(HOMING);
    }

    public void setHoming(boolean type) {
        this.entityData.set(HOMING, type);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = this.getDeltaMovement();
        if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
            double d0 = vec3.horizontalDistance();
            this.setYRot((float)(Mth.atan2(vec3.x, vec3.z) * (double)(180F / (float)Math.PI)));
            this.setXRot((float)(Mth.atan2(vec3.y, d0) * (double)(180F / (float)Math.PI)));
            this.yRotO = this.getYRot();
            this.xRotO = this.getXRot();
        }

        if (this.isNoPhysics() && !this.isHoming() && this.distanceToSqr(this.getBackupOwner()) > Mth.square(4)) setNoPhysics(false);

        if (this.isHoming() && this.getBackupOwner() != null && this.getBackupOwner() instanceof Mob mob && mob.getTarget() != null) {
            Entity target = mob.getTarget();
            double arcRate = 0.25;
            double dx = this.getX() - target.getX();
            double dy = this.getY() - target.getY();
            double dz = this.getZ() - target.getZ();
//                    double newX = this.getX() + dx * arcRate;
//                    double newY = this.getY() + dy * arcRate;
//                    double newZ = this.getZ() + dz * arcRate;
            double newX = vec3.x + dx * arcRate;
            double newY = vec3.y + dy * arcRate;
            double newZ = vec3.z + dz * arcRate;
//                    if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
//                        double d0 = vec3.horizontalDistance();
//                        this.setYRot((float)(Mth.atan2(vec3.x, vec3.z) * (double)(180F / (float)Math.PI)));
//                        this.setXRot((float)(Mth.atan2(vec3.y, d0) * (double)(180F / (float)Math.PI)));
//                        this.yRotO = this.getYRot();
//                        this.xRotO = this.getXRot();
//                    }
//                    this.setXRot(lerpRotation(this.xRotO, this.getXRot()));
//                    this.setYRot(lerpRotation(this.yRotO, this.getYRot()));

//                    if (this.distanceTo(target) > 3) {
//                        shoot((float) this.getX(), (float) this.getY(), (float) this.getZ(), 0.1F, 1);
//                        setPos(position().lerp(target.position().add(0, target.getBbHeight(), 0), 0.25));
//                    }
            ProjectileUtil.rotateTowardsMovement(this, 2);
            Vec3 vec3d = new Vec3(target.getX() - this.getX(), target.getEyeY() - this.getY(), target.getZ() - this.getZ());
            if (target instanceof Mob mob1 && mob1.hasLineOfSight(this)) {
            } else {
            }
            setPos(position().add(getDeltaMovement().scale(0.9)));
            if (this.distanceTo(target) > 1) {
            }
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D).add(vec3d.normalize().scale(0.0625D)));
            setPos(position().add(getDeltaMovement()));
                    /* else {
                        setDeltaMovement(vec3);

                        double d5 = vec3.x;
                        double d6 = vec3.y;
                        double d1 = vec3.z;
                        double d7 = this.getX() + d5;
                        double d2 = this.getY() + d6;
                        double d3 = this.getZ() + d1;
                        this.setPos(d7, d2, d3);
                    }*/
//                    setPos(dx, dy, dz);
//                    double d0 = 0.05D * (double)1;
//                    Vec3 vec31 = mob.getEyePosition().subtract(this.position());
//                    this.setPosRaw(this.getX(), this.getY() + vec31.y * 0.015D * (double)1, this.getZ());
//                    this.setDeltaMovement(this.getDeltaMovement().scale(0.95D).add(vec3.normalize().scale(d0)));
        } else setPos(position().add(getDeltaMovement()));
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        if (this.isHoming())
            return ProjectileUtil.getEntityHitResult(this.level(), this, startVec, endVec, new AABB(blockPosition()).inflate(1.5), this::canHitEntity);
        return super.findHitEntity(startVec, endVec);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
//        entity.hurt(this.damageSource, (float) damage);
//        entity.invulnerableTime = 0;
        MobUtil.customHurt(entity, this.getDamageSource(), (float) this.getBaseDamage());
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Homing", this.isHoming());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setHoming(tag.getBoolean("Homing"));
    }
}
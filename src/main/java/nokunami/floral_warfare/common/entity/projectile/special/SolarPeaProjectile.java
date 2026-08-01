package nokunami.floral_warfare.common.entity.projectile.special;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.FWParticleUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.SolarPea;
import nokunami.floral_warfare.common.entity.projectile.AbstractLobbingProjectile;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class SolarPeaProjectile extends AbstractLobbingProjectile {
//    private static final EntityDataAccessor<Boolean> LOBBING_MODE = SynchedEntityData.defineId(SolarPeaProjectile.class, EntityDataSerializers.BOOLEAN);

    public SolarPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static SolarPeaProjectile instance(LivingEntity pShooter, Level level) {
        SolarPeaProjectile projectile = new SolarPeaProjectile(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        projectile.setDamageSource(FWDamageTypes.ENLIGHTEN);
        return projectile;
    }

    public void shootPea(BasePlant pShooter, boolean lobbingMode, float velocity, double damage, double dist, LivingEntity target) {
        setBaseDamage(damage * (lobbingMode ? 0.85 : 1));
        setNoGravity(!lobbingMode);
        if (lobbingMode) lobProjectile(pShooter, velocity, damage, dist, target);
        else shootStraightProjectile(pShooter, velocity, -0.2);
    }

    public static void defaultPea(SolarPea plant, Level level, double damage, boolean lobbing, double dist) {
        defaultPea(plant, level, damage, lobbing, dist, plant.getTarget());
    }
    public static void defaultPea(SolarPea plant, Level level, double damage, boolean lobbing, double dist, LivingEntity target) {
        SolarPeaProjectile pea = SolarPeaProjectile.instance(plant, level);
        pea.shootPea(plant, lobbing, 1, damage, dist, target);
        pea.addProjectileToLevel();
    }

//    @Override
//    protected void defineSynchedData() {
//        super.defineSynchedData();
//        entityData.define(LOBBING_MODE, false);
//    }
//
//    @Override
//    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
//        super.addAdditionalSaveData(tag);
//        tag.putBoolean("LobbingMode", isLobbingMode());
//    }
//
//    @Override
//    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
//        super.readAdditionalSaveData(tag);
//        setLobbingMode(tag.getBoolean("LobbingMode"));
//    }
//
//    public boolean isLobbingMode() { return entityData.get(LOBBING_MODE); }
//    public void setLobbingMode(boolean lob) { entityData.set(LOBBING_MODE, lob); }

    //    @Override
//    public void tick() {
//        super.tick();
//        Vec3 vec3 = getDeltaMovement();
//        ParticleOptions trail = ParticleTypes.ELECTRIC_SPARK;
//        double f = 8;
//
//        if (tickCount >= 3)
//            level().addParticle(trail,
//                        getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f,
//                        -vec3.x / f, -vec3.y / f, -vec3.z / f);
//
//
//        if (isNoPhysics() && distanceToSqr(getBackupOwner()) > Mth.square(4)) setNoPhysics(false);
//
//        if (getBackupOwner() != null && getBackupOwner() instanceof Mob mob && mob.getTarget() != null) {
//            Entity target = mob.getTarget();
//            Vec3 vec3d = new Vec3(target.getX() - getX(), target.getEyeY() - getY(), target.getZ() - getZ());
//            setDeltaMovement(getDeltaMovement().scale(0.9).add(vec3d.normalize().scale(0.075)));
//            setPos(position().add(getDeltaMovement()));
//        } else setPos(position().add(getDeltaMovement()));
//    }

//    private ParticleOptions getParticle() { return ParticleTypes.ELECTRIC_SPARK; }

    @Override
    public void makeParticles() {
        particleUtil(level(), FWParticles.ACCUMULATE_SUN.get(), position()).addParticle();
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return ProjectileUtil.getEntityHitResult(
                level(), this,
                startVec, endVec,
                getBoundingBox().inflate(0.75).expandTowards(getDeltaMovement()).inflate(0.75),
                this::canHitEntity);
    }
}
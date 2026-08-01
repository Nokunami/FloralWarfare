package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.projectile.AbstractLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class CabbageProjectile extends AbstractLobbingProjectile {
    private static final EntityDataAccessor<Integer> CABBAGE_TYPE = SynchedEntityData.defineId(CabbageProjectile.class, EntityDataSerializers.INT);

    public CabbageProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static CabbageProjectile instance(LivingEntity pShooter, Level level) {
        CabbageProjectile projectile = new CabbageProjectile(FWEntityTypes.Projectiles.CABBAGE_PROJECTILE.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ());
        projectile.setOwner(pShooter);
        return projectile;
    }

    public void lobProjectile(Mob shooter, float velocity, int cabbageType, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        setup(cabbageType);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CABBAGE_TYPE, 0);
    }

    public void setup(int type) {
        setSplashRadius(0.25);
        setCabbageType(type);
        setDamageSource(FWDamageTypes.ARMA);
        if (type <= -1) setDamageSource(FWDamageTypes.WINTER);
        if (type >= 1) setDamageSource(FWDamageTypes.PEPPER);
        setBaseDamage(getBaseDamage() * (getCabbageType() > 0 ? getCabbageType() + 1 : 1));
    }

    public int getCabbageType() { return entityData.get(CABBAGE_TYPE); }
    public void setCabbageType(int type) { entityData.set(CABBAGE_TYPE, type); }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        int cabbageType = getCabbageType();
        if (cabbageType >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (cabbageType <= -1) f = 16;

        if ((cabbageType != 0) && tickCount >= 3)
            level().addParticle(trail,
                    getX() + vec3.x/f, getY() + vec3.y/f, getZ() + vec3.z/f,
                    -vec3.x/f, -vec3.y/f, -vec3.z/f);

        super.tick();
    }

    private ParticleOptions getParticle(boolean type) {
        boolean isCold = getCabbageType() <= -1;
        boolean isHot = getCabbageType() >= 1;
        if (type) return isCold ? FWParticles.SNOW_PEA_IMPACT.get() : isHot ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
        return isCold ? FWParticles.SNOW_PEA_BIG_SPLAT.get() : isHot ? ParticleTypes.FLAME : FWParticles.PEA_BIG_SPLAT.get();
    }

    @Override
    public void makeParticles() {
        Vec3 vec3 = getDeltaMovement();
        level().addParticle(getParticle(true), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0.0D, 0.0D, 0.0D);
        level().addParticle(getParticle(false), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0.0D, 0.0D, 0.0D);
    }

//    @Override
//    protected void onHitEntity(@NotNull EntityHitResult result) {
//        setBaseDamage(getBaseDamage() * (getCabbageType() > 0 ? getCabbageType() + 1 : 1));
//        super.onHitEntity(result);
//    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("CabbageType", getCabbageType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setCabbageType(tag.getInt("CabbageType"));
    }
}
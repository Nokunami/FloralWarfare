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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.projectile.AbstractLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class MelonProjectile extends AbstractLobbingProjectile {
    private static final EntityDataAccessor<Integer> MELON_TYPE = SynchedEntityData.defineId(MelonProjectile.class, EntityDataSerializers.INT);

    public MelonProjectile(EntityType<? extends MelonProjectile> type, Level level) { super(type, level); }

    public static MelonProjectile instance(LivingEntity shooter, Level level) {
        MelonProjectile projectile = new MelonProjectile(FWEntityTypes.Projectiles.MELON_PROJECTILE.get(), level);
        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        projectile.setOwner(shooter);
        projectile.setSplashRadius(1.5);
        return projectile;
    }

    public void lobProjectile(Mob shooter, float velocity, int melonType, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        projectileSetup(melonType);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MELON_TYPE, 0);
    }

    public void projectileSetup(int type) {
        setMelonType(getMelonType() + type);
        shouldSplash(true);
        setDamageSource(FWDamageTypes.ARMA);
        if (getMelonType() <= -1) {
            setDamageSource(FWDamageTypes.WINTER);
            setImpactSound(FWSounds.MELON_IMPACT_FREEZE);
        } else if (getMelonType() >= 1) setDamageSource(FWDamageTypes.PEPPER);
        else setImpactSound(FWSounds.MELON_IMPACT);
        setBaseDamage(getBaseDamage() * (getMelonType() > 0 ? getMelonType() + 1 : 1));
    }

    public int getMelonType() { return entityData.get(MELON_TYPE); }
    public void setMelonType(int type) { entityData.set(MELON_TYPE, type); }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        if (getMelonType() >= 1) trail = ParticleTypes.FLAME;
        double f = 16;

        if (getMelonType() < 0) {
            if (tickCount >= 3) level().addParticle(trail, getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f, 0, 0, 0);
        }

        super.tick();
    }

    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
//        return ProjectileUtil.getEntityHitResult(level(), this, startVec.add(getBoundingBox().deflate(0.5).getCenter()), endVec, getBoundingBox().expandTowards(getDeltaMovement()), this::canHitEntity);
        return super.findHitEntity(startVec, endVec);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("MelonType", getMelonType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setMelonType(tag.getInt("MelonType"));
    }
}
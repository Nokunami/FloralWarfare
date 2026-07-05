package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class PuffSporeProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(PuffSporeProjectile.class, EntityDataSerializers.INT);
//    private static final EntityDataAccessor<Float> DAMAGE = SynchedEntityData.defineId(PuffSporeProjectile.class, EntityDataSerializers.FLOAT);
    private boolean distanceBased;

    public PuffSporeProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static PuffSporeProjectile instance(BasePlant shooter, Level level, boolean distanceBased) {
        PuffSporeProjectile projectile = new PuffSporeProjectile(FWEntityTypes.Projectiles.SPORE.get(), level);
        projectile.setDistanceBased(distanceBased);
        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        projectile.setOwner(shooter);
        return projectile;
    }

    public void shootSpore(BasePlant shooter, float velocity, int sporeType, double damage, double zOffset) {
        setBaseDamage(damage);
        setupProjectile(sporeType);
        shootStraightProjectile(shooter, velocity, 0, zOffset, 3, 2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPORE_TYPE, 0);
//        entityData.define(DAMAGE, 0F);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SporeType", getSporeType());
//        tag.putFloat("BonusDamage", getBonusDamage());
        tag.putBoolean("DistanceBased", isDistanceBased());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSporeType(tag.getInt("SporeType"));
//        setBonusDamage(tag.getFloat("BonusDamage"));
        setDistanceBased(tag.getBoolean("DistanceBased"));
    }

    public int getSporeType() { return entityData.get(SPORE_TYPE); }
    public void setSporeType(int type) { entityData.set(SPORE_TYPE, type); }

//    public float getBonusDamage() { return entityData.get(DAMAGE); }
//    public void setBonusDamage(float bonus) { entityData.set(DAMAGE, bonus); }

    public boolean isDistanceBased() { return distanceBased; }
    public void setDistanceBased(boolean b) { distanceBased = b; }

    public void setupProjectile(int type) {
        setSporeType(getSporeType() + type);

        if (getSporeType() >= 1) {
            setDamageSource(FWDamageTypes.AIL);
        } else setDamageSource(FWDamageTypes.SPORE);
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE_TRAIL.get();
        double f = 2;

        if (tickCount >= 1) level().addParticle(trail, getX() + vec3.x * f, getY() + vec3.y * f, getZ() + vec3.z * f, 0, 0, 0);

        setPos(position().add(getDeltaMovement()));

        if (isDistanceBased() && getBonusDamage() < 10 && getOwner() != null) setBonusDamage(getOwner().distanceTo(this) / 2);

        super.tick();
    }

    @Override
    public void makeParticles() {
        Vec3 vec3 = getDeltaMovement().scale(0.9);
        level().addParticle(FWParticles.SPORE_IMPACT.get(), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0, 0, 0);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        setBaseDamage(getBaseDamage() + (int) getBonusDamage());
        super.onHitEntity(result);
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        if (getSporeType() >= 1) {
            target.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 200, 1, false, true));
        }
    }
}
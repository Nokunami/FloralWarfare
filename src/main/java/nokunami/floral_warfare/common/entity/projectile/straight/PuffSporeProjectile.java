package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.plants.AbstractShroom;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class PuffSporeProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(PuffSporeProjectile.class, EntityDataSerializers.INT);
    private boolean distanceBased;

    public PuffSporeProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static PuffSporeProjectile instance(AbstractPlant shooter, Level level, boolean distanceBased) {
        PuffSporeProjectile projectile = new PuffSporeProjectile(FWEntityTypes.Projectiles.SPORE.get(), level);
        projectile.setDistanceBased(distanceBased);
        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        projectile.setOwner(shooter);
        return projectile;
    }

    public static void defaultSpore(AbstractPlant plant, Level level, double damage, boolean distanceBased, double zOffset) {
        defaultSpore(plant, level, damage, plant instanceof AbstractRangedShroom shroom ? shroom.getSporeType() : 0, distanceBased, zOffset);
    }

    public static void defaultSpore(AbstractPlant plant, Level level, double damage, int type, boolean distanceBased, double zOffset) {
        PuffSporeProjectile pea = PuffSporeProjectile.instance(plant, level, distanceBased);
        pea.shootSpore(plant, 1, type, damage, zOffset);
        pea.addProjectileToLevel();
    }

    public void shootSpore(AbstractPlant shooter, float velocity, int sporeType, double damage, double zOffset) {
        setBaseDamage(damage);
        setupProjectile(sporeType);
        shootStraightProjectile(shooter, velocity, 0, zOffset, 3, 2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPORE_TYPE, 0);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SporeType", getSporeType());
        tag.putBoolean("DistanceBased", isDistanceBased());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSporeType(tag.getInt("SporeType"));
        setDistanceBased(tag.getBoolean("DistanceBased"));
    }

    public int getSporeType() { return entityData.get(SPORE_TYPE); }
    public void setSporeType(int type) { entityData.set(SPORE_TYPE, type); }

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

        if (tickCount >= 1)
//            level().addParticle(trail, getX() + vec3.x * f, getY() + vec3.y * f, getZ() + vec3.z * f, 0, 0, 0);
            particleUtil(level(), trail, new Vec3(getX() + vec3.x/f, getY() + vec3.y/f, getZ() + vec3.z/f))
                    .addParticle(-vec3.x/f, -vec3.y/f, -vec3.z/f);

        setPos(position().add(getDeltaMovement()));

        super.tick();
    }

    @Override
    public void makeParticles() {
        Vec3 vec3 = getDeltaMovement().scale(0.9);
        level().addParticle(FWParticles.SPORE_IMPACT.get(), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0, 0, 0);
    }

//    @Override
//    protected void onHitEntity(@NotNull EntityHitResult result) {
//        setBaseDamage(getBaseDamage() + (int) getBonusDamage());
//        super.onHitEntity(result);
//    }

    @Override
    protected boolean damageEntity(Entity entity) {
        if (isDistanceBased()) {
            float o = getOwner() != null ? getOwner().distanceTo(this) : 0;
            float s = getSpawnPos() != null ? (float) getSpawnPos().distanceTo(position()) : 0;
            setBonusDamage(Mth.clamp(Math.max(o, s) / 2, 0, 20));
        }
        return super.damageEntity(entity);
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        if (getSporeType() >= 1) {
            target.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 200, 1, false, true));
        }
    }
}
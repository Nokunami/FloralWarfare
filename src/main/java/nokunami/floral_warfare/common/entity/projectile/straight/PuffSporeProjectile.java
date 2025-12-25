package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class PuffSporeProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(PuffSporeProjectile.class, EntityDataSerializers.INT);

    public PuffSporeProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected PuffSporeProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        setPos(pX, pY, pZ);
    }

    public PuffSporeProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        setOwner(pShooter);
    }

    public void shootSpore(BasePlant shooter, float velocity, int sporeType, double damage, double zOffset) {
        setBaseDamage(damage);
        setupProjectile(sporeType);
        shootStraightProjectile(shooter, velocity, 0, zOffset);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPORE_TYPE, 0);
    }

    public void setupProjectile(int type) {
        setSporeType(type);

        setDamageSource(FWDamageTypes.SPORE);
        if (type >= 1) {
            setDamageSource(FWDamageTypes.AIL);
        }
    }

    public int getSporeType() {
        return entityData.get(SPORE_TYPE);
    }

    public void setSporeType(int type) {
        entityData.set(SPORE_TYPE, type);
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE_TRAIL_0.get();
//        if (getSporeType() >= 1) trail = FWParticles.SPORE_TRAIL_0.get();
        double f = 16;

        if (tickCount >= 3)
            level().addParticle(trail, getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f, 0, 0, 0);

        setPos(position().add(getDeltaMovement()));

        super.tick();
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        if (!getHitTrigger()) {
            super.onHitEntity(result);
            Entity entity = result.getEntity();
            double damage = getBaseDamage();

            if (entity instanceof LivingEntity livingEntity && getSporeType() >= 1) {
//            damage *= (getSporeType() + 1);
                livingEntity.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 200, 1, false, true));
            }
            MobUtil.customHurt(entity, getDamageSource(), (float) damage);
        }
    }
}
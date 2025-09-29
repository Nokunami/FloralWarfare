package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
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
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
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
        this.setPos(pX, pY, pZ);
    }

    public PuffSporeProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void shootSpore(AbstractPlant shooter, float velocity, int sporeType, double damage, double distanceToShooter) {
        this.setBaseDamage(damage);
        this.setupProjectile(sporeType);
        this.shootStraightProjectile(shooter, velocity, 0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SPORE_TYPE, 0);
    }

    public void setupProjectile(int type) {
        this.setSporeType(type);

        this.setDamageSource(FWDamageTypes.SPORE);
        if (type >= 1) {
            this.setDamageSource(FWDamageTypes.AIL);
        }
    }

    public int getSporeType() {
        return this.entityData.get(SPORE_TYPE);
    }

    public void setSporeType(int type) {
        this.entityData.set(SPORE_TYPE, type);
    }

    @Override
    public void tick() {
        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE_TRAIL_0.get();
        if (this.getSporeType() >= 1) trail = ParticleTypes.FLAME;
        double f = 16;

        if (this.tickCount >= 3)
            this.level().addParticle(trail, this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f, 0, 0, 0);

        setPos(position().add(getDeltaMovement()));

        super.tick();
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        double damage = this.getBaseDamage();

        if (entity instanceof LivingEntity livingEntity && this.getSporeType() >= 1) {
            damage *= (this.getSporeType() + 1);
            livingEntity.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 200, 1, false, true));
        }

//        entity.hurt(this.damageSource, (float) damage);
//        entity.invulnerableTime = 0;
        MobUtil.customHurt(entity, this.getDamageSource(), (float) damage);
    }
}
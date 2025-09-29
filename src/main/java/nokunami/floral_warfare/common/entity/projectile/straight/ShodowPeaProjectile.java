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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class ShodowPeaProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Integer> CONCEAL_MINT_POWER = SynchedEntityData.defineId(ShodowPeaProjectile.class, EntityDataSerializers.INT);

    public ShodowPeaProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected ShodowPeaProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public ShodowPeaProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void shootPea(AbstractPlant pShooter, int type, float velocity, double damage) {
        this.setBaseDamage(damage);
        this.setup(type);
        this.shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CONCEAL_MINT_POWER, 0);
    }

    public void setup(int type) {
        this.setPowerType(this.getPowerType() + type);
        this.setDamageSource(FWDamageTypes.CONCEAL);
    }

    public int getPowerType() {
        return this.entityData.get(CONCEAL_MINT_POWER);
    }

    public void setPowerType(int type) {
        this.entityData.set(CONCEAL_MINT_POWER, type);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.isNoPhysics() && this.distanceToSqr(this.getBackupOwner()) > Mth.square(4)) setNoPhysics(false);

        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        int peaType = this.getPowerType();
        double f = 8;
        if (peaType <= -1) f = 16;

        if ((peaType != 0) && this.tickCount >= 3)
            this.level().addParticle(trail,
                        this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        setPos(position().add(getDeltaMovement()));
    }

    private ParticleOptions getParticle(boolean type) {
        boolean isCold = this.getPowerType() <= -1;
        boolean isHot = this.getPowerType() >= 1;
        if (type) return isCold ? FWParticles.SNOW_PEA_IMPACT.get() : isHot ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
        return isCold ? FWParticles.SNOW_PEA_BIG_SPLAT.get() : isHot ? ParticleTypes.FLAME : FWParticles.PEA_BIG_SPLAT.get();
    }

    @Override
    public void makeParticles() {
        this.level().addParticle(getParticle(true), this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
        this.level().addParticle(getParticle(false), this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        double damage = this.getBaseDamage();
        if (this.getPowerType() >= 1) damage *= (this.getPowerType() + 1);

        if (entity instanceof LivingEntity l && l.isInvulnerableTo(this.getDamageSource()))
            this.setDamageSource(FWDamageTypes.APPEASE);

        MobUtil.customHurt(entity, this.getDamageSource(), (float) damage);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", this.getPowerType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setPowerType(tag.getInt("PeaType"));
    }
}
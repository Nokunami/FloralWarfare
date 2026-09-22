package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class ShodowPeaProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> CONCEAL_MINT_POWER = SynchedEntityData.defineId(ShodowPeaProjectile.class, EntityDataSerializers.INT);

    public ShodowPeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDamageType(FWDamageTypes.PLANT_SHADOW)
                ;
    }

    public void shootPea(BasePlant pShooter, int type, float velocity, double damage) {
        setBaseDamage(damage);
//        this.setup(type);
        shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(CONCEAL_MINT_POWER, 0);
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

    public int getPowerType() { return entityData.get(CONCEAL_MINT_POWER); }
    public void setPowerType(int type) { entityData.set(CONCEAL_MINT_POWER, type); }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        int peaType = getPowerType();
        double f = 8;
        if (peaType <= -1) f = 16;

        if ((peaType != 0) && tickCount >= 3)
            level().addParticle(trail,
                    getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f,
                    -vec3.x/f, -vec3.y/f, -vec3.z/f);

        setPos(position().add(getDeltaMovement()));

        super.tick();
    }

//    private ParticleOptions getParticle(boolean type) {
//        boolean isCold = this.getPowerType() <= -1;
//        boolean isHot = this.getPowerType() >= 1;
//        if (type) return isCold ? FWParticles.SNOW_PEA_IMPACT.get() : isHot ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
//        return isCold ? FWParticles.SNOW_PEA_BIG_SPLAT.get() : isHot ? ParticleTypes.FLAME : FWParticles.PEA_BIG_SPLAT.get();
//    }

//    @Override
//    public void makeParticles() {
//        this.level().addParticle(getParticle(true), this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
//        this.level().addParticle(getParticle(false), this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
//    }

//    @Override
//    protected void onHitEntity(@NotNull EntityHitResult result) {
//        super.onHitEntity(result);
//        Entity entity = result.getEntity();
//        double damage = this.getBaseDamage();
//        if (this.getPowerType() >= 1) damage *= (this.getPowerType() + 1);
//
//        if (entity instanceof LivingEntity l && l.isInvulnerableTo(this.getDamageSource()))
//            this.setDamageSource(FWDamageTypes.APPEASE);
//
//        MobUtil.customHurt(entity, this.getDamageSource(), (float) damage);
//    }
}
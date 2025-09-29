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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.appease.Threepeater;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class PeaProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Integer> PEA_TYPE = SynchedEntityData.defineId(PeaProjectile.class, EntityDataSerializers.INT);

    public PeaProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    public PeaProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, level);
        this.setPos(pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ());
        this.setOwner(pShooter);
    }

    public void shootPea(AbstractPlant pShooter, int type, float velocity, double damage) {
        this.setBaseDamage(damage);
        this.setup(type);
        this.shootStraightProjectile(pShooter, velocity, -0.2);
    }

    public void shootPea(Threepeater pShooter, int type, float velocity, double damage) {
        this.setBaseDamage(damage);
        double height = -0.2;
        Vec3 eyePos = pShooter.getEyePosition();
        Vec3 target = eyePos.add(Vec3.directionFromRotation(pShooter.getViewXRot(pShooter.tickCount), pShooter.getViewYRot(pShooter.tickCount)).scale(1));

        Vec3 offsetToTarget = target.subtract(eyePos);

        double scale = -0.25;
        float speed = 1;

        if (pShooter.getTarget() != null && pShooter.distanceToSqr(pShooter.getTarget()) > Mth.square(3)) {
            speed += Math.min(pShooter.distanceTo(pShooter.getTarget()) / 10, 1);
        }

        if (pShooter.getTarget() != null && pShooter.distanceToSqr(pShooter.getTarget()) < Mth.square(1)) {
            scale = -0.8;
            speed = 0.9F;
            this.setNoPhysics(true);
        }
        Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(scale));

        this.setup(type);
        float pX = pShooter.getViewXRot(pShooter.tickCount);
        float pY = pShooter.getViewYRot(pShooter.tickCount);
        float pZ = 0;
        float f = -Mth.sin(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        float f1 = -Mth.sin((pX + pZ) * ((float)Math.PI / 180F));
        float f2 = Mth.cos(pY * ((float)Math.PI / 180F)) * Mth.cos(pX * ((float)Math.PI / 180F));
        this.shoot(f, f1, f2, velocity * speed, 1);
        Vec3 vec3 = pShooter.getDeltaMovement();
        this.setDeltaMovement(this.getDeltaMovement().add(vec3.x, 0.0D, vec3.z));
        this.setPos(pos.x(), pos.add(0, height, 0).y(), pos.z());
        this.setXRot(pX);
        this.setYRot(pY);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(PEA_TYPE, 0);
    }

    public void setup(int type) {
        this.setPeaType(this.getPeaType() + type);

        this.setDamageSource(FWDamageTypes.APPEASE);
        if (this.getPeaType() <= -1) {
            this.setDamageSource(FWDamageTypes.WINTER);
        }
        if (this.getPeaType() >= 1) {
            this.setDamageSource(FWDamageTypes.PEPPER);
            this.setSoundEvent(FWSounds.FIRE_PEA_IGNITE.get());
        }
    }

    public int getPeaType() {
        return this.entityData.get(PEA_TYPE);
    }

    public void setPeaType(int type) {
        this.entityData.set(PEA_TYPE, type);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.isNoPhysics() && this.distanceToSqr(this.getBackupOwner()) > Mth.square(4)) setBlockCollision(false);

        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        int peaType = this.getPeaType();
        if (peaType >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (peaType <= -1) f = 16;

        if ((peaType != 0) && this.tickCount >= 3)
            this.level().addParticle(trail,
                        this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        if (this.isOnFire() && peaType < 2) {
            this.setup(1);
            this.setRemainingFireTicks(0);
        }

        BlockState blockstate = this.level().getBlockState(this.blockPosition());
        if ((peaType > 0 && (this.isInWaterOrRain() || this.isInFluidType((fluidType, height) -> this.canFluidExtinguish(fluidType)))) || blockstate.is(Blocks.POWDER_SNOW)) {
            this.clearFire();
            this.setup(-1);
        }

        setPos(position().add(getDeltaMovement()));
    }

    private ParticleOptions getParticle(boolean type) {
        boolean isCold = this.getPeaType() <= -1;
        boolean isHot = this.getPeaType() >= 1;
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
        if (this.getPeaType() >= 1) damage *= (this.getPeaType() + 1);
        if (entity instanceof LivingEntity l && l.isInvulnerableTo(this.getDamageSource())) {
            damage = this.getBaseDamage();
            this.setDamageSource(FWDamageTypes.APPEASE);
        }
        MobUtil.customHurt(entity, this.getDamageSource(), (float) damage);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", this.getPeaType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setPeaType(tag.getInt("PeaType"));
    }
}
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
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.*;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.entity.MobUtil.EffectUtil.effectUtil;

public class PeaProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> PEA_TYPE = SynchedEntityData.defineId(PeaProjectile.class, EntityDataSerializers.INT);

    public PeaProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static PeaProjectile instance(LivingEntity pShooter, Level level) {
        PeaProjectile projectile = new PeaProjectile(FWEntityTypes.Projectiles.PEA.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        return projectile;
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", getPeaType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPeaType(tag.getInt("PeaType"));
    }

    public int getPeaType() { return entityData.get(PEA_TYPE); }
    public void setPeaType(int type) { entityData.set(PEA_TYPE, type); }

    public void shootPea(BasePlant pShooter, int type, float velocity, double damage) {
        setType(type, damage, pShooter);
        shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PEA_TYPE, 0);
    }

    public void setType(int type, double damage, Entity entity) {
        setPeaType(getPeaType() + type);
        int bonus = 0;

        setDamageSource(FWDamageTypes.APPEASE);
        if (getPeaType() <= -1) {
            bonus = Mth.clamp(entity.getTicksFrozen() / entity.getTicksRequiredToFreeze(), 0, 3);
            setDamageSource(FWDamageTypes.WINTER);
            setImpactSound(FWSounds.PEA_SPLAT_FREEZE);
        } else if (getPeaType() >= 1) {
            bonus = type;
            setDamageSource(FWDamageTypes.PEPPER);
            setImpactSound(FWSounds.FIRE_PEA_IGNITE);
        } else {
            setImpactSound(FWSounds.PEA_SPLAT);
        }
        setBaseDamage(damage + bonus);
    }

    @Override
    public void tick() {
        super.tick();

        if (isNoPhysics() && distanceToSqr(getBackupOwner()) > Mth.square(4)) setBlockCollision(false);

        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        int peaType = getPeaType();
        if (peaType >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (peaType <= -1) f = 16;

        if ((peaType != 0) && tickCount >= 3)
            level().addParticle(trail,
                        getX() + vec3.x/f, getY() + vec3.y/f, getZ() + vec3.z/f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        if (isOnFire() && peaType < 2) {
            setType(getPeaType() + 1, getBaseDamage(), getBackupOwner());
            setRemainingFireTicks(0);
        }

        BlockState blockstate = level().getBlockState(blockPosition());
        if ((peaType > 0 && (isInWaterOrRain() || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType)))) || blockstate.is(Blocks.POWDER_SNOW)) {
            clearFire();
            setType(-1, getBaseDamage(), getBackupOwner());
        }

        setPos(position().add(getDeltaMovement()));
    }

    @Override public boolean fireImmune() { return getPeaType() > 0; }

    private ParticleOptions getParticle(boolean type) {
        boolean isCold = getPeaType() <= -1;
        boolean isHot = getPeaType() >= 1;
        if (type) return isCold ? FWParticles.SNOW_PEA_IMPACT.get() : isHot ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
        return isCold ? FWParticles.SNOW_PEA_BIG_SPLAT.get() : isHot ? ParticleTypes.FLAME : FWParticles.PEA_BIG_SPLAT.get();
    }

    @Override
    public void makeParticles() {
        Vec3 vec3 = getDeltaMovement();
        level().addParticle(getParticle(true), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0, 0, 0);
        level().addParticle(getParticle(false), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0, 0, 0);
    }

    @Override
    public void handleDamageInvulnerability(Entity entity) {
        if (entity.isInvulnerableTo(getDamageSource())) {
            setType(0, getBaseDamage(), getBackupOwner());
            setDamageSource(FWDamageTypes.APPEASE);
        }
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        if (getPeaType() <= -2) {
//            MobEffectInstance effect = target.getEffect(FWEffects.CHILLED_EFFECT.get());
//            int i = 1;
//            if (effect != null) {
//                i += effect.getAmplifier();
//                target.removeEffectNoUpdate(FWEffects.CHILLED_EFFECT.get());
//            } else --i;

//            i = Mth.clamp(i, 0, 6);
//            MobEffectInstance effectInst = new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 100, i, false, false, true);
//            target.addEffect(effectInst);
            effectUtil(target, FWEffects.CHILLED_EFFECT).increment(0, 6);
        }
    }
}
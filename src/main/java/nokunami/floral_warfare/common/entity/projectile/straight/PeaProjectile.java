package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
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
        setPos(pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ());
        setOwner(pShooter);
    }

    public void shootPea(BasePlant pShooter, int type, float velocity, double damage) {
        setBaseDamage(damage);
        setType(type);
        shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PEA_TYPE, 0);
    }

    public void setType(int type) {
        setPeaType(getPeaType() + type);

        setDamageSource(FWDamageTypes.APPEASE);
        if (getPeaType() <= -1) {
            setDamageSource(FWDamageTypes.WINTER);
        }
        if (getPeaType() >= 1) {
            setDamageSource(FWDamageTypes.PEPPER);
            setImpactSound(FWSounds.FIRE_PEA_IGNITE.get());
        } else {
            setImpactSound(FWSounds.GENERIC_SPLAT.get());
        }
    }

    public int getPeaType() {
        return entityData.get(PEA_TYPE);
    }

    public void setPeaType(int type) {
        entityData.set(PEA_TYPE, type);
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
            setType(getPeaType() + 1);
            setRemainingFireTicks(0);
        }

        BlockState blockstate = level().getBlockState(blockPosition());
        if ((peaType > 0 && (isInWaterOrRain() || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType)))) || blockstate.is(Blocks.POWDER_SNOW)) {
            clearFire();
            setType(-1);
        }

        setPos(position().add(getDeltaMovement()));
    }

    @Override
    public boolean fireImmune() {
        return getPeaType() > 0;
    }

    private ParticleOptions getParticle(boolean type) {
        boolean isCold = getPeaType() <= -1;
        boolean isHot = getPeaType() >= 1;
        if (type) return isCold ? FWParticles.SNOW_PEA_IMPACT.get() : isHot ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
        return isCold ? FWParticles.SNOW_PEA_BIG_SPLAT.get() : isHot ? ParticleTypes.FLAME : FWParticles.PEA_BIG_SPLAT.get();
    }

    @Override
    public void makeParticles() {
        Vec3 vec3 = getDeltaMovement();
        level().addParticle(getParticle(true), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0.0D, 0.0D, 0.0D);
        level().addParticle(getParticle(false), getX() + vec3.x, getY() + vec3.y, getZ() + vec3.z, 0.0D, 0.0D, 0.0D);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        if (!getHitTrigger()) {
            super.onHitEntity(result);
            Entity entity = result.getEntity();
            double damage = getBaseDamage();
            if (getPeaType() <= -2) {
                if (entity instanceof LivingEntity living) {
                    MobEffectInstance blazingBrand = living.getEffect(FWEffects.CHILLED_EFFECT.get());
                    int i = 1;
                    if (blazingBrand != null) {
                        i += blazingBrand.getAmplifier();
                        living.removeEffectNoUpdate(FWEffects.CHILLED_EFFECT.get());
                    } else --i;

                    i = Mth.clamp(i, 0, 6);
                    MobEffectInstance effectinstance = new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 100, i, false, false, true);
                    living.addEffect(effectinstance);
                }
            }
            if (getPeaType() >= 1) damage *= (getPeaType() + 1);
            if (getPeaType() >= 1) {
                if (entity instanceof LivingEntity living) {
                    living.setTicksFrozen(Math.max(entity.getTicksFrozen() - 140, 0));
                    living.removeEffect(FWEffects.CHILLED_EFFECT.get());
                    living.removeEffect(FWEffects.FREEZE_EFFECT.get());
                }
            }
            if (entity instanceof LivingEntity l && l.isInvulnerableTo(getDamageSource())) {
                damage = getBaseDamage();
                setDamageSource(FWDamageTypes.APPEASE);
            }
            MobUtil.customHurt(entity, getDamageSource(), (float) damage);
        }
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
}
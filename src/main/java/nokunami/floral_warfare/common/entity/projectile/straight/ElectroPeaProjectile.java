package nokunami.floral_warfare.common.entity.projectile.straight;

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
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.entity.projectile.BasePlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ElectroPeaProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Integer> POWER = SynchedEntityData.defineId(ElectroPeaProjectile.class, EntityDataSerializers.INT);

    public ElectroPeaProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected ElectroPeaProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        setPos(pX, pY, pZ);
    }

    public ElectroPeaProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        setOwner(pShooter);
    }

    public void shootPea(BasePlant pShooter, int type, float velocity, double damage) {
        setBaseDamage(damage);
        setup(type);
        setBlockCollision(false);
        setPierceLevel(10);
        shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(POWER, 0);
    }

    public void setup(int type) {
        setElectricPower(type);
        setDamageSource(FWDamageTypes.FILA);
    }

    public int getElectricPower() {
        return entityData.get(POWER);
    }

    public void setElectricPower(int type) {
        entityData.set(POWER, type);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.ELECTRIC_SPARK;
        if (getElectricPower() >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (getElectricPower() <= -1) f = 16;

        if (tickCount >= 3)
            level().addParticle(trail,
                        getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(3), c -> MobUtil.isSeenAsEnemy(this, c));
        for (Mob target : list) {
            if (tickCount % 10 == 0) {
                MobUtil.customHurt(target, FWDamageTypes.FILA, (float) getBaseDamage()/2);
                level().addParticle(getParticle(), target.getX(), target.getY(), target.getZ(), 0.0D, 0.0D, 0.0D);
            }
        }

        setPos(position().add(getDeltaMovement()));
    }

    private ParticleOptions getParticle() {
        return ParticleTypes.ELECTRIC_SPARK;
    }

    @Override
    public void makeParticles() {

        for(int i = 0; i < 8; ++i) {
            level().addParticle(ParticleTypes.ELECTRIC_SPARK, getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
        }
//        level().addParticle(getParticle(true), getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
        level().addParticle(getParticle(), getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        double damage = getBaseDamage();
//        if (entity instanceof LivingEntity livingEntity) {
//            if (getRawPeaType() >= 1) {
//                damage *= (getRawPeaType() + 1);
//                livingEntity.removeEffect(FWEffects.CHILLED_EFFECT.get());
//                livingEntity.setTicksFrozen(Math.max(livingEntity.getTicksFrozen() - 140, 0));
//            }
//            doPostHurtEffects(livingEntity);
//            if (getRawPeaType() <= -1) {
//                if (!livingEntity.hasEffect(FWEffects.CHILLED_EFFECT.get())) {
//                    playSound(FWSounds.FROZEN.get());
//                }
//                livingEntity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 1, false, false));
//                livingEntity.setTicksFrozen(140);
//            }
//        }
//        entity.hurt(getDamageSource(), (float) damage);
//        entity.invulnerableTime = 0;
        MobUtil.customHurt(entity, getDamageSource(), (float) damage);
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", getElectricPower());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setElectricPower(tag.getInt("PeaType"));
    }
}
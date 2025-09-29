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
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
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
        this.setPos(pX, pY, pZ);
    }

    public ElectroPeaProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void shootPea(AbstractPlant pShooter, int type, float velocity, double damage) {
        this.setBaseDamage(damage);
        this.setup(type);
        this.setBlockCollision(false);
        this.setPierceLevel(10);
        this.shootStraightProjectile(pShooter, velocity, -0.2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(POWER, 0);
    }

    public void setup(int type) {
        this.setElectricPower(type);
        this.setDamageSource(FWDamageTypes.FILA);
    }

    public int getElectricPower() {
        return this.entityData.get(POWER);
    }

    public void setElectricPower(int type) {
        this.entityData.set(POWER, type);
    }

    @Override
    public void tick() {
        super.tick();
        Vec3 vec3 = this.getDeltaMovement();
        ParticleOptions trail = ParticleTypes.ELECTRIC_SPARK;
        if (this.getElectricPower() >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (this.getElectricPower() <= -1) f = 16;

        if (this.tickCount >= 3)
            this.level().addParticle(trail,
                        this.getX() + vec3.x / f, this.getY() + vec3.y / f, this.getZ() + vec3.z / f,
                        -vec3.x/f, -vec3.y/f, -vec3.z/f);

        List<Mob> list = this.level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(1), c -> MobUtil.isSeenAsEnemy(this, c));
        for (Mob target : list) {
            if (tickCount % 10 == 0) {
                target.hurt(this.damageSources().source(FWDamageTypes.FILA, this), (float) (this.getBaseDamage()/2));
                target.invulnerableTime = 0;
                this.level().broadcastEntityEvent(this, (byte) 3);
            }
        }

        setPos(position().add(getDeltaMovement()));
    }

    private ParticleOptions getParticle(boolean type) {
        return ParticleTypes.ELECTRIC_SPARK;
    }

    @Override
    public void makeParticles() {

        for(int i = 0; i < 8; ++i) {
            this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
        }
//        this.level().addParticle(getParticle(true), this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
        this.level().addParticle(getParticle(false), this.getX(), this.getY(), this.getZ(), 0.0D, 0.0D, 0.0D);
    }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        double damage = this.getBaseDamage();
//        if (entity instanceof LivingEntity livingEntity) {
//            if (this.getRawPeaType() >= 1) {
//                damage *= (this.getRawPeaType() + 1);
//                livingEntity.removeEffect(FWEffects.CHILLED_EFFECT.get());
//                livingEntity.setTicksFrozen(Math.max(livingEntity.getTicksFrozen() - 140, 0));
//            }
//            this.doPostHurtEffects(livingEntity);
//            if (this.getRawPeaType() <= -1) {
//                if (!livingEntity.hasEffect(FWEffects.CHILLED_EFFECT.get())) {
//                    this.playSound(FWSounds.FROZEN.get());
//                }
//                livingEntity.addEffect(new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 1, false, false));
//                livingEntity.setTicksFrozen(140);
//            }
//        }
//        entity.hurt(this.getDamageSource(), (float) damage);
//        entity.invulnerableTime = 0;
        MobUtil.customHurt(entity, this.getDamageSource(), (float) damage);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("PeaType", this.getElectricPower());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setElectricPower(tag.getInt("PeaType"));
    }
}
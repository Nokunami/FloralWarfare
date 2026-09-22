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
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.FWProjectileUtil;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.function.Consumer;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Projectiles.FLAMED_PEA;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Projectiles.FROZEN_PEA;

public class PeaProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> PEA_TYPE = SynchedEntityData.defineId(PeaProjectile.class, EntityDataSerializers.INT);

    public PeaProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static void defaultPea(AbstractPlant plant, Level level, double damage) {
        var pea = new PeaProjectile(FWEntityTypes.Projectiles.PEA.get(), level);
        pea.setup(plant, damage, plant.getEyePosition());
        pea.shootStraightProjectile(plant, 1, 0);
        pea.addProjectileToLevel();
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

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PEA_TYPE, 0);
    }

    public void setType(int type) {
        var entity = getOwner();
        int peaType = getPeaType();
        setPeaType(peaType + type);
        peaType = getPeaType();
        int bonus = 0;

        if (peaType <= -1) {
            if (entity != null)
                bonus = Mth.clamp(entity.getTicksFrozen() / entity.getTicksRequiredToFreeze(), 0, 3);
        } else if (peaType >= 1) {
            bonus = type;
        }
        setBonusDamage(bonus);
    }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        var type = owner instanceof AbstractPeashooter p ? p.getPeaType() : 0;
        setType(type);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDamageType(app -> {
                    int type = getPeaType();
                    if (type > 0) return FWDamageTypes.PLANT_BURN;
                    if (type < 0) return FWDamageTypes.PLANT_FREEZE;
                    return FWDamageTypes.PLANT_NORMAL;
                })
                .setImpactSound(app -> {
                    int type = getPeaType();
                    if (type > 0) return FWSounds.FIRE_PEA_IGNITE;
                    if (type < 0) return FWSounds.PEA_SPLAT_FREEZE;
                    return FWSounds.PEA_SPLAT;
                })
                ;
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
//        ParticleOptions trail = FWParticles.SNOW_PEA_;
        int peaType = getPeaType();
        if (peaType >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (peaType <= -1) f = 16;

        if ((peaType != 0) && tickCount >= 3)
            level().addParticle(trail,
                    getX() + vec3.x/f, getY() + vec3.y/f, getZ() + vec3.z/f,
                    -vec3.x/f, -vec3.y/f, -vec3.z/f);
        convertPea();

        setPos(position().add(getDeltaMovement()));

        super.tick();
    }

    protected void convertPea() {
        int type = getPeaType();
        if (isOnFire()) {
            setType(type + 1);
            type = getPeaType();
        }

        BlockState state = level().getBlockState(blockPosition());
        if ((isInWaterOrRain() || isInFluidType((fluidType, height) -> canFluidExtinguish(fluidType))) && type > 0) {
            setType(-1);
            type = getPeaType();
        }

        if (state.is(Blocks.POWDER_SNOW)) {
            setType(-1);
            type = getPeaType();
        }

        if (type > 0) convertProjectile(FLAMED_PEA.get());
        if (type < 0) convertProjectile(FROZEN_PEA.get());
    }

    @Override
    public <T extends AbstractPlantProjectile> T extraData(T type) {
        if (type instanceof  PeaProjectile projectile) {
            projectile.setPeaType(getPeaType());
        }
        return super.extraData(type);
    }

    @Override public boolean fireImmune() { return getPeaType() > 0; }

    @Override
    protected ParticleOptions getImpactParticle() {
        return getPeaType() <= -1 ? FWParticles.SNOW_PEA_IMPACT.get() : getPeaType() >= 1 ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
    }

    @Override
    public void handleDamageInvulnerability(Entity entity) {
        if (entity.isInvulnerableTo(getDamageSource())) {
            setBonusDamage(0);
            properties().setDamageType(FWDamageTypes.PLANT_NORMAL);
        }
    }

//    @Override
//    public boolean renderProjectile() {
//        var owner = getOwner();
//        if (owner != null) {
////            AABB potionAabb = this.getBoundingBox().move(position().subtract(this.position()));
////            AABB effectAabb = potionAabb.inflate(4.0, 2.0, 4.0);
////            float margin = FWProjectileUtil.computeMargin(this);
////            return !owner.getBoundingBox().intersects(getBoundingBox().expandTowards(getDeltaMovement()).inflate(0.75));
////            double dist = owner.getBoundingBox().distanceToSqr(getBoundingBox().inflate(margin));
//            double dist = MobUtil.distanceToSqr(owner, getBoundingBox().expandTowards(getDeltaMovement()));
//            double d = Mth.length(0.025, 0.025);
//            return dist > d;
//        } else return true;
//    }
}
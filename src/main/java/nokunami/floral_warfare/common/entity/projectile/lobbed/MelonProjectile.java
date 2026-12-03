package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class MelonProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> MELON_TYPE = SynchedEntityData.defineId(MelonProjectile.class, EntityDataSerializers.INT);

    public MelonProjectile(EntityType<? extends MelonProjectile> type, Level level) { super(type, level); }

    public static void defaultMelon(AbstractPlant plant, Level level, double damage) {
        var projectile = new MelonProjectile(FWEntityTypes.Projectiles.MELON_PROJECTILE.get(), level);
        projectile.setup(plant, damage, plant.getEyePosition());
        projectile.lobProjectile(plant, 1, plant.getTarget());
        projectile.addProjectileToLevel();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MELON_TYPE, 0);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("MelonType", getMelonType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setMelonType(tag.getInt("MelonType"));
    }

    public int getMelonType() { return entityData.get(MELON_TYPE); }
    public void setMelonType(int type) { entityData.set(MELON_TYPE, type); }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        if (owner instanceof MelonPult pult) setMelonType(pult.getMelonType());
        setSplashRadius(1.5);
        setSplashDamage(getBaseDamage() / 4);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDespawnDistance(getOwner() instanceof IFWAction action ? action.getFollowRange() * 2 : 64)
                .setDamageType(app -> {
                    int type = getMelonType();
                    if (type > 0) return FWDamageTypes.PLANT_BURN;
                    if (type < 0) return FWDamageTypes.PLANT_FREEZE;
                    return FWDamageTypes.PLANT_NORMAL;
                })
                .setImpactSound(app -> {
                    int type = getMelonType();
//                    if (type > 0) return FWDamageTypes.PLANT_BURN;
                    if (type < 0) return FWSounds.MELON_IMPACT_FREEZE;
                    return FWSounds.MELON_IMPACT;
                })
                ;
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        if (getMelonType() >= 1) trail = ParticleTypes.FLAME;
        double f = 16;

        if (getMelonType() < 0) {
            if (tickCount >= 3) level().addParticle(trail, getX() + vec3.x / f, getY() + vec3.y / f, getZ() + vec3.z / f, 0, 0, 0);
        }

        super.tick();
    }

    @Override
    protected ParticleOptions getImpactParticle() {
        return getMelonType() < 0 ? FWParticles.WINTER_MELON_IMPACT.get() : FWParticles.MELON_IMPACT.get();
    }
}
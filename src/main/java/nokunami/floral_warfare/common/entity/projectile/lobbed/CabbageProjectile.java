package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public class CabbageProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> CABBAGE_TYPE = SynchedEntityData.defineId(CabbageProjectile.class, EntityDataSerializers.INT);

    public CabbageProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static void defaultCabbage(AbstractPlant plant, Level level, double damage) {
        var projectile = new CabbageProjectile(FWEntityTypes.Projectiles.CABBAGE_PROJECTILE.get(), level);
        projectile.setup(plant, damage, plant.getEyePosition());
        projectile.lobProjectile(plant, 1, plant.getTarget());
        projectile.addProjectileToLevel();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(CABBAGE_TYPE, 0);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("CabbageType", getCabbageType());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setCabbageType(tag.getInt("CabbageType"));
    }

    public int getCabbageType() { return entityData.get(CABBAGE_TYPE); }
    public void setCabbageType(int type) { entityData.set(CABBAGE_TYPE, type); }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        var type = 0;
        if (owner instanceof CabbagePult pult) type = pult.getCabbageType();
        setSplashRadius(0.25);
        setCabbageType(type);
        var baseDamage = getBaseDamage() * (getCabbageType() > 0 ? getCabbageType() + 1 : 1);
        setBaseDamage(baseDamage);
        setSplashDamage(baseDamage / 4);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDamageType(app -> {
                    var type = getCabbageType();
                    if (type <= -1) return FWDamageTypes.PLANT_FREEZE;
                    if (type >= 1) return FWDamageTypes.PLANT_BURN;
                    return FWDamageTypes.PLANT_NORMAL;
                })
                ;
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = ParticleTypes.SNOWFLAKE;
        int cabbageType = getCabbageType();
        if (cabbageType >= 1) trail = ParticleTypes.FLAME;
        double f = 8;
        if (cabbageType <= -1) f = 16;

        if ((cabbageType != 0) && tickCount >= 3)
            level().addParticle(trail,
                    getX() + vec3.x/f, getY() + vec3.y/f, getZ() + vec3.z/f,
                    -vec3.x/f, -vec3.y/f, -vec3.z/f);

        super.tick();
    }

    @Override
    protected ParticleOptions getImpactParticle() {
        return getCabbageType() <= -1 ? FWParticles.SNOW_PEA_IMPACT.get() : getCabbageType() >= 1 ? FWParticles.FIRE_PEA_IMPACT.get() : FWParticles.PEA_IMPACT.get();
    }
}
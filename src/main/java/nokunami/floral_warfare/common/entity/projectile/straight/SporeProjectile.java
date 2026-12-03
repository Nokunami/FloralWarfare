package nokunami.floral_warfare.common.entity.projectile.straight;

import net.minecraft.core.particles.ParticleOptions;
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
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class SporeProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> SPORE_TYPE = SynchedEntityData.defineId(SporeProjectile.class, EntityDataSerializers.INT);
    private boolean distanceBased;

    public SporeProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static void defaultSpore(AbstractPlant plant, Level level, double damage) {
        var spore = new SporeProjectile(FWEntityTypes.Projectiles.SPORE.get(), level);
        spore.setup(plant, damage, plant.getEyePosition());
        spore.shootStraightProjectile(plant, 1, 0);
        spore.addProjectileToLevel();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SPORE_TYPE, 0);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SporeType", getSporeType());
        tag.putBoolean("DistanceBased", isDistanceBased());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSporeType(tag.getInt("SporeType"));
        setDistanceBased(tag.getBoolean("DistanceBased"));
    }

    public int getSporeType() { return entityData.get(SPORE_TYPE); }
    public void setSporeType(int type) { entityData.set(SPORE_TYPE, type); }

    public boolean isDistanceBased() { return distanceBased; }
    public void setDistanceBased(boolean b) { distanceBased = b; }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        int type = owner instanceof AbstractRangedShroom shroom ? shroom.getSporeType() : 0;
        setSporeType(type);
        if (owner instanceof ScaredyShroom) setDistanceBased(true);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                ;
    }

    @Override
    public void tick() {
        Vec3 vec3 = getDeltaMovement();
        ParticleOptions trail = FWParticles.SPORE.get();
        double f = 2;

        if (tickCount >= 1)
            particleUtil(level(), trail, new Vec3(getX() + vec3.x/f, getY() + vec3.y/f, getZ() + vec3.z/f))
                    .addParticle(-vec3.x/f, -vec3.y/f, -vec3.z/f);

        super.tick();
    }

    @Override protected ParticleOptions getImpactParticle() { return FWParticles.SPORE_IMPACT.get(); }

    @Override
    protected boolean damageEntity(Entity entity) {
        if (isDistanceBased()) {
            float o = getOwner() != null ? getOwner().distanceTo(this) : 0;
            float s = getSpawnPos() != null ? (float) getSpawnPos().distanceTo(position()) : 0;
            setBonusDamage(Mth.clamp(Math.max(o, s) / 2, 0, 20));
        }
        return super.damageEntity(entity);
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        if (getSporeType() >= 1) {
            target.addEffect(new MobEffectInstance(FWEffects.AILMENT.get(), 200, 1, false, true));
        }
    }
}
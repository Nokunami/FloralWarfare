package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.ExplodeUtil;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class BombkinProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> TIMER = SynchedEntityData.defineId(BombkinProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Optional<UUID>> TARGET_UUID = SynchedEntityData.defineId(BombkinProjectile.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Integer> TARGET_ID = SynchedEntityData.defineId(BombkinProjectile.class, EntityDataSerializers.INT);
    private Entity cachedTarget;
    public int swellO;
    public int swell;
    public int maxSwell = 30;
    private final ExplodeUtil util;

    public BombkinProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
//        setImpactSound(FWSounds.MELON_IMPACT_OLD.get());
        util = new ExplodeUtil(this);
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setImpactSound(FWSounds.MELON_IMPACT_OLD)
                .setDamageType(FWDamageTypes.PLANT_NORMAL)
                ;
    }

    public static BombkinProjectile instance(LivingEntity shooter, Level level) {
        BombkinProjectile projectile = new BombkinProjectile(FWEntityTypes.Projectiles.BOMBKIN.get(), level);
        projectile.setPos(shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ());
        projectile.setOwner(shooter);
        return projectile;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(TIMER, 0);
        entityData.define(TARGET_UUID, Optional.empty());
        entityData.define(TARGET_ID, -1);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TimeToBlow", getTimer());
        if (getTargetUUID() != null) tag.putUUID("TargetUUID", getTargetUUID());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setTimer(tag.getInt("TimeToBlow"));
        if (tag.contains("TargetUUID")) setTargetUUID(tag.getUUID("TargetUUID"));
    }

    public int getTimer() { return entityData.get(TIMER); }
    public void setTimer(int timer) { entityData.set(TIMER, timer); }

    public UUID getTargetUUID() { return entityData.get(TARGET_UUID).orElse(null); }
    public void setTargetUUID(UUID uuid) { entityData.set(TARGET_UUID, Optional.ofNullable(uuid)); }

    public int getTargetID() { return entityData.get(TARGET_ID); }
    public void setTargetID(int id) { entityData.set(TARGET_ID, id); }

    public Entity getTarget() { return cachedTarget; }
    public void setTarget(Entity entity) { cachedTarget = entity; }

    public void shootPumpkin(Entity shooter, float velocity, double yOffset, double damage) {
        projectileSetup(damage);
        shootStraightProjectile(shooter, velocity, yOffset);
    }

    public void projectileSetup(double damage) {
        setBaseDamage(damage);
//        setDamageType(FWDamageTypes.PLANT_NORMAL);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        return super.shouldRenderAtSqrDistance(pDistance);
    }

    @Override
    public void tick() {
        LivingEntity target;
        if (!level().isClientSide()) {
            if (getOwner() instanceof Mob mob && mob.getTarget() != null) {
                target = mob.getTarget();
                setTargetUUID(target.getUUID());
            }
        }

        if (level() instanceof ServerLevel serverLevel) {
            if (getTargetUUID() != null) {
                var serverTarget = serverLevel.getEntity(getTargetUUID());
                if (serverTarget != null) {
                    setTargetID(serverTarget.getId());
                    setTarget(serverTarget);
                }
            }
        } else {
            if (getTargetID() != -1) {
                var clientTarget = level().getEntity(getTargetID());
                if (clientTarget != null) setTarget(clientTarget);
            }
        }

        if (getTarget() != null) {
            Entity target1 = getTarget();
            Vec3 vec3d = new Vec3(target1.getX() - getX(), target1.getEyeY() - getY() + 2, target1.getZ() - getZ());
            boolean close = closerThan(target1, 4);
            var dist = 6;
            var distM = ((dist - distToTarget()) / dist);
            setDeltaMovement(getDeltaMovement()
                    .scale(close ? Mth.clamp(0.9 - (distM * 0.65), 0.25, 0.9) : 0.9)
                    .add(vec3d.normalize().scale(close ? Mth.clamp(0.075 - (distM * 0.065), 0.01, 0.075) : 0.025)));
            setPos(position().add(getDeltaMovement()));
        } else setPos(position().add(getDeltaMovement().scale(0.65)));

        if (getTimer() >= 50)
            setHitTrigger(true);

        if (getTarget() != null && distanceTo(getTarget()) < 6 || getTimer() > 0)
            setTimer(getTimer() + 1);

        swellTick();

        super.tick();
    }

    @Override
    protected ParticleOptions getImpactParticle() { return FWParticles.BOMBKIN.get(); }

    private double distToTarget() { return getTarget() != null ? Math.max(0.1, getTarget().distanceTo(this)) : 0; }

    protected void swellTick() {
        if (level().isClientSide()) {
            int i = -1;
            if (getTimer() >= 20) i = 1;

            swellO = swell;
            swell += i;

            if (swell < 0) swell = 0;
        }
    }

    @Override
    public void gravityTick() {
    }

    @Override
    public void onDespawn() {
        util.setDamageType(FWDamageTypes.PLANT_BLAST);
        util.genericExplode(getFinalDamage(), getBoundingBox().inflate(6), e -> MobUtil.canHitTarget(this, e));
        if (!level().isClientSide()) {
//            if (getOwner() instanceof ScatterTail) {
//            }
            for (int i = 0; i < 4; i++) {
//                    float randomX = Mth.randomBetween(random, 0, 30);
//                    float randomY = Mth.randomBetween(random, -180, 180);
                boolean alt = getTarget() != null && !getTarget().onGround();
                float tHeight = (float) (getTarget() != null ? getTarget().getY() : getY());
                float Y = (float) getY();
                float heightDiff = Y - tHeight;
                float w1 = (heightDiff / 3.5F) * 0.25F;
                float w2 = (heightDiff / 3.5F) * 20;

//                cattail.shotPumpKatSeeds(this, alt ? 0.75F : 0.5F, alt ? -5 : 60, i * 90);
//                cattail.shotPumpKatSeeds(this, 0.5F - w1, 60 - w2, i * 90);
                BombkinSeedProjectile.shotPumpKatSeeds(this, 0.5F - w1, 60 - w2, i * 90);
            }
        }
    }

    public float getSwelling(float partialTicks) {
        return Mth.lerp(partialTicks, (float) swellO, (float) swell) / (float) (maxSwell - 2);
    }
}

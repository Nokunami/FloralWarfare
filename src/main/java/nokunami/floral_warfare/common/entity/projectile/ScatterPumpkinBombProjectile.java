package nokunami.floral_warfare.common.entity.projectile;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.living.plants.special.ScatterTail;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class ScatterPumpkinBombProjectile extends BasePlantProjectile {
    private static final EntityDataAccessor<Integer> TIMER = SynchedEntityData.defineId(ScatterPumpkinBombProjectile.class, EntityDataSerializers.INT);
    private int oldSwell;
    private int swell;
    private int maxSwell = 30;

    public ScatterPumpkinBombProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected ScatterPumpkinBombProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        setPos(pX, pY, pZ);
    }

    public ScatterPumpkinBombProjectile(EntityType<? extends Projectile> type, LivingEntity shooter, Level level) {
        this(type, shooter.getX(), shooter.getEyeY() - (double)0.1F, shooter.getZ(), level);
        setOwner(shooter);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(TIMER, 0);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("TimeToBlow", getTimer());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setTimer(tag.getInt("TimeToBlow"));
    }

    public int getTimer() {
        return entityData.get(TIMER);
    }
    public void setTimer(int timer) {
        entityData.set(TIMER, timer);
    }

    //    @Override
//    public void lobProjectile(Entity shooter, float velocity, double damage, double distanceToShooter) {
//        projectileSetup(damage);
//    }
    public void shootPumpkin(Entity shooter, float velocity, double yOffset, double damage) {
        projectileSetup(damage);
        shootStraightProjectile(shooter, velocity, yOffset);
    }

    public void projectileSetup(double damage) {
        setBaseDamage(damage);
        setDamageSource(FWDamageTypes.ARMA);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        return super.shouldRenderAtSqrDistance(pDistance);
    }

    @Override
    public void tick() {
        super.tick();
        setXRot(90);
        setYRot(90);
        int swell = 0;
        LivingEntity target;
        if (getBackupOwner() instanceof Mob mob && mob.getTarget() != null) {
            target = mob.getTarget();
            if (distanceTo(target) < 6 || getTimer() > 0) {
                setTimer(getTimer() + 1);
                swell = 1;
            }
        }

        if (getBackupOwner() != null && getBackupOwner() instanceof Mob mob && mob.getTarget() != null && (tickCount > 20 || mob.getTarget().distanceTo(this) < 5)) {
            Entity target1 = mob.getTarget();
            Vec3 vec3d = new Vec3(target1.getX() - getX(), target1.getEyeY() - getY() + 2, target1.getZ() - getZ());
            boolean close = target1.distanceTo(this) < 4;
            boolean close1 = target1.distanceTo(this) < 2;
            setDeltaMovement(getDeltaMovement().scale(close1 ? 0.25 : close ? 0.85 : 0.9).add(vec3d.normalize().scale(close1 ? 0.01 : close ? 0.075 : 0.025D)));
            setPos(position().add(getDeltaMovement()));
        } else setPos(position().add(getDeltaMovement().scale(0.9)));

        this.swell += swell;
        if (this.swell < 0) {
            this.swell = 0;
        }

        if (getBackupOwner() instanceof ScatterTail cattail) {
            if (isRemoved() || getTimer() >= 50) {
                for (int i = 0; i < 30; i++) {
                    float randomX = Mth.randomBetween(random, 0, 30);
                    float randomY = Mth.randomBetween(random, -180, 180);
                    cattail.shotPumpKatSeeds(this, 0.5F, randomX, randomY);
//                    shotPumpKatSeeds(0.6F, randomX, randomY);
                    discard();
                }
                playSound(FWSounds.MELON_IMPACT.get());
                sendParticlesEvent();
            }
        }
    }

    public float getSwelling(float pPartialTicks) {
        return Mth.lerp(pPartialTicks, (float)oldSwell, (float)swell) / (float)(maxSwell - 2);
    }
}

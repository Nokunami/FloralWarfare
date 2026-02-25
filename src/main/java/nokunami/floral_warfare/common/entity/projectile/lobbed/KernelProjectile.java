package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import nokunami.floral_warfare.common.entity.projectile.BaseLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class KernelProjectile extends BaseLobbingProjectile {
    private static final EntityDataAccessor<Integer> BUTTER_AMOUNT = SynchedEntityData.defineId(KernelProjectile.class, EntityDataSerializers.INT);

    public KernelProjectile(EntityType<? extends Projectile> type, Level level) {
        super(type, level);
    }

    protected KernelProjectile(EntityType<? extends Projectile> type, double pX, double pY, double pZ, Level level) {
        this(type, level);
        this.setPos(pX, pY, pZ);
    }

    public KernelProjectile(EntityType<? extends Projectile> type, LivingEntity pShooter, Level level) {
        this(type, pShooter.getX(), pShooter.getEyeY() - (double)0.1F, pShooter.getZ(), level);
        this.setOwner(pShooter);
    }

    public void lobProjectile(Entity shooter, float velocity, int type, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        projectileSetup(type);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(BUTTER_AMOUNT, 0);
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        return super.getDimensions(pose);
        float size = getButterAmount() > 0 ? 0.6F : 0.3F;
        return EntityDimensions.scalable(size, size);
    }

    public void projectileSetup(int type) {
        setButterAmount(type);
        shouldSplash(false);

        setImpactSound(FWSounds.KERNEL_IMPACT.get());
        setDamageSource(FWDamageTypes.ARMA);
        setSplashRadius(0.25 * getButterAmount());
        if (getButterAmount() > 0) {
            shouldSplash(true);
            if (Mth.randomBetweenInclusive(random, 0, 10) == 10) setImpactSound(FWSounds.LANCER_IMPACT.get());
            else setImpactSound(FWSounds.BUTTER_IMPACT.get());
        }
    }

    public int getButterAmount() { return this.entityData.get(BUTTER_AMOUNT); }
    public void setButterAmount(int type) { this.entityData.set(BUTTER_AMOUNT, type); }

    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        setBaseDamage(getBaseDamage() + getButterAmount());
        super.onHitEntity(result);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ButterAmount", this.getButterAmount());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setButterAmount(tag.getInt("ButterAmount"));
    }
}
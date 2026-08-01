package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.projectile.AbstractLobbingProjectile;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.statusBuff.BuffStatusInstance;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData.statusData;

public class KernelProjectile extends AbstractLobbingProjectile {
    private static final EntityDataAccessor<Integer> BUTTER_AMOUNT = SynchedEntityData.defineId(KernelProjectile.class, EntityDataSerializers.INT);

    public KernelProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static KernelProjectile instance(LivingEntity pShooter, Level level) {
        KernelProjectile projectile = new KernelProjectile(FWEntityTypes.Projectiles.KERNEL_PROJECTILE.get(), level);
        projectile.setPos(pShooter.getX(), pShooter.getEyeY() - 0.1, pShooter.getZ());
        projectile.setOwner(pShooter);
        return projectile;
    }

    public void lobProjectile(Mob shooter, float velocity, int type, double damage, double distanceToShooter) {
        super.lobProjectile(shooter, velocity, damage, distanceToShooter);
        projectileSetup(type);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(BUTTER_AMOUNT, 0);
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

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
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
        setBonusDamage(getButterAmount());
        setBaseDamage(getBaseDamage()/* + getButterAmount()*/);
    }

    public int getButterAmount() { return this.entityData.get(BUTTER_AMOUNT); }
    public void setButterAmount(int type) { this.entityData.set(BUTTER_AMOUNT, type); }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        if (getButterAmount() > 0) {
//            MobEffectInstance effect = target.getEffect(FWEffects.BUTTERED.get());
//            int i = 1;
//            int d = 100;
//            if (effect != null) {
//                i += effect.getAmplifier();
//                d += effect.getDuration();
//                target.removeEffectNoUpdate(FWEffects.BUTTERED.get());
//            } else {
//                --i;
//                --d;
//            }
//
//            MobEffectInstance effectinstance = new MobEffectInstance(FWEffects.BUTTERED.get(), d, i, true, false, true);
//            target.addEffect(effectinstance);

//            if (!statusData(target).hasBuff(FWBuffStatuses.BUTTERED))
//                buffUtil(target, FWBuffStatuses.BUTTERED).add(100, 1, true, false, true);
//            else buffUtil(target, FWBuffStatuses.BUTTERED).increment();
//            buffUtil(target, FWBuffStatuses.BUTTERED).stackBuff();
            statusData(target).stackBuff(new BuffStatusInstance(FWBuffStatuses.BUTTERED, 100, 1, false, true));
        }
        super.doPostHurtEffects(target);
    }
}
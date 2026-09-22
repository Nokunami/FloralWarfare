package nokunami.floral_warfare.common.entity.projectile.lobbed;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import nokunami.floral_warfare.common.entity.projectile.AbstractPlantProjectile;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.function.Consumer;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;

public class KernelProjectile extends AbstractPlantProjectile {
    private static final EntityDataAccessor<Integer> BUTTER_AMOUNT = SynchedEntityData.defineId(KernelProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> LANCER = SynchedEntityData.defineId(KernelProjectile.class, EntityDataSerializers.BOOLEAN);

    public KernelProjectile(EntityType<? extends Projectile> type, Level level) { super(type, level); }

    public static void defaultKernel(AbstractPlant plant, Level level, double damage) {
        var projectile = new KernelProjectile(FWEntityTypes.Projectiles.KERNEL_PROJECTILE.get(), level);
        projectile.setup(plant, damage, plant.getEyePosition());
        projectile.lobProjectile(plant, 1, plant.getTarget());
        projectile.addProjectileToLevel();
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        float size = getButterAmount() > 0 ? 0.6F : 0.3F;
        return EntityDimensions.scalable(size, size);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(BUTTER_AMOUNT, 0);
        entityData.define(LANCER, false);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("ButterAmount", getButterAmount());
        tag.putBoolean("LancerSplat", isLancerSplat());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setButterAmount(tag.getInt("ButterAmount"));
        setLancerSplat(tag.getBoolean("LancerSplat"));
    }

    public int getButterAmount() { return this.entityData.get(BUTTER_AMOUNT); }
    public void setButterAmount(int type) { this.entityData.set(BUTTER_AMOUNT, type); }

    public boolean isLancerSplat() { return this.entityData.get(LANCER); }
    public void setLancerSplat(boolean lancer) { this.entityData.set(LANCER, lancer); }

    @Override
    public void setup(@Nullable Entity owner, double damage, @Nullable Vec3 spawnPos, Consumer<AbstractPlantProjectile> projectileConsumer) {
        super.setup(owner, damage, spawnPos, projectileConsumer);
        int type = owner instanceof KernelPult pult ? pult.getButterAmount() : 0;
        setButterAmount(type);

        setSplashRadius(0.25 * getButterAmount());
        if (getButterAmount() > 0) {
            setLancerSplat(Mth.randomBetweenInclusive(random, 0, 10) == 10);
        }
        setBonusDamage(getButterAmount());
    }

    @Override
    protected Properties properties() {
        return new Properties()
                .setDespawnDistance(getOwner() instanceof IFWAction action ? action.getFollowRange() * 2 : 64)
                .setImpactSound(app -> {
                    int type = getButterAmount();
                    if (type > 0) if (isLancerSplat()) return FWSounds.LANCER_IMPACT; else return FWSounds.BUTTER_IMPACT;
                    return FWSounds.PEA_SPLAT;
                })
                ;
    }

    @Override
    public void doPostHurtEffects(LivingEntity target) {
        if (getButterAmount() > 0)
//            statusData(target).stackBuff(new BuffStatusInstance(FWBuffStatuses.BUTTERED, 100, 1, false, true));
            buffUtil(target, FWBuffStatuses.BUTTERED).increment();
        super.doPostHurtEffects(target);
    }
}
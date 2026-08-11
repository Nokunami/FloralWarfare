package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ProtectionEnchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.FWIds;
import nokunami.floral_warfare.api.common.IHaveCooldown;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.api.common.plantTypes.IExplodingPlant;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public abstract class AbstractExplodingPlant extends BasePlant implements IExplodingPlant, IHaveCooldown {
    private static final EntityDataAccessor<Boolean> IS_PRIMED = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> FUSE_TIME = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLOSION_COOLDOWN = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLOSION_COOLDOWN_DEFAULT = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> MANUAL_ACT = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    public boolean hasExploded = false;

    public boolean inverse;
    public float explodeCooldown;
    public float explodeCooldownO;

    public AbstractExplodingPlant(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        explodeGoals();
    }

//    @Override
//    public void targetingGoals() {
//        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
//        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
//        targetSelector.addGoal(3, new DefendGardenerGoal(this));
//        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
//        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this));
//        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
//    }

    protected void explodeGoals() { }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(IS_PRIMED, false);
        entityData.define(FUSE_TIME, 0);
        entityData.define(EXPLOSION_COOLDOWN, 0);
        entityData.define(EXPLOSION_COOLDOWN_DEFAULT, 200);
        entityData.define(MANUAL_ACT, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Primed", isPrimed());
        tag.putInt("FuseTime", getFuseTime());
        tag.putInt("Cooldown", getCooldown());
        tag.putInt("DefaultCooldown", getDefaultCooldown());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPrimed(tag.getBoolean("Primed"));
        setFuseTime(tag.getInt("FuseTime"));
        setCooldown(tag.getInt("Cooldown"));
        setDefaultCooldown(tag.getInt("DefaultCooldown"));
    }

    @Override public float getCooldownFrame() { return explodeCooldown; }
    @Override public float getCooldownFrameO() { return explodeCooldownO; }

    @Override public int getCooldown() { return entityData.get(EXPLOSION_COOLDOWN); }
    @Override public void setCooldown(int time) { entityData.set(EXPLOSION_COOLDOWN, time); }

    @Override public int getDefaultCooldown() { return entityData.get(EXPLOSION_COOLDOWN_DEFAULT); }
    @Override public void setDefaultCooldown(int time) { entityData.set(EXPLOSION_COOLDOWN_DEFAULT, time); }

    @Override public boolean isPrimed() { return this.entityData.get(IS_PRIMED); }
    @Override public void setPrimed(boolean primed) { this.entityData.set(IS_PRIMED, primed); }

    @Override public int getFuseTime() { return entityData.get(FUSE_TIME); }
    @Override public void setFuseTime(int fuse) { entityData.set(FUSE_TIME, fuse); }

    @Override public boolean isManuallyActivated() { return entityData.get(MANUAL_ACT); }
    @Override public void setManuallyActivated(boolean activated) { entityData.set(MANUAL_ACT, activated); }

    @Override
    public void tick() {
        super.tick();
        if (getCooldown() > 0) setCooldown(getCooldown() - 1);

//        if (getCooldown() > 0 || explodeCooldownO > 0) explodeCooldownO = explodeCooldown;
//        if (getCooldown() > 0) {
//            float i = ((float) getDefaultCooldown() / getCooldown());
//            float e = ((float) getCooldown() / getDefaultCooldown());
//            if (explodeCooldown >= Mth.clamp(0.5F + e, 0.1F, 1F)) inverse = true;
//            if (explodeCooldown == 0) inverse = false;
//            if (inverse) {
//                explodeCooldown = Mth.clampedLerp(0, 1, explodeCooldown - Math.max(0.01F, ((float) getDefaultCooldown() / getCooldown()) * 0.025F ));
//            } else {
//                explodeCooldown = Mth.clampedLerp(0, 1, explodeCooldown + Math.max(0.01F, ((float) getDefaultCooldown() / getCooldown()) * 0.025F ));
//            }
//        } else {
//            if (explodeCooldown == 0) inverse = false;
//            explodeCooldown = 0;
//        }
        if (level().isClientSide())
            cooldownTick();
    }

    /**
     * only ticks on the client side.
     */
    protected void cooldownTick() {
        if (getCooldown() > 0 || explodeCooldownO > 0) explodeCooldownO = explodeCooldown;
        if (getCooldown() > 0) {
//            float i = ((float) getDefaultCooldown() / getCooldown());
            float e = ((float) getCooldown() / getDefaultCooldown());
            if (explodeCooldown >= Mth.clamp(0.5F + e, 0.1F, 1F)) inverse = true;
            if (explodeCooldown == 0) inverse = false;
            if (inverse) {
                explodeCooldown = Mth.clampedLerp(0, 1, explodeCooldown - Math.max(0.01F, ((float) getDefaultCooldown() / getCooldown()) * 0.025F ));
            } else {
                explodeCooldown = Mth.clampedLerp(0, 1, explodeCooldown + Math.max(0.01F, ((float) getDefaultCooldown() / getCooldown()) * 0.025F ));
            }
        } else {
            if (explodeCooldown == 0) inverse = false;
            explodeCooldown = 0;
        }
    }

    @Override
    public InteractionResult secondaryResult(Player player, ItemStack stack) {
        if (getCooldown() <= 0) {
            setManuallyActivated(!isManuallyActivated());
            if (isManuallyActivated()) {
                playSound(SoundEvents.FLINTANDSTEEL_USE);
            } else {
                playSound(SoundEvents.FIRE_EXTINGUISH);
            }
            setActTick(getDefaultDelay());
        } else {
            player.displayClientMessage(Component.translatableWithFallback(FWIds.Entity.bombardMintCooldown, "%s is on cooldown.", getName()), true);
            playSound(FWSounds.BUZZER.get());
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (isPrimed()) explode(getExplodeAttackDamage());
        super.die(source);
    }

    @Override public void fuseSound() { }

    @Override public void performAttack(double damage) { }
    @Override public double getExplodeAttackDamage() { return 180; }

    @Override public void explode(double damage) {
        if (!isTamed()) AbstractPotBlock.setOccupied(this, level(), false);
        setPlantAlive(isTamed());
        setManuallyActivated(false);
        setPrimed(false);
        setCooldown(getDefaultCooldown());
        spawnLingeringCloud();
    }

    @Override
    public void spawnLingeringCloud() {
        Collection<MobEffectInstance> collection = getActiveEffects();
        if (!collection.isEmpty()) {
            AreaEffectCloud areaeffectcloud = new AreaEffectCloud(level(), getX(), getY(), getZ());
            areaeffectcloud.setRadius(2.5F);
            areaeffectcloud.setRadiusOnUse(-0.5F);
            areaeffectcloud.setWaitTime(10);
            areaeffectcloud.setDuration(areaeffectcloud.getDuration() / 2);
            areaeffectcloud.setRadiusPerTick(-areaeffectcloud.getRadius() / (float)areaeffectcloud.getDuration());

            for(MobEffectInstance mobeffectinstance : collection) {
                areaeffectcloud.addEffect(new MobEffectInstance(mobeffectinstance));
            }

            level().addFreshEntity(areaeffectcloud);
        }
    }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig()
//                .action(isManuallyActivated() || !isTamed() ? 20 : 200, 20, 20)
                .action(40, 20, 20)
                .actionPredicate(DefaultActionPredicates.attackingPlant)
                ;
    }

//    @Override public boolean canUseActionGoal(Entity target) { return false; }

//    @Override
//    public void preAction() {
//
//    }

    @Override
    public void performAction(double damage) {
        explode(getExplodeAttackDamage());
    }

//    @Override
//    public void postActionTick() {
//
//    }
//
//    @Override
//    public void resetAction() {
//
//    }

    protected void genericExplode(double radius, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch, boolean surviveTamed) {
        genericExplode(radius, radius, radius, type, damage, null, sound, vol, pitch, surviveTamed);
    }

    protected void genericExplode(double radius, ResourceKey<DamageType> type, float damage, MobEffectInstance effectInstance, Supplier<SoundEvent> sound, float vol, float pitch, boolean surviveTamed) {
        genericExplode(radius, radius, radius, type, damage, effectInstance, sound, vol, pitch, surviveTamed);
    }

    protected void genericExplode(double rX, double rY, double rZ, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch, boolean surviveTamed) {
        genericExplode(rX, rY, rZ, type, damage, null, sound, vol, pitch, surviveTamed);
    }

    protected void genericExplode(double rX, double rY, double rZ, ResourceKey<DamageType> type, float damage, MobEffectInstance effectInstance, Supplier<SoundEvent> sound, float vol, float pitch, boolean surviveTamed) {
        if (!level().isClientSide) {
            if (!isTamed() || !surviveTamed) {
                dead = true;
                discard();
            }
            playSound(sound.get(), vol, pitch);
            List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(rX, rY, rZ), c -> MobUtil.canHitTarget(this, getTarget()));
            for (LivingEntity target : list)
                if (MobUtil.canHitTarget(this, target)) {
                    MobUtil.customHurt(target, type, this, damage);
                    if (effectInstance != null) {
                        target.addEffect(effectInstance);
                    }

                    double d5 = target.getX() - getX();
                    double d7 = target.getEyeY() - getY();
                    double d9 = target.getZ() - getZ();

                    double d10 = damage * 0.0045;
                    double d11;
                    if (target instanceof LivingEntity) {
                        d11 = ProtectionEnchantment.getExplosionKnockbackAfterDampener(target, d10);
                    } else {
                        d11 = d10;
                    }

                    d5 *= d11;
                    d7 *= d11;
                    d9 *= d11;

                    Vec3 vec31 = new Vec3(d5, d7, d9);
                    target.setDeltaMovement(target.getDeltaMovement().add(vec31));
                }
        }
    }

    protected void genericAttack(double radius, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch) {
        genericAttack(radius, radius, radius, type, damage, null, sound, vol, pitch);
    }

    protected void genericAttack(double radius, ResourceKey<DamageType> type, float damage, MobEffectInstance effectInstance, Supplier<SoundEvent> sound, float vol, float pitch) {
        genericAttack(radius, radius, radius, type, damage, effectInstance, sound, vol, pitch);
    }

    protected void genericAttack(double rX, double rY, double rZ, ResourceKey<DamageType> type, float damage, MobEffectInstance effectInstance, Supplier<SoundEvent> sound, float vol, float pitch) {
        if (!level().isClientSide) {
            playSound(sound.get(), vol, pitch);
            List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(rX, rY, rZ), c -> MobUtil.canHitTarget(this, getTarget()));
            for (LivingEntity target : list)
                if (MobUtil.canHitTarget(this, target)) {
                    MobUtil.customHurt(target, type, this, damage);
                    if (effectInstance != null) {
                        target.addEffect(effectInstance);
                    }
//                    if (getOwnerUUID() != null) {
//                        target.setLastHurtByPlayer(level().getPlayerByUUID(getOwnerUUID()));
//                    }

//                    double d5 = getX() - target.getX();
//                    double d7 = getEyeY() - target.getY();
//                    double d9 = getZ() - target.getZ();
                    double d5 = target.getX() - getX();
                    double d7 = target.getEyeY() - getY();
                    double d9 = target.getZ() - getZ();

                    double d10 = damage * 0.045;
                    double d11;
                    if (target instanceof LivingEntity) {
                        d11 = ProtectionEnchantment.getExplosionKnockbackAfterDampener(target, d10);
                    } else {
                        d11 = d10;
                    }

                    d5 *= d11;
                    d7 *= d11;
                    d9 *= d11;

                    Vec3 vec31 = new Vec3(d5, d7, d9);
                    target.setDeltaMovement(target.getDeltaMovement().add(vec31));
                }
        }
    }
}
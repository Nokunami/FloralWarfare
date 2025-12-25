package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.plantTypes.IExplodingPlant;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantDefendAttackGoal;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public abstract class AbstractExplodingPlant extends BasePlant implements IExplodingPlant {
    private static final EntityDataAccessor<Boolean> IS_PRIMED = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> FUSE_TIME = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TIME_TO_EXPLODE = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLOSION_COOLDOWN = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXPLOSION_COOLDOWN_DEFAULT = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> MANUAL_ACT = SynchedEntityData.defineId(AbstractExplodingPlant.class, EntityDataSerializers.BOOLEAN);
    public boolean hasExploded = false;
    public int explosionRadius = 3;
    public int tickPrime = 40;

    public AbstractExplodingPlant(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        explodeGoals();
    }

    @Override
    public void targetingGoals() {
        if (!isPlantSleeping()) {
            targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
            targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
            targetSelector.addGoal(3, (new HurtByTargetGoal(this)).setAlertOthers(BasePlant.class));
        }
        targetSelector.addGoal(1, new PlantDefendAttackGoal(this, false, (entity) -> MobUtil.isValidAttackTarget(this, entity)));
        targetSelector.addGoal(2, new PlantDefendAttackGoal(this, false));
    }

    protected void explodeGoals() { }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_PRIMED, false);
        this.entityData.define(FUSE_TIME, 0);
        this.entityData.define(TIME_TO_EXPLODE, 0);
        this.entityData.define(EXPLOSION_COOLDOWN, 0);
        this.entityData.define(EXPLOSION_COOLDOWN_DEFAULT, 100);
        this.entityData.define(MANUAL_ACT, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putByte("ExplosionRadius", (byte)this.explosionRadius);
        tag.putBoolean("Primed", isPrimed());
        tag.putInt("FuseTime", getFuseTime());
        tag.putInt("ExplodeTime", getExplodeTime());
        tag.putInt("ExplosionCooldown", getExplosionCooldown());
        tag.putInt("DefaultExplosionCooldown", getDefaultExplosionCooldown());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("ExplosionRadius", 99)) {
            this.explosionRadius = tag.getByte("ExplosionRadius");
        }
        setPrimed(tag.getBoolean("Primed"));
        setFuseTime(tag.getInt("FuseTime"));
        setExplodeTime(tag.getInt("ExplodeTime"));
        setExplosionCooldown(tag.getInt("ExplosionCooldown"));
        setDefaultExplosionCooldown(tag.getInt("DefaultExplosionCooldown"));
    }

    @Override
    public void tick() {
        super.tick();
        if (getExplosionCooldown() > 0) setExplosionCooldown(getExplosionCooldown() - 1);
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (this.isPrimed() || this.tickPrime > 0) explode(getAttackDamage());
        super.die(source);
    }

    @Override
    public boolean isPrimed() { return this.entityData.get(IS_PRIMED); }
    @Override
    public void setPrimed(boolean primed) { this.entityData.set(IS_PRIMED, primed); }

    @Override
    public int getFuseTime() { return entityData.get(FUSE_TIME); }
    @Override
    public void setFuseTime(int fuse) { entityData.set(FUSE_TIME, fuse); }

    @Override
    public int getExplodeTime() { return entityData.get(TIME_TO_EXPLODE); }
    @Override
    public void setExplodeTime(int tick) { entityData.set(TIME_TO_EXPLODE, tick); }

    @Override
    public int getExplosionCooldown() { return entityData.get(EXPLOSION_COOLDOWN); }
    @Override
    public void setExplosionCooldown(int time) { entityData.set(EXPLOSION_COOLDOWN, time); }

    @Override
    public int getDefaultExplosionCooldown() {
        return entityData.get(EXPLOSION_COOLDOWN_DEFAULT);
    }

    @Override
    public void setDefaultExplosionCooldown(int time) {
        entityData.set(EXPLOSION_COOLDOWN_DEFAULT, time);
    }

    @Override
    public boolean isManuallyActivated() { return entityData.get(MANUAL_ACT); }
    @Override
    public void setManuallyActivated(boolean activated) { entityData.set(MANUAL_ACT, activated); }

    @Override
    public int getAttackInterval() { return 0; }

    @Override
    public void fuseSound() { }

    @Override
    public void performAttack(double damage) { }

    @Override
    public double getExplodeAttackDamage() { return 180; }

    @Override
    public void explode(double damage) { }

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
    public ActionProperties actConfig() {
        return new ActionProperties();
    }

    protected void genericExplode(double radius, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch, boolean surviveTamed) {
        genericExplode(radius, radius, radius, type, damage, sound, vol, pitch, surviveTamed);
    }

    protected void genericExplode(double rX, double rY, double rZ, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch, boolean surviveTamed) {
        sendParticlesEvent();
        if (!level().isClientSide) {
            if (!isTame() && surviveTamed) {
                dead = true;
                discard();
            }
            if (!hasExploded) {
                playSound(sound.get(), vol, pitch);
                List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(rX, rY, rZ), c -> MobUtil.canHitTarget(this, getTarget()));
                for (LivingEntity target : list)
                    if (MobUtil.canHitTarget(this, target)) {
                        MobUtil.customHurt(target, type, this, damage);
                        hasExploded = true;
                    }
            }
        }
    }

    protected void genericAttack(double radius, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch) {
        genericAttack(radius, radius, radius, type, damage, sound, vol, pitch);
    }

    protected void genericAttack(double rX, double rY, double rZ, ResourceKey<DamageType> type, float damage, Supplier<SoundEvent> sound, float vol, float pitch) {
        sendParticlesEvent();
        if (!level().isClientSide) {
            playSound(sound.get(), vol, pitch);
            List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(rX, rY, rZ), c -> MobUtil.canHitTarget(this, getTarget()));
            for (LivingEntity target : list)
                if (MobUtil.canHitTarget(this, target)) {
                    MobUtil.customHurt(target, type, this, damage);
                    hasExploded = true;
                }
        }
    }
}
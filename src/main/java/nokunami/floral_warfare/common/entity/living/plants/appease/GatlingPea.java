package nokunami.floral_warfare.common.entity.living.plants.appease;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.IUpgradePlant;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

public class GatlingPea extends AbstractPeashooter implements IUpgradePlant {
    public static final EntityDataAccessor<Integer> GATLING = SynchedEntityData.defineId(GatlingPea.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Boolean> GATLING_MODE = SynchedEntityData.defineId(GatlingPea.class, EntityDataSerializers.BOOLEAN);

    public GatlingPea(EntityType<? extends GatlingPea> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.gatlingPea);
        setShootingInterval(3);
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.6F;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(GATLING, 0);
        entityData.define(GATLING_MODE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Gatling", getGatling());
        tag.putBoolean("GatlingMode", isGatlingMode());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setGatling(tag.getInt("Gatling"));
        setGatlingMode(tag.getBoolean("GatlingMode"));
    }

    public int getGatling() { return entityData.get(GATLING); }
    public void setGatling(int amount) { entityData.set(GATLING, amount); }

    public void addGatling(int amount) {
        if (!isGatlingMode()) setGatling(getGatling() + amount);
    }

    public boolean isGatlingMode() { return entityData.get(GATLING_MODE); }
    public void setGatlingMode(boolean mode) { entityData.set(GATLING_MODE, mode); }

    @Override
    public boolean getChamberPersistence() {
        return isGatlingMode();
    }

    @Override
    public void tick() {
        super.tick();
        if (getGatling() >= 10) {
            setShotAmount(40);
            setGatling(0);
            setGatlingMode(true);
        }
        if (getShotAmount() <= 0) {
            setGatlingMode(false);

        }
        setDefaultShotAmount(isGatlingMode() ? 80 : 4);
    }

    @Override
    public void animationTick() {
        super.animationTick();
//        actionAnim2.animateWhen((isGatlingMode() && (shouldAttackOnSight() || isAggressive())) && isPlantAlive(), tickCount);
//        actionAnim3.animateWhen((shouldAttackOnSight() ? !isGatlingMode() : isGatlingMode() && !isAggressive()) && isPlantAlive(), tickCount);
        actionAnim2.animateWhen(isGatlingMode() && isPlantAlive() && (shouldAttackOnSight() || isAggressive()), tickCount);
        actionAnim3.animateWhen(!isGatlingMode() || (isGatlingMode() && !shouldAttackOnSight() && !isAggressive() || !isPlantAlive()), tickCount);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, 30, 40);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 2, 3.5);
    }

    @Override
    public EntityType<?> getPreUpgradePlant() {
        return FWEntityTypes.REPEATER.get();
    }

    @Override
    public EntityType<?> getUpgradedPlant() {
        return FWEntityTypes.GATLING_PEA.get();
    }

    @Override
    public void performRangedAttack(double damage) {
        PeaProjectile pea = new PeaProjectile(FWEntityTypes.PEA.get(), this, level());
        pea.setKnockback(0);
        pea.setPierceLevel((byte) 0);
        pea.shootPea(this, getPeaType(), isGatlingMode() ? 2 : 1, damage * (isGatlingMode() ? 3 : 1));
        level().addFreshEntity(pea);
        if (random.nextIntBetweenInclusive(0, 3) == 2) addGatling(1);
    }

    @Override
    public ActionProperties actConfig() {
//        return super.actConfig().actInterval(isGatlingMode() ? (int) Math.max(getHealth() / getMaxHealth() * 5, 1) : 5).actStatus(isGatlingMode());
        return new ActionProperties().actionDelay(16, 10, 20).actInterval((isGatlingMode() ? 3 : 6)).actStatus(isGatlingMode());
    }

    @Override
    public void playAttackSound() {
        if (isGatlingMode()) {
            this.playSound(FWSounds.GATLING_PEA_SHOT.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
        } else {
            super.playAttackSound();
        }
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
//        addGatling(1);
        addGatling(4);
        amount = isGatlingMode() ? amount / 2 : amount;
        return super.hurt(source, amount);
    }

    @Override
    public boolean killedEntity(@NotNull ServerLevel level, @NotNull LivingEntity entity) {
//        addGatling(1);
        addGatling(8);
        return super.killedEntity(level, entity);
    }
}

package nokunami.floral_warfare.common.entity.plants.basic.enlighten;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ActionInterval;
import nokunami.floral_warfare.api.common.plantTypes.ISolarPower;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.PlantAttributeValues;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.projectile.special.SolarPeaProjectile;
import nokunami.floral_warfare.common.registries.FWAttributes;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;

import static nokunami.floral_warfare.api.common.SunSpawner.spawnSun;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.api.util.MobUtil.tamedStat;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class SolarPea extends AbstractPeashooter implements ISolarPower {
    private static final EntityDataAccessor<Boolean> LOBBING_MODE = SynchedEntityData.defineId(SolarPea.class, EntityDataSerializers.BOOLEAN);
    private final TargetingConditions targetConditions = TargetingConditions
            .forCombat()
            .range(getFollowRange())
            .selector(e -> e != getTarget() && (TargetUtil.isSeenAsEnemyByPlant(this, e) || isAngryAt(e)));

    public AnimationState hideHalosAnim = new AnimationState(), revealHalosAnim = new AnimationState();

    public SolarPea(EntityType<? extends SolarPea> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.35)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 28.0D)
                .add(FWAttributes.SOLAR_BANK.get(), 8)
                .add(FWAttributes.ACCUMULATION_TIME.get())
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(LOBBING_MODE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("LobbingMode", isLobbingMode());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setLobbingMode(tag.getBoolean("LobbingMode"));
    }

    public boolean isLobbingMode() { return entityData.get(LOBBING_MODE); }
    public void setLobbingMode(boolean lob) { entityData.set(LOBBING_MODE, lob); }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setVerticalRange(living -> isLobbingMode() ? getFollowRange() / 2 : 4)));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, PlantAttributeValues.normalTamedHealth);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 7);
    }

    @Override
    public PlantInfo plantInfo() {
        return super.plantInfo()
                .setWithConfig(plantInfoConfig().solarPea);
    }

    @Override public boolean secondaryInteract(Player player, ItemStack stack) {
        return !aggroTriggers(stack) && player.isSecondaryUseActive();
    }
    @Override public InteractionResult secondaryResult(Player player, ItemStack stack) {
        setLobbingMode(!isLobbingMode());
        return InteractionResult.SUCCESS;
    }

    @Override
    public void animationTick() {
        super.animationTick();
        hideHalosAnim.animateWhen(!isLobbingMode() || !canPerformActions(), tickCount);
        revealHalosAnim.animateWhen(isLobbingMode() && canPerformActions(), tickCount);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actStatus(true)
                .action(mob -> {
                    int i = isLobbingMode() ? 87 : 37;
                    int post = isLobbingMode() ? 25 : 15;
                    return new ActionInterval(i, 15, post);
                })
                ;
    }

    @Override
    public void performAction(double damage) {
//        double distance1 = getTarget() != null ? distanceTo(getTarget()) : 10;
//        SolarPeaProjectile.defaultPea(this, level(), damage, isLobbingMode(), distance1);
//        if (isLobbingMode()) {
//            var list = level().getNearbyEntities(LivingEntity.class, targetConditions, this, getBoundingBox().inflate(getFollowRange(), 4, getFollowRange()));
//            list.sort(Comparator.comparingDouble(e -> getFollowRange() - e.distanceTo(this)));
//            for (int i = 0; i < list.size(); i++) if (i < 2) SolarPeaProjectile.defaultPea(this, level(), damage, isLobbingMode(), distance1, list.get(i));
//        }
        SolarPeaProjectile.defaultPea(this, level(), damage);
        if (isLobbingMode()) {
            var list = level().getNearbyEntities(LivingEntity.class, targetConditions, this, getBoundingBox().inflate(getFollowRange(), 4, getFollowRange()));
            list.sort(Comparator.comparingDouble(e -> getFollowRange() - e.distanceTo(this)));
            for (int i = 0; i < list.size(); i++) if (i < 2) SolarPeaProjectile.defaultPea(this, level(), damage, list.get(i));
        }
    }

    @Override
    public boolean killedEntity(@NotNull ServerLevel level, @NotNull LivingEntity entity) {
        spawnSun(this, entity.position(), isLobbingMode() ? 1 : 2).deductSolarBank(false).spawnSun();
        return super.killedEntity(level, entity);
    }

    @Override public SolarBank getBank() { return SolarBank.instance(this); }

    @Override
    public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) {
        super.saveToPacketTag(stack, tag, isTamed, isBaby);
        SolarBank.saveToPacket(this, tag, isTamed, isBaby);
        if (isLobbingMode()) tag.putBoolean("LobbingMode", true);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        SolarBank.loadFromPacket(this, tag);
        setLobbingMode(tag.contains("LobbingMode"));
    }
}
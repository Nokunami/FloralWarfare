package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.plantTypes.IHealerPlant;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.HealingSunOrb;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.goal.plants.HealTargetedGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.HealerSeekGoal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class Curendula extends BasePlant implements IHealerPlant {
    private static final EntityDataAccessor<Integer> SOLAR_BANK = SynchedEntityData.defineId(Curendula.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ACCUMULATE_TICK = SynchedEntityData.defineId(Curendula.class, EntityDataSerializers.INT);
    public int particleType = 0;
    public int defaultHealTick = 120;
    protected List<LivingEntity> list = new ArrayList<>();
    @Nullable
    public LivingEntity healingTarget;

    public Curendula(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.curendula);
        setActTick(getDefaultHealTick());
    }

    @Override
    public void spawnWithPersonality() {
        if (Mth.randomBetween(random, 0, 5) > 1) {
            Personality.setRandomPositive(this);
        } else {
            Personality.setRandom(this);
        }
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new HealTargetedGoal<>(this));
        goalSelector.addGoal(1, new AccumulateSolarBankGoal<>(this, 800));
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new HealerSeekGoal<>(this, BasePlant.class, true, MobUtil::validReviveTarget));
        targetSelector.addGoal(1, new HealerSeekGoal<>(this, LivingEntity.class, true, (e) -> MobUtil.validEffectTarget(e, MobEffectCategory.HARMFUL) && !(MobUtil.isValidAttackTarget(this, e) || MobUtil.isTargetingFriendly(e))));
        targetSelector.addGoal(2, new HealerSeekGoal<>(this, BasePlant.class, true, MobUtil::validHealTarget));
    }

    @Override
    public void makeParticles() {
        if (particleType == 1) ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLASH, this, UniformInt.of(1, 3));
        super.makeParticles();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SOLAR_BANK, 0);
        entityData.define(ACCUMULATE_TICK, 800);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulateTick", getAccumulateTick());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setSolarBank(tag.getInt("SolarBank"));
        setAccumulateTick(tag.getInt("AccumulateTick"));
    }

    @Override
    public void tick() {
        super.tick();

        float f = getActTick() < getAnimDelay() ? 1 : -2;
        brightnessLayerO = brightnessLayer;
        brightnessLayer = Mth.clamp(brightnessLayer + (f / (getAnimDelay())), 0, 1);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy));
    }

    @Override
    public int getDefaultHealTick() { return defaultHealTick; }

    @Override
    public int getMaxSolarBank() { return 64; }

    @Override
    public int getSolarBank() { return entityData.get(SOLAR_BANK); }
    @Override
    public void setSolarBank(int solarBank) { entityData.set(SOLAR_BANK, solarBank); }

    @Override
    public int getAccumulateTick() { return entityData.get(ACCUMULATE_TICK); }

    @Override
    public void setAccumulateTick(int accumulateTick) { entityData.set(ACCUMULATE_TICK, accumulateTick); }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, 10, 20);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 3, 4);
    }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
        tag.putInt("SolarBank", getSolarBank());
        tag.putInt("AccumulateTick", getAccumulateTick());
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("SolarBank")) setSolarBank(tag.getInt("SolarBank"));
        if (tag.contains("AccumulateTick")) setAccumulateTick(tag.getInt("AccumulateTick"));
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        if ((itemStack.is(FWItems.SUN.get()) || itemStack.is(FWItems.SUN_POUCH.get())) && getHealth() >= getMaxHealth() && getSolarBank() < 64) {
            playSound(FWSounds.COLLECT_SUN.get(), 1, 0.9F);
            setSolarBank(getSolarBank() + 1);
            if (!player.getAbilities().instabuild) {
                if (itemStack.is(FWItems.SUN_POUCH.get())) {
                    SunPouchItem.removeSun(itemStack, 1);
                } else {
                    itemStack.shrink(1);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    public void healTargets() {
        if (this.level() instanceof ServerLevel) {
            HealingSunOrb.spawnSun((ServerLevel) level(), position(), this);
            setSolarBank(getSolarBank() - 1);
        }
    }

    public void clearEffects() {
        for (LivingEntity mob : getSearchTarget()) {
            Iterator<MobEffectInstance> itr = mob.getActiveEffectsMap().values().iterator();
            while (itr.hasNext()) {
                MobEffectInstance effect = itr.next();
                if (effect.getEffect().getCategory() == MobEffectCategory.HARMFUL) {
                    mob.effectsDirty = true;
                    if (!mob.level().isClientSide) {
                        effect.getEffect().removeAttributeModifiers(mob, mob.getAttributes(), effect.getAmplifier());
                        if (mob instanceof ServerPlayer player) player.connection.send(new ClientboundRemoveMobEffectPacket(player.getId(), effect.getEffect()));
                    }
                    setSolarBank(getSolarBank() - 1);
                    itr.remove();
                }
            }
        }
    }

    public void reviveTargets() {
        if (getHealingTarget() instanceof BasePlant plant) {
            ModParticleUtil.particleSpawner(level(), plant.position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 5));
            if (plant.getDeathTime() > 2400) {
                setSolarBank(getSolarBank() - 5);
                plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 1));
                plant.revivePlant((float) ((plant.getMaxHealth() / 10) + getAttributeValue(Attributes.ATTACK_DAMAGE)));
            } else {
                setSolarBank(getSolarBank() - 1);
                plant.setDeathTime(plant.getDeathTime() + 200);
            }
        }
    }

    @Override
    public boolean isHealingPaused() {
        return getSolarBank() <= 0 || getSearchTarget().isEmpty();
    }

    @Override
    public List<LivingEntity> getSearchTarget() {
        return list;
    }

    @Override
    public @Nullable LivingEntity getHealingTarget() {
        return healingTarget;
    }

    @Override
    public void setHealingTarget(@Nullable LivingEntity healingTarget) {
        this.healingTarget = healingTarget;
    }

    public boolean targetsForHeal() {
        return getSearchTarget().stream().anyMatch(e -> e instanceof BasePlant && MobUtil.isEntityHurt(e));
    }

    @Override
    public boolean targetsForEffect() {
        Predicate<LivingEntity> predicate = e -> e.getActiveEffects().stream().anyMatch(m -> m.getEffect().getCategory().equals(MobEffectCategory.HARMFUL)) /*&& (e instanceof Mob m && m.getTarget() != this)*/;
        return getSearchTarget().stream().anyMatch(predicate);
    }

    @Override
    public boolean targetsForRevive() {
        Predicate<LivingEntity> predicate = e -> e instanceof BasePlant p && !p.isPlantAlive() && p.getTarget() != this;
        return getSearchTarget().stream().anyMatch(predicate) && getSolarBank() >= 7;
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().actStatus(true).animDelay(15).actionDelay(120);
    }
}
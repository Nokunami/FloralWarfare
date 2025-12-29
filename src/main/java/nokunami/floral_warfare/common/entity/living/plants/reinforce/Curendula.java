package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.PlantSupportGoal;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.NearestSupportGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import org.jetbrains.annotations.Nullable;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class Curendula extends AbstractSupportPlant {

    public Curendula(EntityType<? extends AbstractSupportPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.curendula);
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
        goalSelector.addGoal(0, new PlantSupportGoal<>(this));
        goalSelector.addGoal(1, new AccumulateSolarBankGoal<>(this, 800));
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new NearestSupportGoal<>(this, BasePlant.class, true, MobUtil::validReviveTarget));
        targetSelector.addGoal(1, new NearestSupportGoal<>(this, LivingEntity.class, true, (e) -> MobUtil.validEffectTarget(e, MobEffectCategory.HARMFUL) && !(MobUtil.isValidAttackTarget(this, e) || MobUtil.isTargetingFriendly(e))));
        targetSelector.addGoal(2, new NearestSupportGoal<>(this, BasePlant.class, true, MobUtil::validHealTarget));
    }

    @Override
    public void makeParticles() {
        if (particleType == 1) ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLASH, this, UniformInt.of(1, 3));
        super.makeParticles();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        supportList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy) || e instanceof BasePlant || e instanceof Player);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, 20, 30);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 3, 4);
    }

    @Override public boolean requestForSun() { return getSupportTarget() != null && getSolarBank() < 20; }

    public void healTargets() {
        if (this.level() instanceof ServerLevel) {
            if (getSolarBank() > 0) {
                PlantHealingSunOrb.spawnSun((ServerLevel) level(), position(), this, true, 0.025 + (getAttackDamage() / 4));
                setSolarBank(getSolarBank() - 1);
            }
        }
    }

    public void clearEffects() {
        for (LivingEntity mob : getSearchTarget()) {
            Iterator<MobEffectInstance> itr = mob.getActiveEffectsMap().values().iterator();
            while (itr.hasNext()) {
                MobEffectInstance effect = itr.next();
                if (effect.getEffect().getCategory() == MobEffectCategory.HARMFUL && getSolarBank() > 0) {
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
        if (getSupportTarget() instanceof BasePlant plant) {
            ModParticleUtil.particleSpawner(level(), plant.position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 5));
            if (plant.getSwoonTime() > 2400 && getSolarBank() > 5) {
                setSolarBank(getSolarBank() - 5);
                plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 1));
                plant.revivePlant((float) ((plant.getMaxHealth() / 10) + getAttributeValue(Attributes.ATTACK_DAMAGE)));
            } else if (getSolarBank() > 0) {
                setSolarBank(getSolarBank() - 1);
                plant.setSwoonTime(plant.getSwoonTime() + 200);
            }
        }
    }

    @Override public boolean isAbleToSupport() { return super.isAbleToSupport() && !getSearchTarget().isEmpty(); }

    @Override public boolean shouldPathToTarget() { return !isRooted() && !isOrderedToSit() && getSolarBank() > 0; }

    @Override public boolean targetsForHeal() { return getSearchTarget().stream().anyMatch(e -> e instanceof AbstractPlant plant && plant.isPlantAlive() && MobUtil.isEntityHurt(e)) && getSolarBank() > 0 && super.targetsForHeal(); }

    @Override
    public boolean targetsForEffect() {
        Predicate<LivingEntity> predicate = e -> e.getActiveEffects().stream().anyMatch(m -> m.getEffect().getCategory().equals(MobEffectCategory.HARMFUL)) /*&& (e instanceof Mob m && m.getTarget() != this)*/;
        return getSearchTarget().stream().anyMatch(predicate) && super.targetsForEffect();
    }

    @Override
    public boolean targetsForRevive() {
        Predicate<LivingEntity> predicate = e -> e instanceof BasePlant p && !p.isPlantAlive() && p.getTarget() != this;
        return getSearchTarget().stream().anyMatch(predicate) && getSolarBank() >= 7 && super.targetsForRevive();
    }

    @Override public ActionProperties actConfig() { return new ActionProperties().actStatus(true).animDelay(15).actionDelay(60); }
}
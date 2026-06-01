package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.FWParticleUtil;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.NearestSupportGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWEffects;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class Curendula extends AbstractSupportPlant {
    protected List<LivingEntity> supportList = new ArrayList<>();

    public Curendula(EntityType<? extends AbstractSupportPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public void spawnWithPersonality() {
        if (Mth.randomBetween(random, 0, 5) > 1) {
            Personality.setRandomPositive(this);
        } else {
            Personality.setRandom(this);
        }
    }

//    @Override
//    protected void registerGoals() {
//        super.registerGoals();
//        goalSelector.addGoal(2, new PlantSupportGoal<>(this));
//        goalSelector.addGoal(3, new AccumulateSolarBankGoal<>(this));
//    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new NearestSupportGoal<>(this, BasePlant.class, true, MobUtil::validReviveTarget));
        targetSelector.addGoal(1, new NearestSupportGoal<>(this, LivingEntity.class, true, (e) -> MobUtil.validEffectTarget(e, MobEffectCategory.HARMFUL) && !(MobUtil.isValidAttackTarget(this, e) || MobUtil.isTargetingFriendly(e))));
        targetSelector.addGoal(2, new NearestSupportGoal<>(this, BasePlant.class, true, MobUtil::validHealTarget));
    }

    @Override
    public void syncedActions(int id) {
        if (particleType == 1) FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLASH, this, UniformInt.of(1, 3));
        super.syncedActions(id);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 64)
                .add(FWAttributes.ACCUMULATION_TIME.get(), 800)
                ;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        supportList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(16), e -> MobUtil.validEffectTarget(e, MobEffectCategory.HARMFUL) || MobUtil.validReviveTarget(e) || MobUtil.validHealTarget(e));

        if (getSupportTarget() != null) addEffect(new MobEffectInstance(MobEffects.GLOWING, 10));
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, 20, 30);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, 3, 4);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.curendula, PacketCooldown.curendula);
    }

//    @Override public boolean requestForSun() { return getSolarBank() < 20 && super.requestForSun(); }
    @Override public boolean requestForSun() { return getBank().lessThan(20) && super.requestForSun(); }

    public void healTargets() {
        if (this.level() instanceof ServerLevel) {
//            if (getSolarBank() > 0) {
            if (getBank().hasSun()) {
                PlantHealingSunOrb.spawnSun((ServerLevel) level(), position(), this, true, 0.025 + (getAttackDamage() / 4), 1);
//                setSolarBank(getSolarBank() - 1);
                getBank().addSolarBank(-1);
            }
        }
    }

    public void effectTargets() {
        for (LivingEntity mob : getSearchTarget()) {
            Iterator<MobEffectInstance> itr = mob.getActiveEffectsMap().values().iterator();
            while (itr.hasNext()) {
                MobEffectInstance effect = itr.next();
//                if (effect.getEffect().getCategory() == MobEffectCategory.HARMFUL && getSolarBank() > 0) {
                if (effect.getEffect().getCategory() == MobEffectCategory.HARMFUL && getBank().hasSun()) {
                    mob.effectsDirty = true;
                    if (!mob.level().isClientSide) {
                        effect.getEffect().removeAttributeModifiers(mob, mob.getAttributes(), effect.getAmplifier());
                        if (mob instanceof ServerPlayer player) player.connection.send(new ClientboundRemoveMobEffectPacket(player.getId(), effect.getEffect()));
                    }
                    itr.remove();
                }
            }
//            setSolarBank(getSolarBank() - 1);
            getBank().addSolarBank(-1);
            mob.addEffect(new MobEffectInstance(FWEffects.CURENDULAS_BLESSINGS.get(), 60 + (int) Mth.clamp((getAttackDamage() * 4), 0, 100), (int) Mth.clamp(getAttackDamage() / 2, 0, 10), true, false, true));
//            mob.addEffect(new MobEffectInstance(FWEffects.CURENDULAS_BLESSINGS.get(), 60 + (int) (getAttackDamage() * 12), (int) getAttackDamage(), true, false, true));
        }
    }

    public void reviveTargets() {
        if (getSupportTarget() instanceof BasePlant plant) {
            FWParticleUtil.particleSpawner(level(), plant.position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 5));
//            if (plant.getSwoonTime() > 2400 && getSolarBank() > 5) {
            if (plant.getSwoonTime() > 2400 && getBank().moreThan(5)) {
//                setSolarBank(getSolarBank() - 5);
                getBank().addSolarBank(-5);
                plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 1));
                plant.revivePlant((float) ((plant.getMaxHealth() / 10) + getAttributeValue(Attributes.ATTACK_DAMAGE)));
//            } else if (getSolarBank() > 0) {
            } else if (getBank().hasSun()) {
//                setSolarBank(getSolarBank() - 1);
                getBank().addSolarBank(-1);
                plant.setSwoonTime(plant.getSwoonTime() + 200);
            }
        }
    }

    @Override public boolean isAbleToSupport() { return getSupportState() && !getSearchTarget().isEmpty(); }

//    @Override public boolean shouldPathToTarget() { return !isRooted() && !isOrderedToSit() && getSolarBank() > 0 && getOwner() != null && closerThan(getOwner(), getFollowRange() * 0.8); }
    @Override public boolean shouldPathToTarget() { return !isRooted() && !isOrderedToSit() && getBank().hasSun() && getOwner() != null && closerThan(getOwner(), getFollowRange() * 0.8); }

    @Override
    public List<LivingEntity> getSearchTarget() {
        return supportList;
    }

    @Override public boolean targetsForHeal() {
        return getSearchTarget().stream().anyMatch(e -> e instanceof AbstractPlant plant && plant.isPlantAlive() && MobUtil.isEntityHurt(e))/* && getSolarBank() > 0*/ && super.targetsForHeal();
    }

    @Override
    public boolean targetsForEffect() {
//        Predicate<LivingEntity> predicate = e -> e.getActiveEffects().stream().anyMatch(m -> m.getEffect().getCategory().equals(MobEffectCategory.HARMFUL)) && (e instanceof Mob m && m.getTarget() != this);
        Predicate<LivingEntity> predicate = e -> e.getActiveEffects().stream().anyMatch(m -> m.getEffect().getCategory().equals(MobEffectCategory.HARMFUL));
        return getSearchTarget().stream().anyMatch(predicate) && super.targetsForEffect();
    }

    @Override
    public boolean targetsForRevive() {
        Predicate<LivingEntity> predicate = e -> e instanceof BasePlant p && !p.isPlantAlive() && p.getTarget() != this;
        return getSearchTarget().stream().anyMatch(predicate)/* && getSolarBank() >= 7*/ && super.targetsForRevive();
    }

    @Override public ActionConfig actConfig() {
        return new ActionConfig(this)
                .action(40, 15, 25)
                .actStatus(true)
//                .animDelay(15)
//                .actionDelay(30)
                ;
    }
}
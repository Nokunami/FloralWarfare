package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.EffectUtil;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.tag.FWEffectTags;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Predicate;

import static nokunami.floral_warfare.api.util.EffectUtil.effectUtil;
import static nokunami.floral_warfare.api.util.MobUtil.*;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.supportPlant;

public class Curendula extends AbstractSupportPlant {
    protected static final EntityDataAccessor<ItemStack> POTION_STACK = SynchedEntityData.defineId(Curendula.class, EntityDataSerializers.ITEM_STACK);
    protected static final EntityDataAccessor<Boolean> INVERT = SynchedEntityData.defineId(Curendula.class, EntityDataSerializers.BOOLEAN);
    private final Predicate<LivingEntity> VALID_FOR_EFFECT = entity -> (validEffectTarget(entity, MobEffectCategory.HARMFUL) || isValidForCure(entity, FWEffectTags.CURENDULA_ALWAYS_CURE))
            && !entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get());

    public Curendula(EntityType<? extends AbstractSupportPlant> type, Level level) { super(type, level); }

    @Override
    public void spawnWithPersonality() {
        if (Mth.randomBetween(random, 0, 5) > 1) Personality.setRandomPositive(this);
        else Personality.setRandom(this);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 3)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 64)
                .add(FWAttributes.ACCUMULATION_TIME.get(), 400)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(POTION_STACK, ItemStack.EMPTY);
        entityData.define(INVERT, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Invert", invertCondition());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setInvert(tag.getBoolean("Invert"));
    }

    public ItemStack getPotionStack() { return entityData.get(POTION_STACK); }
    public void setPotionStack(ItemStack stack) { entityData.set(POTION_STACK, stack); }

    public boolean invertCondition() { return entityData.get(INVERT); }
    public void setInvert(boolean invert) { entityData.set(INVERT, invert); }

//    public boolean shouldAffect(LivingEntity entity) {
//        List<MobEffectInstance> mobEffects = PotionUtils.getMobEffects(getPotionStack());
//        if (!mobEffects.isEmpty()) {
//
//        }
//        return getPotionStack().isEmpty();
//    }

//    @Override
//    public void supportGoals() {
//        super.supportGoals();
////        goalSelector.addGoal(0, new PlantSupportActionGoal<>(this));
//        goalSelector.addGoal(0, new PlantActionGoal<>(this));
//    }

    @Override
    public void targetingGoals() {
//        targetSelector.addGoal(0, new NearestSupportGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
//                .setTargetType(LivingEntity.class)
//                .setSelectorPredicate(entity -> {
//                    boolean swoonedPlant = entity instanceof AbstractPlant plant && !plant.isPlantAlive();
//                    return getSupportState() && VALID_FOR_EFFECT.test(entity) || swoonedPlant;
//                })
//                .setInvalidatePredicate(entity -> {
////                    if (isTargetingFriendly(entity)) return true;
////                    if (VALID_FOR_EFFECT.test(entity)) return false;
////                    if (entity instanceof AbstractPlant plant) return plant.isPlantAlive();
////                    return isAngryAt(entity);
//                    return validEffectTarget(entity, MobEffectCategory.HARMFUL) && entity.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get()) || isSeenAsEnemy(this, entity);
//                })
//                .setHorizontalRange(8)
//        ));
        targetSelector.addGoal(0, new newPlantNearestTargetGoal<>(this, supportPlant(this)
                .setTargetType(LivingEntity.class)
                .setHorizontalRange(8)
                .setSelectorPredicate(target -> {
                    boolean swoonedPlant = target instanceof AbstractPlant plant && !plant.isPlantAlive();
                    return getSupportState() && VALID_FOR_EFFECT.test(target) || swoonedPlant;
                })
                .setInvalidatePredicate(target -> canPerformActions()
                        && validEffectTarget(target, MobEffectCategory.HARMFUL)
                        && target.hasEffect(FWEffects.CURENDULAS_BLESSINGS.get()) || isSeenAsEnemyByPlant(this, target))
        ));
    }

    @Override
    public void syncedActions(int id) {
        if (id == 1)
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLASH, this, UniformInt.of(1, 3));
            particleUtil(level(), ParticleTypes.FLASH, position()).spread(false, this, UniformInt.of(1, 3));
        super.syncedActions(id);
    }

//    @Override
//    public void aiStep() {
//        super.aiStep();
//        if (getSupportTarget() != null) addEffect(new MobEffectInstance(MobEffects.GLOWING, 10));
//    }

    public boolean isValidForCure(Entity target, TagKey<MobEffect> effectTagKey) {
        return target instanceof LivingEntity living
                && living.getActiveEffects().stream().anyMatch(e -> EffectUtil.is(e.getEffect(), effectTagKey))
                && !(living instanceof Enemy);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, 30);
        tamedStat(this, Attributes.ATTACK_DAMAGE, 4);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .packet(PlantSunCost.curendula, PacketCooldown.curendula);
    }

    @Override public boolean requestForSun() { return getBank().lessThan(32) && super.requestForSun(); }

    @Override public boolean shouldPathToTarget() { return !isRooted() && !isOrderedToSit() && getBank().hasSun() && getOwner() != null && closerThan(getOwner(), getFollowRange() * 0.8); }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
//        if (getSupportTarget() instanceof AbstractPlant plant) {
        if (getAllyTarget() instanceof AbstractPlant plant) {
            if (plant.getSwoonTime() > 2400 && getBank().moreOrEqual(5)) {
                getBank().addSolarBank(-5);
                plant.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 1));
                plant.revivePlant((float) ((plant.getMaxHealth() / 10) + getAttributeValue(Attributes.ATTACK_DAMAGE)));
//                setSupportTarget(null);
                setAllyTarget(null);
            } else if (getBank().hasSun()) {
                getBank().addSolarBank(-1);
                plant.setSwoonTime(plant.getSwoonTime() + 800);
            }
        }
        List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(8), VALID_FOR_EFFECT);
        for (LivingEntity mob : list) {
            getBank().addSolarBank(-1);
            effectUtil(mob, FWEffects.CURENDULAS_BLESSINGS.get()).add(60 + (int) Mth.clamp((getAttackDamage() * 4), 0, 100), (int) Mth.clamp(getAttackDamage() / 2, 0, 10), true, false, true);
        }
    }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .action(40, 15, 25)
                .actStatus(true)
                ;
    }
}
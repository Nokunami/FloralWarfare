package nokunami.floral_warfare.common.entity.plants.basic.reinforce;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWEffects;

import java.util.List;

import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemy;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.supportPlant;

public class Ampliflower extends AbstractSupportPlant {
    public int cheerTick;

    public Ampliflower(EntityType<? extends AbstractSupportPlant> type, Level level) { super(type, level); }

    @Override
    public void spawnWithPersonality() {
        if (Mth.randomBetween(random, 0, 10) > 1) {
            Personality.setRandomPositive(this);
        } else {
            Personality.setRandom(this);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 15)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(FWAttributes.SOLAR_BANK.get(), 24)
                .add(FWAttributes.ACCUMULATION_TIME.get(), 400)
                ;
    }

//    @Override
//    protected void registerGoals() {
//        super.registerGoals();
//        goalSelector.addGoal(2, new PlantSupportActionGoal<>(this, HealerType.SUPPORT_ALL));
//        goalSelector.addGoal(3, new AccumulateSolarBankGoal<>(this));
//    }

//    @Override
//    public void supportGoals() {
//        super.supportGoals();
//        goalSelector.addGoal(0, new PlantSupportActionGoal<>(this));
//    }

    @Override
    public void targetingGoals() {
//        targetSelector.addGoal(0, new NearestSupportGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
//                .setTargetType(LivingEntity.class)
//                .setSelectorPredicate(entity -> getSupportState() && (!entity.hasEffect(FWEffects.FLORAL_CHEER.get()) && (entity instanceof AbstractPlant && !(entity instanceof Ampliflower) || entity instanceof Player && !isSeenAsEnemy(this, entity))))
//                .setInvalidatePredicate(entity -> entity.hasEffect(FWEffects.FLORAL_CHEER.get()) || isSeenAsEnemy(this, entity))
//                .setHorizontalRange(8)
//        ));
        targetSelector.addGoal(0, new newPlantNearestTargetGoal<>(this, supportPlant(this)
                .setTargetType(LivingEntity.class)
                .setHorizontalRange(8)
                .setSelectorPredicate(entity -> getSupportState()
                        && (!entity.hasEffect(FWEffects.FLORAL_CHEER.get())
                        && (entity instanceof AbstractPlant && !(entity instanceof Ampliflower) || entity instanceof Player && !isSeenAsEnemy(this, entity))))
                .setInvalidatePredicate(entity -> entity.hasEffect(FWEffects.FLORAL_CHEER.get()) || isSeenAsEnemy(this, entity))
        ));
    }

    @Override
    public void syncedActions(int id) {
        if (id == 10) {
            cheerTick = 60;
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 4));
            particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(false, this, UniformInt.of(3, 4));
        }
        super.syncedActions(id);
    }

//    @Override
//    public void aiStep() {
//        super.aiStep();
//        if (cheerTick > 0) --cheerTick;
//        if (isAct() && cheerTick == 0) cheerTick = 140;
//        cheerList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy));
//        supportList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy) || e instanceof BasePlant || e instanceof Player);

//        supportList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy));
//    }


    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) {
            if (cheerTick > 0) --cheerTick;
            if (isAct() && cheerTick == 0) cheerTick = 140;
        }
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, 20);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .packet(PlantSunCost.ampliflower, PacketCooldown.ampliflower);
    }

    @Override public double getActionSpeed() { return (int) Mth.clamp(super.getActionSpeed(), 1, 2); }

    @Override public boolean playIdleAnim() { return cheerTick <= 0 && super.playIdleAnim(); }

//    @Override public int getMaxSolarBank() { return 24; }

//    @Override public boolean requestForSun() { return getSolarBank() < 10 && super.requestForSun(); }
    @Override public boolean requestForSun() { return getBank().lessThan(10) && super.requestForSun(); }

//    public void effectTargets() {
//        for (LivingEntity entity : getSearchTarget()) {
////            if (getSolarBank() > 0) {
//            if (getBank().hasSun()) {
////                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200, (int) Mth.clamp(getAttackDamage(), 0, 3), true, false, true));
////                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200 + (int) (getAttackDamage() * 10), (int) getAttackDamage(), true, false, true));
//                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200 + (int) (getAttackDamage() * 10), (int) Mth.clamp(getAttackDamage() * 1.25, 0, 10), true, false, true));
//            }
//        }
//        broadcastSyncedActionsEvent();
////        setSolarBank(getSolarBank() - 1);
//        getBank().addSolarBank(-1);
//    }

//    @Override public List<LivingEntity> getSearchTarget() { return cheerList; }

//    @Override public boolean shouldPathToTarget() { return getSupportTarget() != null && getSupportTarget().closerThan(this, 10); }
    @Override public boolean shouldPathToTarget() { return isTamed() && getOwner() != null && closerThan(getOwner(), 5); }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), this::filter);
        for (LivingEntity entity : list) {
            if (getBank().hasSun()) {
//                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200, (int) Mth.clamp(getAttackDamage(), 0, 3), true, false, true));
//                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200 + (int) (getAttackDamage() * 10), (int) getAttackDamage(), true, false, true));
                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200 + (int) (getAttackDamage() * 10), (int) Mth.clamp(getAttackDamage() * 1.25, 0, 10), true, false, true));
            }
        }
        broadcastSyncedActionsEvent();
//        setSolarBank(getSolarBank() - 1);
        getBank().addSolarBank(-1);
    }

    public boolean filter(LivingEntity entity) {
//        if (entity instanceof Ampliflower) return false;
//        return !isSeenAsEnemy(this, entity);
        return !(isSeenAsEnemy(this, entity) || entity instanceof Ampliflower || entity.hasEffect(FWEffects.FLORAL_CHEER.get()));
    }

    //    @Override public boolean targetsForHeal() { return false; }

//    @Override public boolean targetsForEffect() { return getSolarBank() > 0; }
//    @Override public boolean targetsForEffect() { return getBank().hasSun(); }

//    @Override public boolean targetsForRevive() { return false; }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .action(180, 65, 0)
                .actStatus(true)
//                .animDelay(180)
//                .actionDelay(180)
                ;
    }
}
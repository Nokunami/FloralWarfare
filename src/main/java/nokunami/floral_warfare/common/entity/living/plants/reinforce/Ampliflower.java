package nokunami.floral_warfare.common.entity.living.plants.reinforce;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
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
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.AccumulateSolarBankGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.HealerType;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.NearestSupportGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.support.PlantSupportGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.registries.FWEffects;

import java.util.ArrayList;
import java.util.List;

public class Ampliflower extends AbstractSupportPlant {
    public int cheerTick;
    protected List<LivingEntity> cheerList = new ArrayList<>();

    public Ampliflower(EntityType<? extends AbstractSupportPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.curendula);
    }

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
                .add(Attributes.ATTACK_DAMAGE, 0)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                ;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new PlantSupportGoal<>(this, HealerType.SUPPORT_ALL));
        goalSelector.addGoal(1, new AccumulateSolarBankGoal<>(this, 400));
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(1, new NearestSupportGoal<>(this, AbstractPlant.class, true, e -> true));
        targetSelector.addGoal(2, new NearestSupportGoal<>(this, Player.class, true, e -> !e.isSpectator()));
    }

    @Override
    public void makeParticles() {
        cheerTick = 60;
        ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.HAPPY_VILLAGER, this, UniformInt.of(3, 4));
    }



    @Override
    public void aiStep() {
        super.aiStep();
        if (cheerTick > 0) --cheerTick;
//        if (isAct() && cheerTick == 0) cheerTick = 140;
//        cheerList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy));
        supportList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy));
//        supportList = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), e -> !(e instanceof Enemy) || e instanceof BasePlant || e instanceof Player);
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, 15, 20);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, tamed, 0, 1);
    }

    @Override public double getActionSpeed() { return 1; }

    @Override public boolean playIdleAnim() { return cheerTick <= 0 && super.playIdleAnim(); }

    @Override public int getMaxSolarBank() { return 24; }

    @Override public boolean requestForSun() { return getSupportTarget() != null && getSolarBank() < 10; }

    public void clearEffects() {
        for (LivingEntity entity : getSearchTarget()) {
            if (getSolarBank() > 0) {
//                if (entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200, 1, true, false, true))) {
//                    setSolarBank(getSolarBank() - 1);
//                }
                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 200, (int) Mth.clamp(getAttackDamage(), 0, 3), true, false, true));
            }
        }
//        cheerTick = 100;
        sendParticlesEvent();
        setSolarBank(getSolarBank() - 1);
    }

//    @Override public List<LivingEntity> getSearchTarget() { return cheerList; }

    @Override public boolean shouldPathToTarget() { return getSupportTarget() != null && getSupportTarget().closerThan(this, 10); }

    @Override public boolean targetsForHeal() { return false; }

    @Override public boolean targetsForEffect() { return getSolarBank() > 0; }

    @Override public boolean targetsForRevive() { return false; }

    @Override public ActionProperties actConfig() { return new ActionProperties().actStatus(true).animDelay(180).actionDelay(180); }
}
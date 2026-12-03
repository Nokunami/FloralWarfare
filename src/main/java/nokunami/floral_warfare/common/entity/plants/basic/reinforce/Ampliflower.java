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
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWAttributes;
import nokunami.floral_warfare.common.registries.FWEffects;

import java.util.List;

import static nokunami.floral_warfare.api.util.TargetUtil.isSeenAsEnemyByPlant;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.supportPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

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

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new PlantNearestTargetGoal<>(this, supportPlant(this)
                .setTargetType(LivingEntity.class)
                .setHorizontalRange(8)
                .setSelector(entity -> getSupportState()
                        && (!entity.hasEffect(FWEffects.FLORAL_CHEER.get())
                        && (entity instanceof AbstractPlant && !(entity instanceof Ampliflower) || entity instanceof Player && !isSeenAsEnemyByPlant(this, entity))))
                .setInvalidateTarget(entity -> /*entity.hasEffect(FWEffects.FLORAL_CHEER.get()) || */isSeenAsEnemyByPlant(this, entity) || !getSupportState())
        ));
    }

    @Override
    public void syncedActions(int id) {
        if (id == 10) {
            cheerTick = 60;
            particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(false, this, UniformInt.of(3, 4));
        }
        super.syncedActions(id);
    }

    @Override
    public void tick() {
        if (level().isClientSide()) {
            if (cheerTick > 0) --cheerTick;
            if (isAct() && cheerTick == 0) cheerTick = 140;
        }
        super.tick();
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, 20);
        MobUtil.tamedStat(this, Attributes.ATTACK_DAMAGE, 3);
    }

    @Override
    public PlantInfo plantInfo() {
        return super.plantInfo()
                .setWithConfig(plantInfoConfig().ampliflower)
                ;
    }

    @Override public double getActionSpeed() { return (int) Mth.clamp(super.getActionSpeed(), 1, 2); }

    @Override public boolean playIdleAnim() { return !getActionState().post() && super.playIdleAnim(); }

    @Override public boolean requestForSun() { return getBank().lessThan(10) && super.requestForSun(); }

    @Override public boolean shouldPathToTarget() { return isTamed() && getOwner() != null && closerThan(getOwner(), 5); }

    @Override
    public void performAction(double damage) {
        super.performAction(damage);
        List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, new AABB(blockPosition()).inflate(8), this::filter);
        for (LivingEntity entity : list) {
            if (getBank().hasSun()) {
                entity.addEffect(new MobEffectInstance(FWEffects.FLORAL_CHEER.get(), 800 + (int) (getAttackDamage() * 10), (int) Mth.clamp(getAttackDamage() * 1.25, 0, 10), true, false, true));
            }
        }
        broadcastSyncedActionsEvent();
        getBank().addSolarBank(-1);
    }

    public boolean filter(LivingEntity entity) {
        return !(isSeenAsEnemyByPlant(this, entity) || entity instanceof Ampliflower || entity.hasEffect(FWEffects.FLORAL_CHEER.get()));
    }

    @Override public ActionConfig actConfig() {
        return super.actConfig()
                .actionPredicate((mob, goal) -> canPerformActions() && isAbleToSupport())
                .action(180, 0, 65)
                .actStatus(true)
                ;
    }
}
package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal.Info.info;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class IceShroom extends AbstractExplodingPlant {

    public IceShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setDefaultCooldown(240);
    }

    @Override protected void explodeGoals() {
//        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 18, 8));
        goalSelector.addGoal(0, new ExplodeActionGoal<>(this, info(10, getFollowRange())));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    public void tick() {
        super.tick();
        FWSporeCompat.serverTick(level(), blockPosition(), this, 80, 32, 2);
    }

    @Override
    public void syncedActions(int id) {
//        FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
//        FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
//        FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
        particleUtil(level(), ParticleTypes.SNOWFLAKE, position()).spread(false, this, UniformInt.of(9, 18));
        super.syncedActions(id);
    }

    @Override
    public PlantInfo plantProperties() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().iceShroom)
                .visuallyShake(false);
    }

//    @Override
//    public void fuseSound() { }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        broadcastSyncedActionsEvent();
//        broadcastSyncedAction(plant -> {
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
//        });
        genericExplode(16, FWDamageTypes.WINTER, (float) damage, new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 800, 3), FWSounds.FROZEN, 5, 1, true);
        FWSporeCompat.flashFreeze(blockPosition(), level(), 0.0F, 8);
    }

    @Override
    public double getExplodeAttackDamage() { return 20; }

    @Override
    public void performAttack(double damage) {
        broadcastSyncedActionsEvent();
//        broadcastSyncedAction(plant -> {
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
//            FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
//        });
        genericAttack(8, FWDamageTypes.WINTER, (float) damage, new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 2), FWSounds.FROZEN, 1, 2);
    }

//    @Override
//    public ActionProperties actConfig() {
//        int interval = isTamed() || isManuallyActivated() ? 80 : 20;
//        return super.actConfig()
//                .action(interval, 15, 5)
////                .animDelay(15)
////                .actionDelay(isTamed() || isManuallyActivated() ? 80 : 20)
//                ;
//    }
}
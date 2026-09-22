package nokunami.floral_warfare.common.entity.plants.basic.winter;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodeActionGoal.Info.info;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class IceShroom extends AbstractExplodingPlant {
    public IceShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setDefaultCooldown(240);
    }

    @Override protected void explodeGoals() {
        goalSelector.addGoal(0, new ExplodeActionGoal<>(this, info(10, getFollowRange())));
    }

    @Override
    public void tick() {
        FWSporeCompat.serverTick(level(), blockPosition(), this, 80, 32, 2);
        super.tick();
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().iceShroom)
                .visuallyShake(false)
                .eyeHeight(0.75)
                ;
    }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        particleUtil(level(), ParticleTypes.SNOWFLAKE, position()).spread(true, this, UniformInt.of(9, 18));
//        genericExplode(16, FWDamageTypes.PLANT_FREEZE, (float) damage, new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 800, 3), FWSounds.FROZEN, 5, 1, true);
//        for(Entity hitTarget : getTargetsInRadius(this, 16))
//            if (hitTarget instanceof LivingEntity living) {
//                MobUtil.customHurt(living, FWDamageTypes.PLANT_FREEZE, this, (float) damage);
//                living.setTicksFrozen(Math.max(living.getTicksFrozen() + 140, 0));
//                buffUtil(living, FWBuffStatuses.CHILLED).add(800, 1, false, false);
//                buffUtil(living, FWBuffStatuses.FROZEN).add(200, 1, false, false);
//            }
//        if (!isTamed()) {
//            dead = true;
//            discard();
//        }

        util.setDamageType(FWDamageTypes.PLANT_FREEZE);
        util.setAfterEffects(living -> {
            living.setTicksFrozen(Math.max(living.getTicksFrozen() + 140, 0));
            buffUtil(living, FWBuffStatuses.CHILLED).add(800, 1, false, false);
            buffUtil(living, FWBuffStatuses.FROZEN).add(200, 1, false, false);
        });
        util.setSound(FWSounds.FROZEN);
        util.setSoundVolAndPitch(5, 1);
        util.setDeathAfterBomb(!isTamed());
        util.genericExplode(damage, getBoundingBox().inflate(16), e -> MobUtil.canHitTarget(this, e));
        FWSporeCompat.flashFreeze(blockPosition(), level(), 0.0F, 8);
    }

    @Override
    public double getExplodeAttackDamage() { return 20; }
}
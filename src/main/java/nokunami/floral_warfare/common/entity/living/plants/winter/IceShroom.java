package nokunami.floral_warfare.common.entity.living.plants.winter;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

public class IceShroom extends AbstractExplodingPlant {

    public IceShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.iceShroom);
        setDefaultExplosionCooldown(240);
    }



    @Override
    protected void explodeGoals() {
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 18, 8));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    public void tick() {
        super.tick();
        FWSporeCompat.serverTick(level(), blockPosition(), this, 12);
    }

    @Override
    public void makeParticles() {
        ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(1, 2), random.nextDouble());
        ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 9), random.nextDouble());
        ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.SNOWFLAKE, this, UniformInt.of(6, 7), random.nextDouble());
    }

//    @Override
//    public void fuseSound() { }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        sendParticlesEvent();
        genericExplode(16, FWDamageTypes.WINTER, (float) damage, new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 800, 3), FWSounds.FROZEN, 5, 1, true);
        FWSporeCompat.flashFreeze(blockPosition(), level(), 0.0F, 8);
    }

    @Override
    public double getExplodeAttackDamage() { return 20; }

    @Override
    public void performAttack(double damage) {
        sendParticlesEvent();
        genericAttack(8, FWDamageTypes.WINTER, (float) damage, new MobEffectInstance(FWEffects.CHILLED_EFFECT.get(), 200, 2), FWSounds.FROZEN, 1, 2);
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().animDelay(15).actionDelay(isTamed() || isManuallyActivated() ? 80 : 20);
    }
}
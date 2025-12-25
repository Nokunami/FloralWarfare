package nokunami.floral_warfare.common.entity.living.plants.winter;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.compat.fungalInfectionSpore.FWSporeCompat;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class IceShroom extends AbstractExplodingPlant {

    public IceShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.iceShroom);
        setExplodeTime(10);
    }

    @Override
    protected void explodeGoals() {
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 18, 6));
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
//        sendParticlesEvent();
//        if (!level().isClientSide) {
//            if (!isTame()) {
//                dead = true;
//                discard();
//            }
//            if (!hasExploded) {
//                playSound(FWSounds.FROZEN.get(), 5, 1);
//                List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(8), c -> MobUtil.canHitTarget(this, getTarget()));
//                for (Mob target : list)
//                    if (MobUtil.canHitTarget(this, target)) {
//                        MobUtil.customHurt(target, FWDamageTypes.WINTER, this, (float) damage);
//                        hasExploded = true;
//                    }
//                FWSporeCompat.flashFreeze(blockPosition(), level(), 8);
//            }
//        }
        genericExplode(8, FWDamageTypes.WINTER, (float) damage, FWSounds.FROZEN, 5, 1, true);
        FWSporeCompat.flashFreeze(blockPosition(), level(), 8);
    }

    @Override
    public double getExplodeAttackDamage() {
        return 2;
    }

    @Override
    public void performAttack(double damage) {
        genericAttack(8, FWDamageTypes.WINTER, (float) damage, FWSounds.FROZEN, 1, 2);
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().animDelay(9).actionDelay(80);
    }
}
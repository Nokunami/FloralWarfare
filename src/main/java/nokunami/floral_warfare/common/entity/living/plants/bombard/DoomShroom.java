package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class DoomShroom extends AbstractExplodingPlant {

    public DoomShroom(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.doomShroom);
        setExplodeTime(10);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 8, 12));
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override
    public void tick() {
        super.tick();
//        if (canPerformActions())
//            if (getTarget() != null || getFuseTime() > 0) setFuseTime(Math.max(getFuseTime() + 1, 0));
//        if (getFuseTime() == 1) {
//            playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
//            sendAnimEvent(1);
//        } else if (tickPrime > 18 && !isPrimed()) {
//            setPrimed(true);
//        }
    }

    @Override
    public void makeParticles() {
        level().addParticle(FWParticles.DOOM_CLOUD1.get(), getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    public void fuseSound() {
        playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
    }

    @Override
    public void explode(double damage) {
//        sendParticlesEvent();
//        if (!level().isClientSide) {
//            if (!isTame()) {
//                dead = true;
//                discard();
//            }
//            if (!hasExploded) {
//                CameraShake.cameraShake(level(), position(), 32, 0.1, 120, 60);
//                playSound(FWSounds.DOOM.get(), 5, 1);
//                spawnLingeringCloud();
//                List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(64), c -> MobUtil.canHitTarget(this, getTarget()));
//                for (Mob target : list) {
//                    if (MobUtil.canHitTarget(this, target)) {
//                        MobUtil.customHurt(target, FWDamageTypes.BOMBARD, this, 180);
//                        hasExploded = true;
//                    }
//                }
//            }
//        }
        CameraShake.cameraShake(level(), position(), 32, 0.1, 120, 60);
        genericExplode(64, FWDamageTypes.BOMBARD, (float) damage, FWSounds.DOOM, 5, 1, true);
    }

    @Override
    public void performAttack(double damage) {
//        if (!level().isClientSide) {
//            sendParticlesEvent();
//            playSound(FWSounds.FIRE_PEA_IGNITE.get(), 1, 2);
//            List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(8), c -> MobUtil.canHitTarget(this, getTarget()));
//            for (Mob target : list)
//                if (MobUtil.canHitTarget(this, target)) {
//                    MobUtil.customHurt(target, FWDamageTypes.BOMBARD, this, (float) damage);
//                    hasExploded = true;
//                }
//        }
        CameraShake.cameraShake(level(), position(), 12, 1, 0, 10);
        genericAttack(8, FWDamageTypes.BOMBARD, (float) damage, FWSounds.FIRE_PEA_IGNITE, 1, 2);
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().actionDelay(50);
    }
}

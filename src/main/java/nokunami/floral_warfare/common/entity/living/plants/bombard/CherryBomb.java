package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.List;

public class CherryBomb extends AbstractExplodingPlant {

    public CherryBomb(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.cherryBomb);
        setExplodeTime(10);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 20, 5));
    }

    @Override
    public void tick() {
        super.tick();
//        if (getTarget() != null || getFuseTime() > 0) setFuseTime(Math.max(getFuseTime() + 1, 0));
//        if (getFuseTime() == 1) {
//            playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
//            level().broadcastEntityEvent(this, (byte) 4);
//        } else if (tickPrime > 18 && !isPrimed()) {
//            setPrimed(true);
//        }
    }

    @Override
    public void makeParticles() {
        level().addParticle(ParticleTypes.EXPLOSION_EMITTER, getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    public void fuseSound() {
        playSound(FWSounds.EXPLOSION_FUSE.get(), 2.5F, 1);
    }

    @Override
    public void explode(double damage) {
        sendParticlesEvent();
        if (!level().isClientSide) {
            dead = true;
            discard();
            if (!hasExploded) {
                CameraShake.cameraShake(level(), position(), 12, 1, 0, 10);
                playSound(FWSounds.CHERRY_BOMB_EXPLOSION.get(), 5, 1);
                spawnLingeringCloud();
                List<Mob> list = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(6), c -> MobUtil.canHitTarget(this, getTarget()));
                for (Mob target : list) {
                    if (MobUtil.canHitTarget(this, target)) {
                        MobUtil.customHurt(target, FWDamageTypes.BOMBARD, this, 180);
                        hasExploded = true;
                    }
                }
            }
        }
    }
}

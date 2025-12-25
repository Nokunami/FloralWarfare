package nokunami.floral_warfare.common.entity.living.plants.bombard;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.ExplodingAttackGoal;
import nokunami.floral_warfare.common.entity.living.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PotatoMine extends AbstractExplodingPlant {
    public double detectorTick = 0;
    public double delayTick = 0;

    public PotatoMine(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.potatoMine);
        setFuseTime(280);
        setExplodeTime(2);
    }

    @Override
    protected void explodeGoals() {
        goalSelector.addGoal(0, new ExplodingAttackGoal<>(this, 2, 1));
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (isPrimed() && entity instanceof LivingEntity && entity instanceof Enemy) {
            setTarget((LivingEntity) entity);
        }
        super.doPush(entity);
    }

    @Override
    public void tick() {
        super.tick();
//        setFuseTime(Math.max(getFuseTime() - 1, 0));
//        if (getFuseTime() <= 0 && !isPrimed()) {
//            sendAnimEvent(4);
//            setPrimed(true);
//            playSound(FWSounds.DIRT_RISE.get());
//        }

        Set<Mob> hitSet = new HashSet<>(level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(10), c -> c instanceof Enemy || getTarget() == c));
        if (isPrimed()) {
            if (detectorTick == 1) delayTick = 1; else if (detectorTick == 0) delayTick = 0;
            float step = detectorTick < 1 && delayTick != 1 ? 0.1F : -0.1F;
            if (!hitSet.isEmpty()) {
                for (Mob target : hitSet) {
                    float mobDist = Math.max(target.distanceTo(this)/10, 0.1F);
                    step = detectorTick < 1 && delayTick != 1 ? mobDist : -mobDist;
                }
            }
            detectorTick = Mth.clampedLerp(0, 1, detectorTick + step);
        }
    }

    @Override
    public boolean canPerformActions() {
        return isPrimed() && super.canPerformActions();
    }

    @Override
    public void makeParticles() {
        level().addParticle(FWParticles.SPUDOW.get(), getX(), getY(), getZ(), 0, 0, 0);
    }

    @Override
    public void explode(double damage) {
//        sendParticlesEvent();
//        if (!level().isClientSide) {
//            dead = true;
//            discard();
//            if (!hasExploded) {
//                CameraShake.cameraShake(level(), position(), 6, 0.1, 5, 6);
//                playSound(FWSounds.SPUDOW.get(), 1, (random.nextFloat() - random.nextFloat()) * 0.15F + 1);
//                spawnLingeringCloud();
//                List<Mob> list = level().getEntitiesOfClass(Mob.class, new AABB(blockPosition()).inflate(1.5, 3, 1.5), c -> MobUtil.canHitTarget(this, getTarget()));
//                for (Mob target : list)
//                    if (MobUtil.canHitTarget(this, target)) {
//                        MobUtil.customHurt(target, FWDamageTypes.BOMBARD, this, (float) damage);
//                        hasExploded = true;
//                    }
//            }
//        }
        CameraShake.cameraShake(level(), position(), 6, 0.1, 5, 6);
        genericExplode(1.5, 3, 1.5, FWDamageTypes.BOMBARD, (float) damage, FWSounds.SPUDOW, 1, (random.nextFloat() - random.nextFloat()) * 0.15F + 1, true);
    }
}

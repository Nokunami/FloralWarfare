package nokunami.floral_warfare.common.entity.plants.basic.bombard;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.entity.ai.control.PlantBodyRotation;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantLookAtPlayerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSitGoal;
import nokunami.floral_warfare.common.entity.misc.CameraShake;
import nokunami.floral_warfare.common.entity.plants.AbstractExplodingPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.PlantRandomLookAroundGoal;
import nokunami.floral_warfare.common.entity.plants.basic.appease.ThreepeaterHead;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;

import static net.minecraft.util.Mth.clamp;
import static net.minecraft.util.Mth.degreesDifference;
import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.api.util.MobUtil.isSeenAsEnemyByPlant;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class PotatoMine extends AbstractExplodingPlant {
    public double detectorTickO;
    public double detectorTick;
    public double delayTick;

    public PotatoMine(EntityType<? extends AbstractExplodingPlant> type, Level level) {
        super(type, level);
        setFuseTime(280);
    }

//    @Override protected LookControl createLookControl() { return new AbstractWallPlant.WallLookControl(this); }
    @Override protected LookControl createLookControl() { return new PotatoMineLookControl(this); }

    @Override protected @NotNull BodyRotationControl createBodyControl() { return new PotatoMineBodyRotation(this); }

    @Override
    protected void registerGoals() {
        if (isPlantAlive()) {
            if (!isSleeping()) {
                goalSelector.addGoal(1, new FloatGoal(this));
            }
            targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal<>(this, true));
        }
        goalSelector.addGoal(1, new PlantSitGoal(this));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        hurtingGoals();
        targetingGoals();
        personalityGoals();
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (isPrimed() && (getTarget() == entity || entity instanceof Enemy || isSeenAsEnemyByPlant(this, entity))) {
            explode(getExplodeAttackDamage());
        }
        super.doPush(entity);
    }

    @Override
    public void tick() {
        setFuseTime(Math.max(getFuseTime() - 1, 0));
        if (getFuseTime() <= 0 && !isPrimed()) {
//            broadcastAnimEvent(4);
            setPrimed(true);
            playSound(FWSounds.DIRT_RISE.get());
        }
//        if (level().isClientSide()) {
//            if (isPrimed()) {
//                detectorTickO = detectorTick;
//                List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(10), e -> isSeenAsEnemyByPlant(this, e));
//                list.sort(Comparator.comparingDouble(e -> 10 - e.distanceToSqr(this)));
//                if (detectorTick == 1) delayTick = 1;
//                else if (detectorTick == 0) delayTick = 0;
//                float step = detectorTick < 1 && delayTick != 1 ? 0.1F : -0.1F;
//                if (!list.isEmpty()) {
//                    for (Entity target : list) {
//                        float mobDist = Mth.clamp(1 - (target.distanceTo(this) / 10), 0.1F, 1);
//                        step = detectorTick < 1 && delayTick != 1 ? mobDist : -mobDist;
//                    }
//                }
//                detectorTick = Mth.clampedLerp(0, 1, detectorTick + step);
//            }
//        }
        super.tick();
    }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        if (!level().isClientSide()) {
            if (isPrimed()) {
                List<LivingEntity> list = level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(10), e -> isSeenAsEnemyByPlant(this, e));
                list.sort(Comparator.comparingDouble(e -> 10 - e.distanceToSqr(this)));
                if (getBrightness() == 1) delayTick = 1;
                else if (getBrightness() == 0) delayTick = 0;
                float step = getBrightness() < 1 && delayTick != 1 ? 0.1F : -0.1F;
                if (!list.isEmpty()) {
                    for (Entity target : list) {
                        float mobDist = Mth.clamp(1 - (target.distanceTo(this) / 10), 0.1F, 1);
                        step = getBrightness() < 1 && delayTick != 1 ? mobDist : -mobDist;
                    }
                }
                setBrightness(Mth.clampedLerp(0, 1, getBrightness() + step));
            }
        }
    }

    @Override public boolean canPerformActions() { return isPrimed() && super.canPerformActions(); }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().potatoMine)
                ;
    }

//    @Override
//    public void syncedActions(int id) {
//        level().addParticle(FWParticles.SPUDOW.get(), getX(), getY(), getZ(), 0, 0, 0);
//        super.syncedActions(id);
//    }

    @Override
    public void explode(double damage) {
        super.explode(damage);
        particleUtil(level(), FWParticles.SPUDOW.get(), position()).sendParticle();
        CameraShake.cameraShake(level(), position(), 6, 0.1, 5, 6);
//        genericExplode(1.5, 3, 1.5, FWDamageTypes.PLANT_BLAST, (float) damage, FWSounds.SPUDOW, 1, (random.nextFloat() - random.nextFloat()) * 0.15F + 1, true);

        util.setDamageType(FWDamageTypes.PLANT_BLAST);
        util.setSound(FWSounds.SPUDOW);
        util.setSoundVolAndPitch(5, (random.nextFloat() - random.nextFloat()) * 0.15F + 1);
        util.setDeathAfterBomb(true);
        util.genericExplode(damage, getBoundingBox().inflate(1.5, 3, 1.5), e -> MobUtil.canHitTarget(this, e));
    }

    public static class PotatoMineLookControl extends LookControl {

        public PotatoMineLookControl(Mob mob) { super(mob); }

        @Override
        public void tick() {
            if (resetXRotOnTick()) {
                mob.setXRot(0);
            }

            if (lookAtCooldown > 0) {
                --lookAtCooldown;
                getYRotD().ifPresent(yRot -> mob.yHeadRot = rotateTowards(mob.yHeadRot, yRot, yMaxRotSpeed));
                getXRotD().ifPresent(xRot -> mob.setXRot(rotateTowards(mob.getXRot(), xRot, xMaxRotAngle)));
            } else {
                if (mob instanceof ThreepeaterHead head && head.getParent() instanceof LivingEntity parent)
                    mob.yHeadRot = rotateTowards(mob.yHeadRot, parent.yBodyRot, 10);
            }

            clampHeadRotationToBody();
        }

//        protected void clampHeadRotationToBody() {
//            if (mob instanceof ThreepeaterHead head && head.getParent() instanceof LivingEntity parent) {
//                boolean isLeft = head.getHeadId() == 0;
////                float v = mob.getMaxHeadYRot();
////                float pos = isLeft ? v : Math.min(v, 15);
////                float neg = isLeft ? Math.min(v, 15) : v;
//
////                mob.yHeadRot = rotateIfNecessary(mob.yHeadRot, parent.yBodyRot, pos, -neg);
//                float[] bounds = head.getYawClampBounds();
//                mob.yHeadRot = rotateIfNecessary(mob.yHeadRot, parent.yBodyRot, bounds[0], -bounds[1]);
//            }
//        }

        public static float rotateIfNecessary(float pRotationToAdjust, float pActualRotation, float positiveMaxDif, float negativeMaxDif) {
            float f = degreesDifference(pRotationToAdjust, pActualRotation);
            float f1 = clamp(f, negativeMaxDif, positiveMaxDif);
            return pActualRotation - f1;
        }
    }

    public static class PotatoMineBodyRotation extends PlantBodyRotation {

        public PotatoMineBodyRotation(AbstractPlant mob) { super(mob); }

        @Override public void clientTick() { }
    }
}
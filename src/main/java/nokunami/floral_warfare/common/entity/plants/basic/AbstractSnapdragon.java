package nokunami.floral_warfare.common.entity.plants.basic;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.registries.FWParticles;

import java.util.HashSet;
import java.util.Set;

import static nokunami.floral_warfare.api.util.MobUtil.blockPosFromVec3;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;

public abstract class AbstractSnapdragon extends AbstractRangedPlant {

    public AbstractSnapdragon(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    @Override public void attackingGoals() {
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(8, getFollowRange())));
    }

//    @Override public void movementGoals() {
//        super.movementGoals();
//        goalSelector.addGoal(1, new CombatMovementGoal(this, new MoveGoalProperties()
//                .setStrafeDistance(6)
//                )
//        );
//    }

    @Override
    public void brightnessTick() {
        super.brightnessTick();
        if (!level().isClientSide()) {
            float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -0.1F;
            setBrightness((float) Mth.clamp(getBrightness() + (f * 0.5F) * getActionSpeed(), 0, 1));
        }
    }

    public Set<Entity> getTargets() {
        Vec3 target = getEyePosition().add(Vec3.directionFromRotation(getXRot(), yHeadRot).scale(4));
        Vec3 source = getEyePosition();
        Vec3 offsetToTarget = target.subtract(source);
        Vec3 normalized = offsetToTarget.normalize();
        Set<Entity> hitSet = new HashSet<>();

        for(int particleIndex = 2; particleIndex < Mth.floor(offsetToTarget.length()); ++particleIndex) {
            Vec3 particle = source.add(normalized.scale(particleIndex));
//            hitSet.addAll(level().getEntitiesOfClass(LivingEntity.class, (new AABB(blockPosFromVec3(particle)).inflate(2.5)), e -> MobUtil.canHitTarget(this, e)));
            hitSet.addAll(level().getEntitiesOfClass(LivingEntity.class,
                    new AABB(blockPosFromVec3(particle)).inflate(5 - (0.25 * particleIndex)),
                    e -> MobUtil.canHitTarget(this, e)));
        }
        hitSet.remove(this);
        return hitSet;
    }

    @Override
    public void syncedActions(int id) {
        if (getActTick() > 8) {
            for (int i = 0; i < 3; i++) particles();
        }
        blink(false, 30);
        super.syncedActions(id);
    }

    @Override public void postActionTick() { broadcastSyncedActionsEvent(); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actStatus(true)
                ;
    }

    public ParticleOptions getBreathParticle() { return FWParticles.FLAME.get(); }

    public void particles() {
        Vec3 eyePosition = getEyePosition().add(Vec3.directionFromRotation(getViewXRot(1), getViewYRot(1)).scale(0.55)).add(0, -0.4, 0);
        Vec3 viewVector = getViewVector(1);
        Vec3 targetPosition = eyePosition.add(viewVector);
        Vec3 correctedDirection = targetPosition.subtract(eyePosition).normalize();

        // Apply random spreadHeight
        double spreadHeight = 0.25; // Adjust spreadHeight intensity
        double spreadWidth = 2;
        RandomSource random = getRandom();
        double spreadX = (random.nextDouble() - 0.5) * spreadWidth;
        double spreadY = (random.nextDouble() - 0.5) * spreadHeight;
        double spreadZ = (random.nextDouble() - 0.5) * spreadWidth;

        Vec3 spreadVector = new Vec3(spreadX, spreadY, spreadZ);
        var randomStartPos = eyePosition.add(spreadVector.scale(0.25));
        correctedDirection = correctedDirection.add(spreadVector).normalize();

        particleUtil(level(), getBreathParticle(), randomStartPos).addParticle(correctedDirection);
    }

    @Override public void playAttackSound() { playSound(SoundEvents.FIRECHARGE_USE); }
}
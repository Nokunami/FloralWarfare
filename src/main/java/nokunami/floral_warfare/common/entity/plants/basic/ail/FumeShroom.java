package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.HashSet;
import java.util.Set;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class FumeShroom extends AbstractRangedShroom {

    public FumeShroom(EntityType<? extends AbstractRangedShroom> type, Level level) { super(type, level); }

//    @Override
//    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
//        if (isPlantBaby()) return EntityDimensions.scalable(0.6F, 0.7F);
//        return super.getDimensions(pose);
//    }

    @Override public void attackingGoals() {
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(9, getFollowRange())));
    }

//    @Override protected float getStandingEyeHeight(@NotNull Pose pose, @NotNull EntityDimensions dim) { return dim.height * 0.4F; }

    public void sleepParticles() {
        if (tickCount % random.nextIntBetweenInclusive(20, 30) == 0) {
            Vec3 eyePos = getEyePosition();
            Vec3 target = eyePos.add(Vec3.directionFromRotation(getViewXRot(tickCount), getViewYRot(tickCount)).scale(1));
            Vec3 offsetToTarget = target.subtract(eyePos);
            Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.5));

            particleUtil(level(), FWParticles.SLEEPING.get(), pos).sendParticle(0, 10, 0);
        }
    }

    @Override
    public void performAction(double damage) {
        Vec3 target = getEyePosition().add(Vec3.directionFromRotation(getXRot(), yHeadRot).scale(4));
        Vec3 source = getEyePosition();
        Vec3 offsetToTarget = target.subtract(source);
        Vec3 normalized = offsetToTarget.normalize();
        Set<Entity> hitSet = new HashSet<>();

        for(int particleIndex = 0; particleIndex < Mth.floor(offsetToTarget.length()) + 2; ++particleIndex) {
            Vec3 particle = source.add(normalized.scale(particleIndex));
            hitSet.addAll(level().getEntitiesOfClass(LivingEntity.class, (new AABB(new BlockPos((int) particle.x(), (int) particle.y(), (int) particle.z()))).inflate(2.5),
                    e -> MobUtil.canHitTarget(this, e)));
        }
        hitSet.remove(this);

        for(Entity hitTarget : hitSet) if (hitTarget instanceof LivingEntity living) MobUtil.customHurt(living, FWDamageTypes.PLANT_FUME, this, (float) damage);
    }

    @Override
    public void syncedActions(int id) {
        fumeParticles();
        blink(6);
        super.syncedActions(id);
    }

    @Override public void postActionTick() { broadcastSyncedActionsEvent(); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(30, 10, 16)
                ;
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().fumeShroom)
                .babyBb(EntityDimensions.scalable(0.6F, 0.7F))
                .eyeHeight(0.4)
                ;
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.FUME_SHOOT.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    public void fumeParticles() {
        Vec3 eyePosition = getEyePosition().add(Vec3.directionFromRotation(getViewXRot(1), getViewYRot(1)).scale(0.65)).add(0, 0.2, 0);
        Vec3 viewVector = getViewVector(1);
        Vec3 targetPosition = eyePosition.add(viewVector);
        Vec3 correctedDirection = targetPosition.subtract(eyePosition).normalize();

        // Apply random spread
        double spread = 0.65; // Adjust spread intensity
        RandomSource random = getRandom();
        double spreadX = (random.nextDouble() - 0.5) * spread;
        double spreadY = (random.nextDouble() - 0.5) * spread;
        double spreadZ = (random.nextDouble() - 0.5) * spread;

        Vec3 spreadVector = new Vec3(spreadX, spreadY, spreadZ);
        correctedDirection = correctedDirection.add(spreadVector).normalize().scale(1.75);

//        level().addParticle(FWParticles.SPORE_TRAIL.get(),
//                eyePosition.x,
//                eyePosition.y,
//                eyePosition.z,
//
//                correctedDirection.x,
//                correctedDirection.y,
//                correctedDirection.z);
//        FWParticleUtil.particle(level(), FWParticles.SPORE_TRAIL.get(), eyePosition, correctedDirection);
//        FWParticleUtil.particle(level(), FWParticles.SPORE_TRAIL.get(), eyePosition, correctedDirection);
//        FWParticleUtil.particle(level(), FWParticles.SPORE_TRAIL.get(), eyePosition, correctedDirection);
        for (int i = 0; i < 3; i++)
            particleUtil(level(), FWParticles.SPORE.get(), eyePosition).addParticle(correctedDirection);
    }
}
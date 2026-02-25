package nokunami.floral_warfare.common.entity.plants.basic.ail;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedShroom;
import nokunami.floral_warfare.common.entity.projectile.straight.FumeProjectile;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;

import java.util.HashSet;
import java.util.Set;

public class FumeShroom extends AbstractRangedShroom {

    public FumeShroom(EntityType<? extends AbstractRangedShroom> type, Level level) {
        super(type, level);
        setSunCost(PlantSunCost.fumeShroom);
    }

    @Override
    public void tick() {
        super.tick();
        if ((getActTick() > getDefaultActionDelay() - (getAnimDelay() + 10))
                && actionAnim1.isStarted()
                && isAggressive()) fumeParticles();
//        fumeParticles();
    }

    public void sleepParticles() {
        if (tickCount % random.nextIntBetweenInclusive(20, 30) == 0) {
            Vec3 eyePos = getEyePosition();
            Vec3 target = eyePos.add(Vec3.directionFromRotation(getViewXRot(tickCount), getViewYRot(tickCount)).scale(1));
            Vec3 offsetToTarget = target.subtract(eyePos);
            Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.5));

            level().addParticle(FWParticles.SLEEPING.get(), pos.x, pos.y, pos.z, 0, 10, 0);
        }
    }

    @Override
    public void performAttack(double damage) {
//        FumeProjectile fume = new FumeProjectile(FWEntityTypes.FUME.get(), this, level());
//        fume.setKnockback(0);
//        fume.setPierceLevel((byte) 0);
//        fume.sprayFume(this, 1F, getAttackDamage(), getSporeType());
//        level().addFreshEntity(fume);

        Vec3 target = getEyePosition().add(Vec3.directionFromRotation(getXRot(), yHeadRot).scale(8));
        Vec3 source = getEyePosition();
        Vec3 offsetToTarget = target.subtract(source);
        Vec3 normalized = offsetToTarget.normalize();
        Set<Entity> hitSet = new HashSet<>();

        for(int particleIndex = 0; particleIndex < Mth.floor(offsetToTarget.length()) + 2; ++particleIndex) {
            Vec3 particle = source.add(normalized.scale(particleIndex));
//            if (particleIndex > 2) ((ServerLevel) level()).sendParticles(FWParticles.SPORE_FUME.get(), particle.x, particle.y, particle.z, 0, 0, 0, 0, 0);
            hitSet.addAll(level().getEntitiesOfClass(LivingEntity.class, (new AABB(new BlockPos((int) particle.x(), (int) particle.y(), (int) particle.z()))).inflate(2.5),
                    e -> MobUtil.canHitTarget(this, e)
            ));
        }
        hitSet.remove(this);

        for(Entity hitTarget : hitSet) {
            if (hitTarget instanceof LivingEntity living) {
                MobUtil.customHurt(living, FWDamageTypes.FUME, this, (float) damage);
            }
        }
    }

    @Override
    public void postAttack() {

    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties().animDelay(5).actionDelay(30);
    }

    @Override
    public void playAttackSound() {
        playSound(FWSounds.FUME_SHOOT.get(), 2.0F, (this.getRandom().nextFloat() - this.getRandom().nextFloat()) * 0.2F + 1.0F);
    }

    public void fumeParticles() {
//        Vec3 vec3 = getViewVector(1);
//        double scale = 1;
//        double fX = -scale;
//        double fY = -scale;
//        double fZ = -scale;
//        Vec3 knockback = vec3.multiply(fX, fY, fZ);
//        vec3 = new Vec3(
////                getDeltaMovement().x + knockback.x + Mth.randomBetween(random, 0, 1),
////                getDeltaMovement().y + knockback.y + Mth.randomBetween(random, 0, 1),
////                getDeltaMovement().z + knockback.z + Mth.randomBetween(random, 0, 1)
//                getDeltaMovement().x + knockback.x,
//                getDeltaMovement().y + knockback.y,
//                getDeltaMovement().z + knockback.z
//        );
//        level().addParticle(FWParticles.SPORE_FUME.get(), vec3.x, vec3.y, vec3.z, 0, 0, 0);

        Vec3 eyePosition = getEyePosition().add(Vec3.directionFromRotation(getViewXRot(1), getViewYRot(1)).scale(0.55));
        Vec3 viewVector = getViewVector(1);

        double verticalOffset = -0.1;

        Vec3 spawnPosition = eyePosition/*
                .add(viewVector.scale(0.6))
                .add(0, verticalOffset, 0)*/;

        Vec3 targetPosition = eyePosition.add(viewVector).add(0, 0, 0);

        Vec3 correctedDirection = targetPosition.subtract(eyePosition).normalize();

        // Apply random spread
        double spread = 0.25; // Adjust spread intensity
        RandomSource random = getRandom();
        double spreadX = (random.nextDouble() - 0.5) * spread;
        double spreadY = (random.nextDouble() - 0.5) * spread;
        double spreadZ = (random.nextDouble() - 0.5) * spread;

        Vec3 spreadVector = new Vec3(spreadX, spreadY, spreadZ);
        correctedDirection = correctedDirection.add(spreadVector).normalize().scale(1);

        level().addParticle(FWParticles.SPORE_FUME.get(),
                eyePosition.x,
                eyePosition.y,
                eyePosition.z,

                correctedDirection.x,
                correctedDirection.y,
                correctedDirection.z);
    }
}
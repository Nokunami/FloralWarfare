package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.PacketCooldown;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractRangedPlant;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;

public class Snapdragon extends AbstractRangedPlant {

    public Snapdragon(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20)
                ;
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (isBaby()) return EntityDimensions.scalable(0.65F, 1.1F);
        return super.getDimensions(pose);
    }

    @Override
    protected float getStandingEyeHeight(@NotNull Pose pose, EntityDimensions dimensions) {
        return dimensions.height * 0.75F;
    }

    @Override public void attackingGoals() {
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(7, getFollowRange())));
    }

    @Override
    public void tick() {
        super.tick();

        float f = (getActTick() > getPostAnimDelay() && getActTick() <= getStartAnimDelay() && !isPlantSleeping()) && isAct() ? 1 : -0.1F;
        brightnessLayerO = brightnessLayer;
//        brightnessLayer = (float) Mth.clamp(brightnessLayer + (f / getPreAnimDelay()) * getActionSpeed(), 0, 1);
        brightnessLayer = (float) Mth.clamp(brightnessLayer + (f * 0.5) * getActionSpeed(), 0, 1);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 40 && !level().isClientSide() && !isRemoved()) {
            super.tickDeath();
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
                    e -> MobUtil.canHitTarget(this, e)
            ));
        }
        hitSet.remove(this);

        for(Entity hitTarget : hitSet) if (hitTarget instanceof LivingEntity living) MobUtil.customHurt(living, FWDamageTypes.PEPPER, this, (float) damage);
    }

    @Override
    public void syncedActions(int id) {
        if (getActTick() > 10) {
            particles();
        }
        blink(false, 30);
        super.syncedActions(id);
    }

    @Override public void postActionTick() { broadcastSyncedActionsEvent(); }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .actStatus(true)
                .action(45, 15, 25);
    }

    @Override
    public PlantProperties plantProperties() {
        return new PlantProperties()
                .packet(PlantSunCost.snapdragon, PacketCooldown.snapdragon);
    }

    public void particles() {
        Vec3 eyePosition = getEyePosition().add(Vec3.directionFromRotation(getViewXRot(1), getViewYRot(1)).scale(0.55)).add(0, -0.4, 0);
        Vec3 viewVector = getViewVector(1);
        Vec3 targetPosition = eyePosition.add(viewVector);
        Vec3 correctedDirection = targetPosition.subtract(eyePosition).normalize();

        // Apply random spread
        double spread = 0.5; // Adjust spread intensity
        RandomSource random = getRandom();
        double spreadX = (random.nextDouble() - 0.5) * spread;
        double spreadY = (random.nextDouble() - 0.5) * spread;
        double spreadZ = (random.nextDouble() - 0.5) * spread;

        Vec3 spreadVector = new Vec3(spreadX, spreadY, spreadZ);
        var randomStartPos = eyePosition.add(spreadVector.scale(0.25));
        correctedDirection = correctedDirection.add(spreadVector).normalize().scale(1);

//        level().addParticle(ParticleTypes.FLAME,
        level().addParticle(FWParticles.FLAME.get(),
                randomStartPos.x,
                randomStartPos.y,
                randomStartPos.z,

                correctedDirection.x,
                correctedDirection.y,
                correctedDirection.z);
    }

    @Override
    public void playAttackSound() {
        playSound(SoundEvents.FIRECHARGE_USE);
    }
}
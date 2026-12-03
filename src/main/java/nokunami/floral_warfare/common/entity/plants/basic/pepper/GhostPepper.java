package nokunami.floral_warfare.common.entity.plants.basic.pepper;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.api.common.IHaveCooldown;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.api.common.ai.action.LookAction;
import nokunami.floral_warfare.api.util.FWEntityGetter;
import nokunami.floral_warfare.api.util.MobUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.entity.plants.PlantInfo;
import nokunami.floral_warfare.common.registries.FWBuffStatuses;
import nokunami.floral_warfare.common.registries.FWDamageTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal.Info.info;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.defaultAttackPlant;
import static nokunami.floral_warfare.config.FWConfig.plantInfoConfig;

public class GhostPepper extends BasePlant implements IHaveCooldown {
    private static final UUID SPEED_MODIFIER_SPRINT_FLYING_UUID = UUID.fromString("f19e9f68-a803-4734-b77a-f7a19d10e417");
    private static final AttributeModifier SPEED_MODIFIER_SPRINT_FLYING = new AttributeModifier(SPEED_MODIFIER_SPRINT_FLYING_UUID, "Sprint Flying speed boost", 0.3F, AttributeModifier.Operation.MULTIPLY_TOTAL);

    protected static final EntityDataAccessor<Integer> LIFETIME = SynchedEntityData.defineId(GhostPepper.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> SCARE_STATE = SynchedEntityData.defineId(GhostPepper.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> TIRED = SynchedEntityData.defineId(GhostPepper.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> HAS_SPOOKED = SynchedEntityData.defineId(GhostPepper.class, EntityDataSerializers.BOOLEAN);

    public AnimationState spookIdleAnim = new AnimationState(), stopSpookAnim = new AnimationState();
    public boolean inverse;
    public float explodeCooldown;
    public float explodeCooldownO;

    public GhostPepper(EntityType<? extends GhostPepper> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder createAttributes() {
        return MobUtil.defaultPlantAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.FLYING_SPEED, 0.25)
                ;
    }

    @Override protected @NotNull MoveControl createMoveControl() { return new FlyingMoveControl(this, 20, true); }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        FlyingPathNavigation flyingpathnavigation = new FlyingPathNavigation(this, level);
        flyingpathnavigation.setCanOpenDoors(false);
        flyingpathnavigation.setCanFloat(true);
        flyingpathnavigation.setCanPassDoors(true);
        return flyingpathnavigation;
    }

    @Override
    public void travel(@NotNull Vec3 travelVector) {
        if (isControlledByLocalInstance()) {
            boolean water = isInWater();
            boolean lava = isInLava();
            moveRelative(water || lava ? 0.02F : getSpeed(), travelVector);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(water ? 0.8 : lava ? 0.5 : 0.9));
        }
        calculateEntityAnimation(false);
    }

    @Override protected boolean isFlapping() { return !onGround(); }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(LIFETIME, 200);
        entityData.define(SCARE_STATE, 0);
        entityData.define(TIRED, false);
        entityData.define(HAS_SPOOKED, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("HauntTimeLeft", getLifetime());
        tag.putInt("ScareState", getScareState());
        tag.putBoolean("IsTired", isTired());
        tag.putBoolean("HasSpooked", hasSpooked());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setLifetime(tag.getInt("HauntTimeLeft"));
        setScareState(tag.getInt("ScareState"));
        setTired(tag.getBoolean("IsTired"));
        setSpooked(tag.getBoolean("HasSpooked"));
    }

    public int getLifetime() { return entityData.get(LIFETIME); }
    public void setLifetime(int time) { entityData.set(LIFETIME, time); }

    public int getScareState() { return entityData.get(SCARE_STATE); }
    public void setScareState(int scare) { entityData.set(SCARE_STATE, scare); }

    public boolean isTired() { return entityData.get(TIRED); }
    public void setTired(boolean tired) { entityData.set(TIRED, tired); }

    public boolean hasSpooked() { return entityData.get(HAS_SPOOKED); }
    public void setSpooked(boolean spook) { entityData.set(HAS_SPOOKED, spook); }

    @Override protected void registerGoals() {
        super.registerGoals();
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this, info(4, getFollowRange())));
    }

//    @Override public void movementGoals() {
////        goalSelector.addGoal(1, new AbstractMovementGoal<>(this, defaultPlant(2)));
////        goalSelector.addGoal(2, new FollowOwnerVehicleGoal(this));
////        goalSelector.addGoal(3, new PlantFollowOwnerGoal(this, 1, 4, 3));
//
//        goalSelector.addGoal(1, new PlantMovementGoal<>(this, 2));
////        goalSelector.addGoal(2, new FollowOwnerVehicleGoal(this));
//    }

    @Override public void targetingGoals() {
        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, defaultAttackPlant(this)
                .setSelector(defaultAttackPlant(this).getSelectorPredicate().and(e -> !isTired()))
                .setInvalidateTarget(defaultAttackPlant(this).getValidateTargetPredicate().or(e -> isTired()))
        ));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override protected void checkFallDamage(double pY, boolean pOnGround, @NotNull BlockState state, @NotNull BlockPos pos) { }
    @Override public boolean canBeAffected(@NotNull MobEffectInstance instance) { return false; }
    @Override public boolean attackable() { return false; }
    @Override public boolean canBeSeenAsEnemy() { return false; }
    @Override public boolean isInvulnerable() { return true; }
    @Override public boolean isInvulnerableTo(@NotNull DamageSource source) { return true; }

    @Override
    public void setSprinting(boolean sprint) {
        super.setSprinting(sprint);
        AttributeInstance instance = getAttribute(Attributes.FLYING_SPEED);
        if (instance != null) {
            if (instance.getModifier(SPEED_MODIFIER_SPRINT_FLYING_UUID) != null)
                instance.removeModifier(SPEED_MODIFIER_SPRINT_FLYING);
            if (sprint)
                instance.addTransientModifier(SPEED_MODIFIER_SPRINT_FLYING);
        }
    }

    @Override
    public void tamedAttributes(boolean tamed) {
        super.tamedAttributes(tamed);
    }

    @Override
    public void tick() {
        if (!level().isClientSide())
            handleExpire();
        if (level().isClientSide())
            cooldownTick();
        super.tick();
    }

    protected void handleExpire() {
        boolean tamed = isTamed();
        if (hasSpooked() && getLifetime() > 0) setLifetime(getLifetime() - 1);
        if (getLifetime() <= 0 && isPlantAlive()) {
            if (tamed) {
                setTired(true);
                setSpooked(false);
            } else {
                die(damageSources().source(FWDamageTypes.PLANT_MAGIC));
            }
        }
        if (tamed && isTired()) {
            if (getLifetime() < 200) setLifetime(getLifetime() + 1);
            else setTired(false);
        }
    }

//    @Override
//    public void die(@NotNull DamageSource source) {
//        explode(45);
//        super.die(source);
//    }

//    @Override
    protected void cooldownTick() {
        explodeCooldownO = explodeCooldown;
        var defaultTick = 200;
        var tick = (float) getLifetime();
        var min = 0;
        float i = (defaultTick / tick);
        float e = (tick / defaultTick);
        boolean primed = hasSpooked();
        boolean tired = isTired();
        if (primed) {
            if (explodeCooldown >= Mth.clamp(0.5F + e, 0.5F, 1F)) inverse = true;
            if (explodeCooldown == min) inverse = false;
            var amount = inverse ? -Math.max(0.01F, i * 0.025F) : Math.max(0.01F, i * 0.025F );
            explodeCooldown = Mth.clampedLerp(min, 1, explodeCooldown + amount);
        }
        if (tired) explodeCooldown = 1 - e;
        if (!tired && !primed) explodeCooldown = 0;
    }

    public float getAlpha(float partialTick) {
        return Mth.clamp(1 - (getCooldownTick(partialTick) * (isTired() ? 0.8F : 0.5F)), 0, 1);
    }

    @Override
    public void animationTick() {
        super.animationTick();
        int i = getScareState();
        actionAnim.animateWhen(i >= 1 && i <= 2, tickCount);
        spookIdleAnim.animateWhen(i == 2, tickCount);
        stopSpookAnim.animateWhen(i == 3, tickCount);
    }

    @Override
    public PlantInfo plantInfo() {
        return new PlantInfo()
                .setWithConfig(plantInfoConfig().ghostPepper)
                .babyBb(EntityDimensions.scalable(0.375F, 0.9375F))
                .eyeHeight(0.65)
                .modifyMoveGoalProperties(pmgp -> pmgp.setGoalProperties(defaultPlant(2)))
                ;
    }

//    @Override
//    public void syncedActions(int id) {
//        super.syncedActions(id);
//        particleUtil(level(), ParticleTypes.SCULK_SOUL, position()).spread(false, this, UniformInt.of(3, 5));
//    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(30, 10, 15)
                .onGoalTick(LookAction::target)
                .actionPredicate(DefaultActionPredicates.attackingPlant.or((p, g) -> getScareState() != 0 && !isTired()))
//                .actionPredicate(DefaultActionPredicates.attackingPlant.and((p, g) -> !isTired() && g.defaultCanUse()))
                .shouldAlwaysTick((mob, goal) -> getActTick() <= getDefaultDelay())
                .shouldDecrementTick((mob, goal) -> goal.defaultTickAction() || goal.isAnimStarted)
                .repeatAnimation(false)
                ;
    }

    @Override public void startAction() { setScareState(0); }
    @Override public void stopAction() { setScareState(0); }

    @Override public void preAction() {
        if (!hasSpooked() && !isTired()) setSpooked(true);
        if (getScareState() == 0) setScareState(1);
    }

    @Override
    public void performAction(double damage) {
        var target = getTarget();
        boolean validScareNOT = target == null || target.distanceTo(this) > 5 || isTired();
        if (!validScareNOT) {
            for (Entity hitTarget : FWEntityGetter.getEntitiesInSphere(this, Entity.class, 8, e -> MobUtil.canHitTarget(this, e)))
                if (hitTarget instanceof LivingEntity living) {
                    MobUtil.customHurt(living, FWDamageTypes.PLANT_MAGIC, this, (float) damage);
                    buffUtil(living, FWBuffStatuses.SPOOKED).add(200, (int) Math.round(damage), false, false);
                }
            particleUtil(level(), FWParticles.SPOOK_SPIRIT, position()).spread(true, this, UniformInt.of(2, 5));
            particleUtil(level(), FWParticles.SPOOK_SHOCKWAVE, getEyePosition()).sendParticle();
            setScareState(2);
        }
        if (validScareNOT) setScareState(3);
        else setRepeats(1);
    }

    @Override public void resetAction() { setScareState(0); }

    @Override public void playAttackSound() {
        if (getScareState() == 2) playSound(SoundEvents.ALLAY_AMBIENT_WITHOUT_ITEM, 1, (float) getActionSpeed());
        else playSound(SoundEvents.ALLAY_DEATH, 1, (float) getActionSpeed());
    }

    @Override public float getCooldownFrame() { return explodeCooldown; }
    @Override public float getCooldownFrameO() { return explodeCooldownO; }

    @Override public int getCooldown() { return 0; }
    @Override public void setCooldown(int i) { }

    @Override public int getDefaultCooldown() { return 200; }
    @Override public void setDefaultCooldown(int i) { }
}
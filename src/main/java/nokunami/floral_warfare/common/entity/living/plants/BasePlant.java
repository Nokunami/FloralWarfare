package nokunami.floral_warfare.common.entity.living.plants;

import com.google.common.collect.Lists;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FrostedIceBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.Packetable;
import nokunami.floral_warfare.client.render.EmotionUtils;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.entity.sunOrb.AbstractSunOrb;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingState;
import nokunami.floral_warfare.common.entity.ai.control.SmoothBodyControl;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.*;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.network.syncher.FWEntityDataSerializers;
import nokunami.floral_warfare.common.registries.*;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;
import static nokunami.floral_warfare.common.entity.ai.PlantSleepingState.*;

public abstract class BasePlant extends AbstractPlant implements NeutralMob {
    private static final EntityDataAccessor<PlantSleepingState> SLEEP_STATE = SynchedEntityData.defineId(BasePlant.class, FWEntityDataSerializers.SLEEPING_STATE);
    private static final EntityDataAccessor<Boolean> CAFFEINATED = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Float> MORALE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TEMP_MORALE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<String> PERSONALITY = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.STRING);

    private static final EntityDataAccessor<Integer> REMAINING_ANGER_TIME = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXP = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ANIM_EVENT = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> ANIM_OVERRIDE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> WET = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> WET_TICK = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Boolean> ACT = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> ACT_TICK = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> LAST_ACT_TICK = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Boolean> AGGRO = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);

    public boolean sendDeathMsg = false;
    private int sunCost = 0;
    public int frostWalker = 0;
    public PlantSleepingState sleepState = AWAKE;
    public PlantSleepingState defaultSleepState = AWAKE;
    public int defaultSleepDelay = 20, sleepDelay = 20, takeSunDelay;
    public final WalkAnimationState bodyRotation = new WalkAnimationState();
    private UUID persistentAngerTarget;
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);

    public boolean blink = false;
    public int blinkInterval = 30;
    public AnimationState idleAnim = new AnimationState(),
            idleLeafAnim = new AnimationState(),
            sitAnim = new AnimationState(),
            unSitAnim = new AnimationState(),
            dyingAnim = new AnimationState(),
            reviveAnim = new AnimationState(),
            actionAnim1 = new AnimationState(), // Primary Action
            actionAnim2 = new AnimationState(), // Misc
            actionAnim3 = new AnimationState(), // Misc
            actionAnim4 = new AnimationState(), // Happy Animation State/Misc
            actionAnim5 = new AnimationState(), // Watering Animation State/Misc
            sleepStartAnim = new AnimationState(),
            sleepStopAnim = new AnimationState(),
            sleepIdleAnim = new AnimationState();

    public boolean canPlayHappyAnimation = false;
    public boolean wateringAnim = false;
    public float fallAnim;
    public float fallAnimO;
    public float brightnessLayer;
    public float brightnessLayerO;

    public BasePlant(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        setPathfindingMalus(BlockPathTypes.LEAVES, 0);
        if (getType().is(FWTags.PEPPER_MINT)) {
            setPathfindingMalus(BlockPathTypes.LAVA, 0);
            setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
            setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
        }
        if (getType().is(FWTags.WINTER_MINT)) {
            setPathfindingMalus(BlockPathTypes.WATER, 0);
            setPathfindingMalus(BlockPathTypes.DANGER_POWDER_SNOW, 0);
        }
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        spawnWithPersonality();
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    public void spawnWithPersonality() { Personality.setRandom(this); }

    ////////////////////////////////////// DATA //////////////////////////////////////

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 20.0D)
                ;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(SLEEP_STATE, AWAKE);
        entityData.define(CAFFEINATED, false);
        entityData.define(MORALE, 10F);
        entityData.define(TEMP_MORALE, 0F);
        entityData.define(PERSONALITY, "floral_warfare:mood");
        entityData.define(EXP, 0);
        entityData.define(REMAINING_ANGER_TIME, 0);
        entityData.define(ANIM_EVENT, 0);
        entityData.define(ANIM_OVERRIDE, false);
        entityData.define(WET, false);
        entityData.define(WET_TICK, 0);
        entityData.define(AGGRO, true);
        entityData.define(ACT, false);
        entityData.define(ACT_TICK, 0F);
        entityData.define(LAST_ACT_TICK, 0F);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Caffeinated", isCaffeinated());
        tag.putFloat("Morale", getMorale());
        tag.putFloat("TempMorale", getTempMorale());
        tag.putString("Personality", getPersonality());
        tag.putInt("SwoonTime", getSwoonTime());
        tag.putInt("ExpPoints", getExp());
        tag.putInt("AnimEvent", getAnimEvent());
        tag.putBoolean("AnimOverride", getAnimOverride());
        tag.putBoolean("Wet", isWet());
        tag.putInt("WetTick", getWetTick());
        tag.putBoolean("AggroState", shouldAttackOnSight());
        tag.putBoolean("Act", isAct());
        tag.putFloat("ActTick", getActTick());
        tag.putFloat("LastActTick", getLastActTick());

        addPersistentAngerSaveData(tag);
    }
    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setCaffeinated(tag.getBoolean("Caffeinated"));
        setMorale(tag.getFloat("Morale"));
        setTempMorale(tag.getFloat("TempMorale"));
        setPersonality(tag.getString("Personality"));
        setSwoonTime(tag.getInt("SwoonTime"));
        setExp(tag.getInt("ExpPoints"));
        setAnimEvent(tag.getInt("AnimEvent"));
        setAnimOverride(tag.getBoolean("AnimOverride"));
        setWet(tag.getBoolean("Wet"));
        setWetTick(tag.getInt("WetTick"));
        setAttackOnSight(tag.getBoolean("AggroState"));
        setAct(tag.getBoolean("Act"));
        setActTick(tag.getFloat("ActTick"));
        setLastActTick(tag.getFloat("LastActTick"));

        readPersistentAngerSaveData(level(), tag);
    }

    public boolean canPerformActions() { return isPlantAlive() && !isPlantSleeping(); }

    public int getSunCost() { return sunCost; }
    public void setSunCost(int cost) { sunCost = cost; }

    public int getFrostWalker() { return frostWalker; }
    public void setFrostWalker(int level) { frostWalker = level; }

    public void setWateringAnim() { wateringAnim = true; }

    public PlantSleepingState getSleepState() { return sleepState; }
    public void setSleepState(PlantSleepingState state) { sleepState = state; }
    public boolean isSleepState(PlantSleepingState sleepState) { return this.sleepState == sleepState; }

    public PlantSleepingState getDefaultSleepState() { return defaultSleepState; }
    public void setDefaultSleepState(PlantSleepingState state) { defaultSleepState = state; }

    public void setDefaultSleepDelay(int delay) { defaultSleepDelay = delay; }
    public int getSleepDelay() { return sleepDelay; }
    public void setSleepDelay(int sleepDelay) { this.sleepDelay = sleepDelay; }

    public boolean isCaffeinated() { return entityData.get(CAFFEINATED); }
    public void setCaffeinated(boolean set) { entityData.set(CAFFEINATED, set); }

    public float getMorale() { return entityData.get(MORALE);}
    public void setMorale(float set) { entityData.set(MORALE, set); }

    public float getTempMorale() { return entityData.get(TEMP_MORALE); }
    public void setTempMorale(float set) { entityData.set(TEMP_MORALE, set); }

    public float getAllMorale() { return getMorale() + getTempMorale(); }

    public void addMorale(float set, MoraleEventType type) { setMorale(getMorale() + EmotionUtils.calculateMorale1(this, set, type)); }

    public boolean getMood(PlantMood mood) {
        return switch (mood) {
            case IS_VERY_HAPPY -> getAllMorale() >= 50;
            case IS_HAPPY -> getAllMorale() >= 20;
            case IS_MOOD -> getAllMorale() >= 0 && getAllMorale() < 20;
            case IS_SAD -> getAllMorale() < 0;
            case IS_DEPRESSED -> getAllMorale() <= -15;
        };
    }

    public void setPersonality(String id) { entityData.set(PERSONALITY, id); }
    public String getPersonality() { return entityData.get(PERSONALITY); }
    public Personality getRawPersonality() { return Personality.getPersonality(this); }
    public boolean isPersonality(Personality personality) { return Personality.getPersonality(this) == personality; }

    public void setExp(int exp) { entityData.set(EXP, exp); }
    public int getExp() { return entityData.get(EXP); }

    public void setAnimEvent(int anim) { entityData.set(ANIM_EVENT, anim); }
    public int getAnimEvent() { return entityData.get(ANIM_EVENT); }

    public void setAnimOverride(boolean override) { entityData.set(ANIM_OVERRIDE, override); }
    public boolean getAnimOverride() { return entityData.get(ANIM_OVERRIDE); }

    public void setWet(boolean override) { entityData.set(WET, override); }
    public boolean isWet() { return entityData.get(WET); }

    public void setWetTick(int tick) { entityData.set(WET_TICK, tick); }
    public int getWetTick() { return entityData.get(WET_TICK); }

    public void setAttackOnSight(boolean attack) { entityData.set(AGGRO, attack); }
    public boolean shouldAttackOnSight() { return entityData.get(AGGRO); }

    public void setAct(boolean override) { entityData.set(ACT, override); }
    public boolean isAct() { return entityData.get(ACT); }

    public void setActTick(float tick) { entityData.set(ACT_TICK, tick); }
    public float getActTick() { return entityData.get(ACT_TICK); }

    public void setLastActTick(float tick) { entityData.set(LAST_ACT_TICK, tick); }
    public float getLastActTick() { return entityData.get(LAST_ACT_TICK); }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
        if (isPersistentPlant()) tag.putBoolean("PersistentPlant", isPersistentPlant());
        if (isCaffeinated()) tag.putBoolean("Caffeinated", isCaffeinated());
        tag.putFloat("Morale", getMorale());
        tag.putString("Personality", getPersonality());
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("PersistentPlant")) setPersistentPlant(tag.getBoolean("PersistentPlant"));
        if (tag.contains("Caffeinated")) setCaffeinated(tag.getBoolean("Caffeinated"));
        if (tag.contains("Morale")) setMorale(tag.getFloat("Morale"));
        if (tag.contains("Personality")) setPersonality(tag.getString("Personality"));
    }

    ////////////////////////////////////// INVENTORY //////////////////////////////////////

    ////////////////////////////////////// ENTITY LOGIC //////////////////////////////////////

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new SmoothBodyControl(this);
    }

    @Override
    public boolean canBeCollidedWith() {
        if (getType().is(FWTags.SOLID_ENTITY)) return true;
        return super.canBeCollidedWith();
    }

    @Override
    protected void onChangedBlock(@NotNull BlockPos pos) {
        if (getType().is(FWTags.WINTER_MINT)) {
            if (onGround()) {
                BlockState blockstate = Blocks.FROSTED_ICE.defaultBlockState();
                int i = Math.min(16, 2 + getFrostWalker());
                BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

                for (BlockPos blockpos : BlockPos.betweenClosed(pos.offset(-i, -1, -i), pos.offset(i, -1, i))) {
                    if (blockpos.closerToCenterThan(position(), i)) {
                        blockpos$mutableblockpos.set(blockpos.getX(), blockpos.getY() + 1, blockpos.getZ());
                        BlockState blockstate1 = level().getBlockState(blockpos$mutableblockpos);
                        if (blockstate1.isAir()) {
                            BlockState blockstate2 = level().getBlockState(blockpos);
                            if (blockstate2 == FrostedIceBlock.meltsInto() && blockstate.canSurvive(level(), blockpos) && level().isUnobstructed(blockstate, blockpos, CollisionContext.empty()) && !ForgeEventFactory.onBlockPlace(this, BlockSnapshot.create(level().dimension(), level(), blockpos), Direction.UP)) {
                                level().setBlockAndUpdate(blockpos, blockstate);
                                level().scheduleTick(blockpos, Blocks.FROSTED_ICE, Mth.nextInt(getRandom(), 60, 120));
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void registerGoals() {
        if (isPlantAlive()) {
            if (!isPlantSleeping()) {
                goalSelector.addGoal(1, new FloatGoal(this));
            }
        }
        goalSelector.addGoal(0, new PlantSleepGoal(this, false));
        goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 4, 3, false));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        personalityGoals();
    }

    public void targetingGoals() {
        targetSelector.addGoal(0, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(1, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
        targetSelector.addGoal(5, new PlantDefendAttackGoal(this));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    public void personalityGoals() {
        goalSelector.addGoal(3, new CheerUpNearbyPlantsGoal(this));
    }

    @Override
    public void tick() {
        super.tick();

        if (!hasEffect(FWEffects.FLORAL_CHEER.get())) {
            setTempMorale(0);
        }

        if (isOnFire() && getWetTick() > 0) {
            setWetTick(0);
            setWet(false);
            playDehydrateSound();
        }

        if (isInWaterOrRain()) {
            if (!isWet()) {
                setWet(true);
                playHydrateSound();
            }
            setWetTick(60);
        } else {
            setWetTick(Math.max(getWetTick() - 1, 0));
            if (getWetTick() <= 0 && isWet()) {
                setWet(false);
                playDehydrateSound();
            }
        }

        if (isTamed()) {
            if (!isPlantAlive()) setSwoonTime(getSwoonTime() - 1);
            if (getSwoonTime() <= 0) {
                if (isPlantAlive()) {
                    setSwoonTime(2400);
                } else {
                    setHealth(0);
                    Component deathMessage = getCombatTracker().getDeathMessage();
                    if (!sendDeathMsg && !level().isClientSide && level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES) && getOwner() instanceof ServerPlayer) {
                        getOwner().sendSystemMessage(deathMessage);
                        sendDeathMsg = true;
                    }
                }
            }
        } else {
            if (isDeadOrDying()) {
                setPlantAlive(false);
            }
        }

        if (getType().is(FWTags.THAWING_PLANTS)) {
            List<Mob> list = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(5), c -> c.getTicksFrozen() > 0 && !(c instanceof Enemy));
            for (Mob target : list)
                if (target.getTarget() != this && getTarget() != target)
                    if (tickCount % 60 == 0) {
                        target.setTicksFrozen(target.getTicksFrozen() - 80);
                        ModParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(3, 5));
                    }
        }

        if (getHealth() > 0.0F && !isSpectator()) {
            AABB aabb;
            if (isPassenger() && !Objects.requireNonNull(getVehicle()).isRemoved()) {
                aabb = getBoundingBox().minmax(getVehicle().getBoundingBox()).inflate(0.5, 0, 0.5);
            } else aabb = getBoundingBox().inflate(0.5, 0.25, 0.5);

            List<AbstractSunOrb> list = level().getEntitiesOfClass(AbstractSunOrb.class, aabb);
            List<AbstractSunOrb> list1 = Lists.newArrayList();

            for (AbstractSunOrb entity : list) {
//                if (entity.getType() == FWEntityTypes.PLANT_HEALING_SUN.get()) {
//                    list1.add(entity);
//                } else if (!entity.isRemoved()) touch(entity);
                if (entity.shouldGravitateTowardsPlants()) {
                    list1.add(entity);
                } else if (!entity.isRemoved()) touch(entity);
            }

            if (!list1.isEmpty()) touch(Util.getRandom(list1, random));
        }

        if (takeSunDelay > 0) {
            --takeSunDelay;
        }

        if (level().isClientSide) animationTick();
    }

    protected void touch(AbstractSunOrb orb) { orb.plantTouch(this); }

    @Override
    public void baseTick() {
        super.baseTick();

        float yDelta = (float) getDeltaMovement().y;
        float fall = onGround() ? (fallAnim > 0 ? -0.05F : 0) : yDelta > 0 && yDelta < 0.1 || yDelta < -0 && yDelta > -0.05 ? 0 : yDelta;
        fallAnimO = fallAnim;

        if (!onGround()) {
            fallAnim = Mth.clamp(fallAnim + fall, -1, 0);
        } else fallAnim = Mth.clampedLerp(fallAnim, 0, 1);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide) {
            updatePersistentAnger((ServerLevel)level(), true);
//            if (getTarget() != null) {
//                getTarget().addEffect(new MobEffectInstance(MobEffects.GLOWING, 10, 0, false, false));
//            }
        }
        if (isPlantSleeping()) {
            sleepParticles();
            if (isCaffeinated()) { setSleepState(UNABLE_TO_SLEEP); }
            setSleepState(SLEEPING);
            if (getSleepDelay() > 0) setSleepDelay(getSleepDelay() - 1);
        } else {
            if (getSleepDelay() < defaultSleepDelay) {
                setSleepState(SLEEPING);
                setSleepDelay(Math.min(getSleepDelay() + 1, defaultSleepDelay));
            } else setSleepState(AWAKE);
        }
    }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 4) {
            stopAllActionAnimation();
            actionAnim(getAnimEvent()).start(tickCount);
        } else if (pId == 5) {
            makeParticles();
        } else {
            super.handleEntityEvent(pId);
        }
    }

    public void makeParticles() { }

    public void sendAnimEvent(int type) { sendAnimEvent(type, true); }
    public void sendAnimEvent(int type, boolean stopOtherAnim) {
        setAnimEvent(type);
        setAnimOverride(stopOtherAnim);
        level().broadcastEntityEvent(this, (byte) 4);
    }
    public void sendParticlesEvent() { level().broadcastEntityEvent(this, (byte) 5); }

    public List<BasePlant> getNearbyPlants(double dist) { return level().getEntitiesOfClass(BasePlant.class, getBoundingBox().inflate(dist)); }

    public double getAttackDamage() { return getAttributeValue(Attributes.ATTACK_DAMAGE) + Mth.clamp(getMorale()/50, 0, 2); }
    public double getActionSpeed() { return getAttributeValue(Attributes.ATTACK_SPEED); }

    @Override
    public int getRemainingPersistentAngerTime() {
        return entityData.get(REMAINING_ANGER_TIME);
    }

    @Override
    public void setRemainingPersistentAngerTime(int time) {
        entityData.set(REMAINING_ANGER_TIME, time);
    }

    @Override
    public @Nullable UUID getPersistentAngerTarget() {
        return persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID target) {
        persistentAngerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(random));
    }

    @Override
    public void die(@NotNull DamageSource source) {
        FloralWarfare.LOGGER.info("Plant {} died, message: '{}'", this, source.getLocalizedDeathMessage(this).getString());
        if (isTamed()) {
            setHealth(1);
            if (isPlantAlive()) {
                setPlantAlive(false);
                setSwoonTime(2400);
            }
            setRooted(false);
            setOrderedToSit(false);
            if (!level().isClientSide && level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES)) {
                Component deathMessage = getCombatTracker().getDeathMessage();
                if (getOwner() instanceof ServerPlayer) {
                    getOwner().sendSystemMessage(deathMessage);
                    getOwner().sendSystemMessage(Component.translatableWithFallback("entity.floral_warfare.plant_fallen", "%s has Fallen", getDisplayName()));
                }
            }
        } else {
            setSwoonTime(0);
            dead = true;
        }
        if (getSwoonTime() <= 0) super.die(source);
    }

    public void tame(Player player) {
        super.tame(player);
        addMorale(MoraleValue.ABSOLUTE_CINEMA.value(), MoraleEventType.EXTRINSIC);
        playSound(FWSounds.COLLECT_SUN.get());
    }

    @Override
    protected @NotNull MovementEmission getMovementEmission() { return MovementEmission.NONE; }

    @Override public @NotNull Vec3 getDeltaMovement() { return isRooted() ? Vec3.ZERO : super.getDeltaMovement(); }
    @Override public void setDeltaMovement(@NotNull Vec3 vec3) { if (!isRooted()) super.setDeltaMovement(vec3); }

    public boolean isTamable() { return !getType().is(FWTags.IS_NOT_TAMABLE); }

    @Override
    public boolean canBeSeenAsEnemy() { return super.canBeSeenAsEnemy() && isPlantAlive(); }

    public boolean isJumping() { return jumping; }

    @Override
    public boolean sleepingConditions() {
        return !isCaffeinated() && !isSleepState(UNABLE_TO_SLEEP) &&
                (getType().is(FWTags.SLEEPS_AT_DAY) && level().isDay() ||
                        getType().is(FWTags.SLEEPS_AT_NIGHT) && (level().isNight() || level().isRaining() || level().isThundering()));
    }

    public void calculateEntityAnimation(boolean includeHeight) {
        super.calculateEntityAnimation(includeHeight);
        float f = (float)Mth.length(this.getX() - this.xo, includeHeight ? this.getY() - this.yo : 0.0D, this.getZ() - this.zo);
        this.updateBodyRotationAnimation(f);
    }

    public void updateBodyRotationAnimation(float partialTick) {
        float f = Math.min(partialTick * 4.0F, 1.0F);
        bodyRotation.update(f, 0.4F);
    }

    ////////////////////////////////////// INTERACTION //////////////////////////////////////

    @Override public void push(@NotNull Entity entity) { if (!isRooted() || !onGround()) super.push(entity); }

    public boolean isPlantableOn(BlockState state) {
//        return getType().is(FWTags.AQUATIC_PLANT) == (state.getBlock() instanceof LiquidBlock);
        return !(state.getBlock() instanceof LiquidBlock);
    }

    public boolean canBePlantedOn() { return (!getType().is(FWTags.CANT_PLANT_ON) || !isTamed()); }

    public boolean canBePlantedAround() { return (!getType().is(FWTags.CANT_PLANT_ON) || !isTamed()); }

    public boolean ignorePacket() { return getBbWidth() < 0.8; }

    public SoundEvent getPacketSound() { return getType().is(FWTags.AQUATIC_PLANT) ? FWSounds.PLANTING_AQUATIC.get() : FWSounds.PLANTING.get(); }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        InteractionResult mobInteract = super.mobInteract(player, hand);

        if (isTamed() && !isPlantAlive()) {
            if (itemStack.is(FWItems.RADIANT_SUN.get())) {
                revivePlant(getMaxHealth());
                if (!player.getAbilities().instabuild) itemStack.shrink(1);
                return InteractionResult.SUCCESS;
            } else return mobInteract;
        }

        if ((itemStack.is(ItemTags.SWORDS) || itemStack.is(ItemTags.AXES)) && isOwnedBy(player) && player.isSecondaryUseActive()) {
            setAttackOnSight(!shouldAttackOnSight());
            setTarget(null);
            if (shouldAttackOnSight()) player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_aggro_true_desc", "Aggressive"), true);
            else player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_aggro_false_desc", "Neutral"), true);
            return InteractionResult.SUCCESS;
        }

        if (itemStack.is(FWTags.WATERING_CANS)) {
            setWetTick(60);
            if (wateringAnim) sendAnimEvent(5);
            return InteractionResult.SUCCESS;
        }
        if (itemStack.is(FWItems.RADIANT_SUN.get()) && !isTamed() && isTamable()) {
            tame(player);
            if (!player.getAbilities().instabuild) itemStack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        if (itemStack.is(FWItems.SEED_PACKET.get()) && isPacketable(player)) {
            Packetable.packetPlantPickup(player, hand, this);
            return InteractionResult.SUCCESS;
        }
        if (!isSleepState(UNABLE_TO_SLEEP) && !isCaffeinated() && itemStack.is(Items.COCOA_BEANS)) {
            setCaffeinated(true);
            itemStack.shrink(1);
            playSound(SoundEvents.GENERIC_EAT);
            return InteractionResult.SUCCESS;
        }
        if (getHealth() < getMaxHealth() && (itemStack.is(FWItems.SUN.get()) || itemStack.getItem() instanceof SunPouchItem && SunPouchItem.getSun(itemStack) > 0)) {
            if (itemStack.is(FWItems.SUN.get())) {
                if (!player.getAbilities().instabuild) itemStack.shrink(1);
            } else if (itemStack.getItem() instanceof SunPouchItem) {
                if (!player.getAbilities().instabuild) {
                    SunPouchItem.removeSun(itemStack, 1);
                }
            }
            heal(getMaxHealth() / Math.max(getSunCost(), 1));
            playSound(FWSounds.COLLECT_SUN.get());
            return InteractionResult.SUCCESS;
        } else if (isOwnedBy(player)) {
            if (!mobInteract.consumesAction()) {
                return sit(player);
            } else return mobInteract;
        }
        return mobInteract;
    }

    public InteractionResult sit(Player player) {
        if (!isPlantSleeping()) {
            setOrderedToSit(!isOrderedToSit());
            setRooted(isOrderedToSit());
            if (isOrderedToSit()) player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_sit_desc", "Sitting"), true);
            else player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_unsit_desc", "Following"), true);
        } else {
            player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_sleep_interact", "%s is asleep.", getName()), true);
        }
        jumping = false;
        navigation.stop();
        setTarget(null);
        return InteractionResult.SUCCESS;
    }

    public void revivePlant(float healAmount) {
        heal(healAmount);
        setSwoonTime(2400);
        setPlantAlive(true);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        amount = hurtOverride(source, amount);
        if (!level().isClientSide && getType().is(FWTags.SOLID_ENTITY)) setOrderedToSit(false);
        return super.hurt(source, amount);
    }

    public float hurtOverride(@NotNull DamageSource source, float amount) {
        amount -= Mth.clamp(getMorale()/50, 0, 2);
        if ((!(source.is(FWTags.PLANT_IMMUNE) || source.is(FWTags.PLANT_RESIST)) && source.is(FWTags.PLANT_WEAK)) || MobUtil.weakTO(this, source)) {
            amount *= 4;
        } else if ((source.is(FWTags.PLANT_RESIST)) || MobUtil.resistTO(this, source)) {
            amount *= 0.5F;
        }
        return amount;
    }

    @Override
    public boolean isInvulnerableTo(@NotNull DamageSource source) {
        return super.isInvulnerableTo(source) || MobUtil.immuneTO(this, source) || !isPlantAlive();
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (entity instanceof BasePlant) navigation.stop();
        super.doPush(entity);
    }

    @Override
    public boolean canCollideWith(@NotNull Entity entity) {
        return super.canCollideWith(entity) && !(entity instanceof BasePlant);
    }

    @Override
    public AbstractPlant extraData(AbstractPlant type) {
//        shouldPlantSleep(isPlantSleeping());
        setCaffeinated(isCaffeinated());
        setMorale(getMorale());
//        type.playHappyAnim(canMove());\
        setPersonality(getPersonality());
        return super.extraData(type);
    }

    ////////////////////////////////////// CLIENT DATA //////////////////////////////////////

    public void playAttackSound() {
        playSound(FWSounds.THROW.get());
    }
    public void playHydrateSound() {}
    public void playDehydrateSound() {}

    public AnimationState actionAnim(int i) {
        return switch (i) {
            case 1 -> actionAnim1;
            case 2 -> actionAnim2;
            case 3 -> actionAnim3;
            case 4 -> actionAnim4;
            case 5 -> actionAnim5;
            default -> actionAnim1;
        };
    }

    public void stopAllActionAnimation() {
        if (getAnimOverride()) {
            actionAnim1.stop();
            actionAnim2.stop();
            actionAnim3.stop();
            actionAnim4.stop();
            actionAnim5.stop();
        }
    }

    public boolean playIdleAnim() { return isPlantAlive() && !isPlantSleeping(); }
    public boolean playIdleLeafAnim() { return isPlantAlive() && !isPlantSleeping(); }
    public boolean playSleepStartAnim() { return isPlantAlive() && getSleepState().equals(SLEEPING); }
    public boolean playSleepStopAnim() { return isPlantAlive() && !getSleepState().equals(SLEEPING); }
    public boolean playSleepIdleAnim() { return isPlantAlive() && getSleepState().equals(SLEEPING) && getSleepDelay() <= 0; }

    public void animationTick() {
        idleAnim.animateWhen(playIdleAnim(), tickCount);
        idleLeafAnim.animateWhen(playIdleLeafAnim(), tickCount);
        sitAnim.animateWhen(isOrderedToSit() && canPerformActions(), tickCount);
        unSitAnim.animateWhen(!isOrderedToSit() && canPerformActions(), tickCount);
        dyingAnim.animateWhen(!isPlantAlive(), tickCount);
        reviveAnim.animateWhen(isPlantAlive(), tickCount);
        sleepStartAnim.animateWhen(playSleepStartAnim(), tickCount);
        sleepStopAnim.animateWhen(playSleepStopAnim(), tickCount);
        sleepIdleAnim.animateWhen(playSleepIdleAnim(), tickCount);

        if (isPlantAlive()) {
//            if (getSleepState().equals(START_SLEEP)) {
//                sleepStartAnim.animateWhen(getSleepState().equals(START_SLEEP), tickCount);
//                sleepIdleAnim.animateWhen(getSleepDelay() <= 0, tickCount);
//                sleepStopAnim.stop();
//            } else if (getSleepState().equals(IS_SLEEPING)) {
//                sleepStartAnim.stop();
//                sleepIdleAnim.stop();
//                sleepStopAnim.animateWhen(getSleepState().equals(IS_SLEEPING), tickCount);
//            } else {
//                sleepStartAnim.stop();
//                sleepStopAnim.stop();
//                sleepIdleAnim.stop();
//            }
            if (isPlantSleeping()) {
                float speed = getMood(IS_DEPRESSED) ? 0.6F : getMood(IS_SAD) ? 0.8F : 1;
                if (blink && tickCount % 20 * speed == 0) {
                    blink = false;
                } else if (tickCount % 20 * speed == 0) {
                    blink = true;
                }
            } else {
                --blinkInterval;
                if (blinkInterval <= 0) {
                    if (blink) {
                        blink = false;
                        blinkInterval = random.nextIntBetweenInclusive(120, 200);
                    } else {
                        blink = true;
                        blinkInterval = random.nextIntBetweenInclusive(10, 15);
                    }
                }
            }
        }
    }

    public void sleepParticles() {
        if (tickCount % random.nextIntBetweenInclusive(20, 30) == 0) {
            Vec3 eyePos = getEyePosition();
            Vec3 target = eyePos.add(Vec3.directionFromRotation(getViewXRot(tickCount), getViewYRot(tickCount)).scale(1));
            Vec3 offsetToTarget = target.subtract(eyePos);
            Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.35));

            level().addParticle(FWParticles.SLEEPING.get(), pos.x, pos.y, pos.z, 0, 10, 0);
        }
    }

    public void playHappyAnim(boolean set) {
        canPlayHappyAnimation = set;
    }
}
package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.OldUsersConverter;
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
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.GardenGrown;
import nokunami.floral_warfare.api.Packetable;
import nokunami.floral_warfare.client.render.EmotionUtils;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.ModParticleUtil;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingState;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;
import nokunami.floral_warfare.common.entity.ai.control.SmoothBodyControl;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantDefendAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantFollowOwnerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSitGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.PlantSleepGoal;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static nokunami.floral_warfare.client.render.TextureStateValue.*;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.*;

public abstract class AbstractPlant extends TamableAnimal implements NeutralMob, OwnableEntity, GardenGrown, Packetable {
    protected static final EntityDataAccessor<Optional<UUID>> GARDENER = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Boolean> CAN_PERFORM_ACTIONS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> PERSISTENT_PLANT = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> IS_PLANT_ALIVE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> IS_PROTECTED = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Optional<UUID>> PROTECTOR = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_UUID);
    protected static final EntityDataAccessor<Boolean> SLEEP = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> CAFFEINATED = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Float> MORALE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Float> TEMP_MORALE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Integer> PERSONALITY = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> FROM_PACKET = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> REMAINING_ANGER_TIME = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    public boolean shouldMove = false;
    public int sunCost = 0;
    public PlantSleepingTime sleepingTime = PlantSleepingTime.NOSLEEP;
    public PlantSleepingState sleepState = PlantSleepingState.NOTSLEEPING;
    public int defaultSleepDelay = 20;
    public int sleepDelay = 20;
    public boolean canSleep = true;
    public boolean blink = false;
    public int blinkInterval = 30;
    public int textureState = 0;
    public AnimationState idleAnim = new AnimationState();
    public AnimationState dyingAnim = new AnimationState();
    public AnimationState actionAnim1 = new AnimationState();
    public AnimationState actionAnim2 = new AnimationState();
    public AnimationState actionAnim3 = new AnimationState();
    public AnimationState sleepingStart = new AnimationState();
    public AnimationState sleepingStop = new AnimationState();
    public AnimationState sleeping = new AnimationState();
    public AnimationState happyAnim = new AnimationState();
    public boolean canPlayHappyAnimation = false;
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    private UUID persistentAngerTarget;
    public boolean stopAnim;
    public boolean stopOtherAnim;

    public AbstractPlant(EntityType<? extends AbstractPlant> type, Level level) {
        super(type, level);
        this.reassessTameGoals();
        this.setPersistenceRequired();
        this.setPlantPersonalityId(this.getRandom().nextIntBetweenInclusive(0, 5));
    }

    @Override
    public @NotNull SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor spawn, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType reason, @Nullable SpawnGroupData groupData, @Nullable CompoundTag tag) {
        this.setPersistenceRequired();
        this.setPlantPersonalityId(this.getRandom().nextIntBetweenInclusive(0, 5));
        return super.finalizeSpawn(spawn, difficulty, reason, groupData, tag);
    }

    @Override
    public boolean canBeCollidedWith() {
        if (this.getType().is(FWTags.REINFORCE_MINT) || this.getType().is(FWTags.SOLID_ENTITY)) return true;
        return super.canBeCollidedWith();
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new PlantSleepGoal(this, false));
        if (!this.isPlantSleeping()) {
            this.goalSelector.addGoal(1, new PlantLookAtPlayerGoal(this, 5));
            this.goalSelector.addGoal(1, new PlantSitGoal(this));
            this.goalSelector.addGoal(2, new PlantRandomLookAroundGoal(this));
            this.goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 6, 3, false));

            this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
            this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
            this.targetSelector.addGoal(2, new PlantDefendAttackGoal(this, true));
            this.targetSelector.addGoal(3, (new HurtByTargetGoal(this)).setAlertOthers());
        }
        this.targetSelector.addGoal(8, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10)
                .add(Attributes.ATTACK_DAMAGE, 2)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                ;
    }

    @Override
    protected @NotNull BodyRotationControl createBodyControl() {
        return new SmoothBodyControl(this);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide)
            animationTick();
        if (this.isDeadOrDying()) {
            this.setPlantAlive(false);
        }

        if (this.isPlantSleeping()) {
            if (this.isCaffeinated())
                this.shouldPlantSleep(false);
            if (tickCount % this.random.nextIntBetweenInclusive(20, 40) == 0) {
                Vec3 eyePos = this.getEyePosition();
                Vec3 target = eyePos.add(Vec3.directionFromRotation(this.getViewXRot(this.tickCount), this.getViewYRot(this.tickCount)).scale(1));
                Vec3 offsetToTarget = target.subtract(eyePos);
                Vec3 pos = eyePos.add(offsetToTarget.normalize().scale(0.35));

                this.level().addParticle(FWParticles.SLEEPING.get(), pos.x, pos.y, pos.z, 0, 10, 0);
            }
        }

        if (this.isPlantSleeping()) {
            setSleepingState(PlantSleepingState.START);
            setSleepDelay(Math.max(getSleepDelay() - 1, 0));
        } else {
            if (getSleepDelay() < defaultSleepDelay) {
                setSleepingState(PlantSleepingState.STOP);
                setSleepDelay(Math.min(getSleepDelay() + 1, defaultSleepDelay));
            } else {
                setSleepingState(PlantSleepingState.NOTSLEEPING);
            }
        }


        if (this.getType().is(FWTags.THAWING_PLANTS)) {
            List<Mob> list = this.level().getEntitiesOfClass(Mob.class, this.getBoundingBox().inflate(5), c -> c.getTicksFrozen() > 0 && !(c instanceof Enemy));
            for (Mob target : list) {
                if (target.getTarget() != this && this.getTarget() != target) {
                    if (tickCount % 60 == 0) {
                        target.setTicksFrozen(target.getTicksFrozen() - 80);
                        ModParticleUtil.spawnWideParticlesOnEntity(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(3, 5));
                    }
                }
            }
        }
    }

    public void animationTick() {
        idleAnim.animateWhen(this.isPlantAlive(), tickCount);
        dyingAnim.animateWhen(!this.isPlantAlive(), tickCount);

        if (getSleepingState().equals(PlantSleepingState.START)) {
            sleepingStart.animateWhen(getSleepingState().equals(PlantSleepingState.START), tickCount);
            sleeping.animateWhen(getSleepDelay() <= 0, tickCount);
            sleepingStop.stop();
        } else if (getSleepingState().equals(PlantSleepingState.STOP)) {
            sleepingStart.stop();
            sleeping.stop();
            sleepingStop.animateWhen(getSleepingState().equals(PlantSleepingState.STOP), tickCount);
        } else {
            sleepingStart.stop();
            sleepingStop.stop();
            sleeping.stop();
        }

        if (this.isPlantAlive()) {
            if (this.isPlantSleeping()) {
                float speed = this.getMood(IS_DEPRESSED) ? 0.6F : this.getMood(IS_SAD) ? 0.8F : 1;
                if (textureState == sleepAlt && this.tickCount % 30 * speed == 0) {
                    textureState = sleep;
                    blink = false;
                } else if (this.tickCount % 30 * speed == 0) {
                    textureState = sleepAlt;
                    blink = true;
                }
            } else {
                --blinkInterval;
                if (blinkInterval <= 0) {
                    if (blink) {
                        blink = false;
                        blinkInterval = this.random.nextIntBetweenInclusive(120, 200);
                    } else {
                        blink = true;
                        blinkInterval = this.random.nextIntBetweenInclusive(10, 15);
                    }
                }
            }
        } else {
            textureState = downOrDead;
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            this.updatePersistentAnger((ServerLevel)this.level(), true);
        }
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(GARDENER, Optional.empty());
        this.entityData.define(CAN_PERFORM_ACTIONS, true);
        this.entityData.define(PERSISTENT_PLANT, false);
        this.entityData.define(IS_PLANT_ALIVE, true);
        this.entityData.define(IS_PROTECTED, false);
        this.entityData.define(PROTECTOR, Optional.empty());
        this.entityData.define(SLEEP, false);
        this.entityData.define(CAFFEINATED, false);
        this.entityData.define(MORALE, 10F);
        this.entityData.define(TEMP_MORALE, 0F);
        this.entityData.define(PERSONALITY, 0);
        this.entityData.define(FROM_PACKET, false);
        this.entityData.define(REMAINING_ANGER_TIME, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (this.getGardenerUUID() != null)
            tag.putUUID("Gardener", this.getGardenerUUID());
        tag.putBoolean("CanPerformActions", this.canPerformActions());
        tag.putBoolean("PersistentPlant", this.isPersistentPlant());
        tag.putBoolean("IsProtected", this.isProtected());
        if (this.getProtectorUUID() != null)
            tag.putUUID("Protector", this.getProtectorUUID());
        tag.putBoolean("Sleeping", this.isPlantSleeping());
        tag.putBoolean("Caffeinated", this.isCaffeinated());
        tag.putFloat("Morale", this.getMorale());
        tag.putFloat("TempMorale", this.getTempMorale());
        tag.putBoolean("CanMove", this.canMove());
        tag.putInt("Personality", this.getPlantPersonalityId());

        tag.putBoolean("FromPacket", this.fromPacket());

        this.addPersistentAngerSaveData(tag);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        UUID gardenerUUID;
        if (tag.hasUUID("Gardener")) gardenerUUID = tag.getUUID("Gardener");
        else {
            String s = tag.getString("Gardener");
            gardenerUUID = OldUsersConverter.convertMobOwnerIfNecessary(this.getServer(), s);
        }

        if (gardenerUUID != null) this.setGardenerUUID(gardenerUUID);

        this.shouldPerformActions(tag.getBoolean("CanPerformActions"));
        this.setPersistentPlant(tag.getBoolean("PersistentPlant"));
        this.isCurrentlyProtected(tag.getBoolean("IsProtected"));
        if (tag.hasUUID("Protector"))
            this.setProtectorUUID(tag.getUUID("Protector"));
        this.shouldPlantSleep(tag.getBoolean("Sleeping"));
        this.setCaffeinated(tag.getBoolean("Caffeinated"));
        this.setMorale(tag.getFloat("Morale"));
        this.setTempMorale(tag.getFloat("TempMorale"));
        this.shouldMove(tag.getBoolean("CanMove"));
        this.setPlantPersonalityId(tag.getInt("Personality"));

        this.setFromPacket(tag.getBoolean("FromPacket"));

        this.readPersistentAngerSaveData(level(), tag);
    }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 4) {
            actionAnim1.start(tickCount);
            if (stopOtherAnim) {
                actionAnim2.stop();
                actionAnim3.stop();
            }
        } else if (pId == 5) {
            actionAnim2.start(tickCount);
            if (stopOtherAnim) {
                actionAnim1.stop();
                actionAnim3.stop();
            }
        } else if (pId == 6) {
            actionAnim3.start(tickCount);
            if (stopOtherAnim) {
                actionAnim1.stop();
                actionAnim2.stop();
            }
        } else if (pId == 7) {
            makeParticles();
        } else {
            super.handleEntityEvent(pId);
        }
    }

    public void makeParticles() {
    }

    public void startActionAnim1Event(boolean stopOtherAnim) {
        this.stopOtherAnim = stopOtherAnim;
        this.level().broadcastEntityEvent(this, (byte) 4);
    }
    public void startActionAnim2Event(boolean stopOtherAnim) {
        this.stopOtherAnim = stopOtherAnim;
        this.level().broadcastEntityEvent(this, (byte) 5);
    }
    public void startActionAnim3Event(boolean stopOtherAnim) {
        this.stopOtherAnim = stopOtherAnim;
        this.level().broadcastEntityEvent(this, (byte) 6);
    }
    public void sendAnimEvent(int type) {
        sendAnimEvent(type, true);
    }
    public void sendAnimEvent(int type, boolean stopOtherAnim) {
        this.stopOtherAnim = stopOtherAnim;
        type = 3 + Mth.clamp(type, 1, 3);
        this.level().broadcastEntityEvent(this, (byte) type);
    }
    public void sendParticlesEvent() {
        this.level().broadcastEntityEvent(this, (byte) 7);
    }

    @Override
    public int getRemainingPersistentAngerTime() {
        return this.entityData.get(REMAINING_ANGER_TIME);
    }

    @Override
    public void setRemainingPersistentAngerTime(int time) {
        this.entityData.set(REMAINING_ANGER_TIME, time);
    }

    @Override
    public @Nullable UUID getPersistentAngerTarget() {
        return persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID target) {
        this.persistentAngerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    public boolean isShaking() {
        return false;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        FloralWarfare.LOGGER.info("Plant {} died, message: '{}'", this, source.getLocalizedDeathMessage(this).getString());
        super.die(source);
    }

    @Override
    public @Nullable UUID getGardenerUUID() {
        return this.entityData.get(GARDENER).orElse(null);
    }

    public void setGardenerUUID(@Nullable UUID uuid) {
        this.entityData.set(GARDENER, Optional.ofNullable(uuid));
    }

    @Override
    public void setTame(boolean tamed) {
        super.setTame(tamed);
        double currentHealth = this.getAttributeBaseValue(Attributes.MAX_HEALTH);
        if (tamed) {
            if (currentHealth <= 20)
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(currentHealth + 10);
            this.setHealth((float) currentHealth + 10);
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(currentHealth);
        }
    }

    public void tame(Player player) {
        this.setTame(true);
        this.setOwnerUUID(player.getUUID());
        this.setPersistentPlant(true);
        if (player instanceof ServerPlayer) {
            FWCriteriaTriggers.TAME_PLANT.trigger((ServerPlayer)player, this);
        }
        this.addMorale(MoraleValue.ABSOLUTE_CINEMA.value(), MoraleEventType.EXTRINSIC);
        this.shouldMove(true);
        this.playSound(FWSounds.COLLECT_SUN.get());
    }

    @Override
    public boolean canAttack(@NotNull LivingEntity target) {
        return !this.isOwnedBy(target) && super.canAttack(target);
    }

    public boolean canPerformActions() {
        return this.entityData.get(CAN_PERFORM_ACTIONS);
    }

    public void shouldPerformActions(boolean actions) {
        this.entityData.set(CAN_PERFORM_ACTIONS, actions);
    }

    public boolean isShouldMove() {
        return shouldMove;
    }

    public void setShouldMove(boolean b) {
        this.shouldMove = b;
    }

    public int getSunCost() {
        return this.sunCost;
    }

    public void setSunCost(int cost) {
        this.sunCost = cost;
    }

    public PlantSleepingTime getSleepingTime() {
        return sleepingTime;
    }

    public void setSleepingTime(PlantSleepingTime sleepingTime) {
        this.sleepingTime = sleepingTime;
    }

    public PlantSleepingState getSleepingState() {
        return sleepState;
    }

    public void setSleepingState(PlantSleepingState state) {
        this.sleepState = state;
    }

    public void setDefaultSleepDelay(int delay) {
        this.defaultSleepDelay = delay;
    }

    public int getSleepDelay() {
        return this.sleepDelay;
    }

    public void setSleepDelay(int sleepDelay) {
        this.sleepDelay = sleepDelay;
    }

    public void canSleep(boolean sleep) {
        canSleep = sleep;
    }

    public boolean isPersistentPlant() {
        return this.entityData.get(PERSISTENT_PLANT);
    }

    public void setPersistentPlant(boolean set) {
        this.entityData.set(PERSISTENT_PLANT, set);
    }

    public boolean isPlantAlive() {
        return this.entityData.get(IS_PLANT_ALIVE);
    }

    public void setPlantAlive(boolean set) {
        this.entityData.set(IS_PLANT_ALIVE, set);
    }

    public boolean isProtected() {
        return this.entityData.get(IS_PROTECTED);
    }

    public void isCurrentlyProtected(boolean set) {
        this.entityData.set(IS_PROTECTED, set);
    }

    @Nullable
    public UUID getProtectorUUID() {
        return this.entityData.get(PROTECTOR).orElse(null);
    }

    public void setProtectorUUID(@Nullable UUID uuid) {
        this.entityData.set(PROTECTOR, Optional.ofNullable(uuid));
    }

    public Entity getParent() {
        UUID uuid = this.getProtectorUUID();
        if (uuid != null && !this.level().isClientSide) {
            return ((ServerLevel) this.level()).getEntity(uuid);
        }
        return null;
    }

    public void setParent(Entity entity) {
        this.setProtectorUUID(entity.getUUID());
    }

    public boolean isPlantSleeping() {
        return this.entityData.get(SLEEP);
    }

    public void shouldPlantSleep(boolean set) {
        this.entityData.set(SLEEP, set);
    }

    public boolean isCaffeinated() {
        return this.entityData.get(CAFFEINATED);
    }

    public void setCaffeinated(boolean set) {
        this.entityData.set(CAFFEINATED, set);
    }

    public float getMorale() {
        return this.entityData.get(MORALE);
    }

    public void setMorale(float set) {
        this.entityData.set(MORALE, set);
    }

    public float getTempMorale() {
        return this.entityData.get(TEMP_MORALE);
    }

    public void setTempMorale(float set) {
        this.entityData.set(TEMP_MORALE, set);
    }

    public float getAllMorale() {
        return this.getMorale() + this.getTempMorale();
    }

    public void addMorale(float set, MoraleEventType type) {
        this.setMorale(this.getMorale() + EmotionUtils.calculateMorale(this, set, type));
    }

    public boolean getMood(PlantMood mood) {
        if (mood.equals(IS_DEPRESSED)) return this.getAllMorale() <= -15;
        else if (mood.equals(IS_SAD)) return this.getAllMorale() <= 0;
        else if (mood.equals(IS_VERY_HAPPY)) return this.getAllMorale() >= 50;
        else if (mood.equals(IS_HAPPY)) return this.getAllMorale() >= 20;
        return false;
    }

    public int getPlantPersonalityId() {
        return this.entityData.get(PERSONALITY);
    }

    public void setPlantPersonalityId(int id) {
//        PlantPersonality personality;
//        personality = switch (id) {
//            case 1 -> PlantPersonality.CHEERFUL;
//            case 2 -> PlantPersonality.COURAGEOUS;
//            case 3 -> PlantPersonality.DETERMINED;
//            case 4 -> PlantPersonality.INSECURE;
//            case 5 -> PlantPersonality.NARCISSISTIC;
//            case 6 -> PlantPersonality.NEUROTIC;
//            case 7 -> PlantPersonality.SAGE;
//            default -> PlantPersonality.MOOD;
//        };
        this.entityData.set(PERSONALITY, id);
    }

    public boolean getPlantPersonality(int id) {
        return this.getPlantPersonalityId() == id;
    }

    public boolean canMove() {
        return this.shouldMove;
    }

    public void shouldMove(boolean set) {
        this.shouldMove = set;
    }

    public void playHappyAnim(boolean set) {
        this.canPlayHappyAnimation = set;
    }

    public boolean isPlantableOn(BlockState state) {
        return this.getType().is(FWTags.AQUATIC_PLANT) ? state.getBlock() instanceof LiquidBlock : !(state.getBlock() instanceof LiquidBlock);
    }

    public boolean canBePlantedOn() {
        return (!this.getType().is(FWTags.CANT_PLANT_ON) || !this.isTame());
    }

    public boolean canBePlantedAround() {
        return (!this.getType().is(FWTags.CANT_PLANT_ON) || !this.isTame());
    }

    public boolean ignorePacket() {
        return this.getBbWidth() < 0.8;
    }

    @Override
    protected @NotNull MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    @Override
    public @NotNull Vec3 getDeltaMovement() {
        return isShouldMove() ? super.getDeltaMovement() : Vec3.ZERO;
    }

    @Override
    public void setDeltaMovement(@NotNull Vec3 vec3) {
        if (isShouldMove()) super.setDeltaMovement(vec3);
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.is(FWItems.RADIANT_SUN.get()) && !this.isTame() && this.isTamable()) {
            this.tame(player);
            return InteractionResult.SUCCESS;
        }
        if (this.getHealth() < this.getMaxHealth() && itemStack.is(FWItems.SUN.get())) {
            this.heal(this.getMaxHealth() / Math.max(this.getSunCost(), 1));
            if (!player.getAbilities().instabuild) itemStack.shrink(1);
            this.playSound(FWSounds.COLLECT_SUN.get());
            return InteractionResult.SUCCESS;
        }
        if (itemStack.is(FWItems.SEED_PACKET.get()) && this.isPacketable(player)) {
            Packetable.packetPlantPickup(player, hand, this);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    public boolean isTamable() {
        return !this.getType().is(FWTags.IS_NOT_TAMABLE);
    }

    @Override
    public boolean isPacketable(Player player) {
        return this.isTame() ? this.getOwner() != null && this.getOwner().is(player) : this.getTarget() == null;
    }

    @Override
    public boolean fromPacket() {
        return this.entityData.get(FROM_PACKET);
    }

    @Override
    public void setFromPacket(boolean fromPacket) {
        this.entityData.set(FROM_PACKET, fromPacket);
    }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        Packetable.saveDefaultDataToPacketTag(this, stack);
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        Packetable.loadDefaultDataFromBucketTag(this, tag);
    }

    @Override
    public ItemStack getPacketItemStack() {
        ItemStack result = self().getPickResult();
        if (result == null) {
            SeedPacketItem packet = SeedPacketItem.fromEntityType(self().getType());
            if (packet != null)
                result = new ItemStack(packet);
            else
                result = ItemStack.EMPTY;
        }
        return result;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if ((!(source.is(FWTags.PLANT_IMMUNE) || source.is(FWTags.PLANT_RESIST)) && source.is(FWTags.PLANT_WEAK)) || MobUtil.weakTO(this, source)) {
            amount *= 4;
        } else if ((source.is(FWTags.PLANT_RESIST)) || MobUtil.resistTO(this, source)) {
            amount *= 0.5F;
        }
        return super.hurt(source, amount);
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (source.is(FWTags.PLANT_IMMUNE) || MobUtil.immuneTO(this, source)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        ItemStack result = self().getPickResult();
        if (result == null) {
            SeedPacketItem egg = SeedPacketItem.fromEntityType(self().getType());
            if (egg != null)
                result = new ItemStack(egg);
            else
                result = ItemStack.EMPTY;
        }
        return result;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob ageableMob) {
        return null;
    }

    public <T extends AbstractPlant> T convertPlant(EntityType<?> type, boolean transferInv) {
        if (this.isRemoved()) return null;
        else {
            T t = (T) type.create(this.level());
            if (t == null) return null;
            else {
                t.copyPosition(this);
                t.setBaby(this.isBaby());
                t.setNoAi(this.isNoAi());
                if (this.hasCustomName()) {
                    t.setCustomName(this.getCustomName());
                    t.setCustomNameVisible(this.isCustomNameVisible());
                }

                if (this.isPersistenceRequired()) {
                    t.setPersistenceRequired();
                }

                t.setInvulnerable(this.isInvulnerable());
                if (transferInv) {
                    t.setCanPickUpLoot(this.canPickUpLoot());

                    for(EquipmentSlot equipmentslot : EquipmentSlot.values()) {
                        ItemStack itemstack = this.getItemBySlot(equipmentslot);
                        if (!itemstack.isEmpty()) {
                            t.setItemSlot(equipmentslot, itemstack.copyAndClear());
                            t.setDropChance(equipmentslot, this.getEquipmentDropChance(equipmentslot));
                        }
                    }
                }

                t = (T) extraData(t);

                this.level().addFreshEntity(t);
                if (this.isPassenger()) {
                    Entity entity = this.getVehicle();
                    this.stopRiding();
                    t.startRiding(entity, true);
                }

                this.discard();
                return t;
            }
        }
    }

    public AbstractPlant extraData(AbstractPlant type) {

        if (this.isTame()) type.tame((Player) this.getOwner());
        if (this.getGardener() != null) type.setGardenerUUID(this.getGardenerUUID());
        type.shouldPerformActions(this.canPerformActions());
        type.shouldPlantSleep(this.isPlantSleeping());
        type.setCaffeinated(this.isCaffeinated());
        type.setMorale(this.getMorale());
        type.playHappyAnim(this.canMove());
        type.setPlantPersonalityId(this.getPlantPersonalityId());

        return type;
    }

    public static class PlantLookAtPlayerGoal extends LookAtPlayerGoal {
        private final AbstractPlant plant;

        public PlantLookAtPlayerGoal(AbstractPlant pMob, float pLookDistance) {
            super(pMob, Player.class, pLookDistance);
            plant = pMob;
        }

        @Override
        public boolean canUse() {
            return plant.canPerformActions() && !plant.isPlantSleeping() && !plant.getMood(IS_DEPRESSED) && super.canUse();
        }
    }

    public static class PlantRandomLookAroundGoal extends RandomLookAroundGoal {
        private final AbstractPlant plant;

        public PlantRandomLookAroundGoal(AbstractPlant pMob) {
            super(pMob);
            plant = pMob;
        }

        @Override
        public boolean canUse() {
            return plant.canPerformActions() && !plant.isPlantSleeping() && !plant.getMood(IS_DEPRESSED) && super.canUse();
        }
    }
}

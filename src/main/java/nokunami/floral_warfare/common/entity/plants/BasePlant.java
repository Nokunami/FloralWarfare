package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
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
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FrostedIceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import nokunami.floral_warfare.common.FWParticleUtil;
import nokunami.floral_warfare.common.entity.EmotionUtils;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.*;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

import static nokunami.floral_warfare.common.entity.MobUtil.EffectUtil.effectUtil;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public abstract class BasePlant extends AbstractPlant implements NeutralMob {
//    private static final EntityDataAccessor<PlantSleepingState> SLEEP_STATE = SynchedEntityData.defineId(BasePlant.class, FWEntityDataSerializers.SLEEPING_STATE);
    private static final EntityDataAccessor<Boolean> CAFFEINATED = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Float> MORALE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TEMP_MORALE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<String> PERSONALITY = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.STRING);

    private static final EntityDataAccessor<Integer> REMAINING_ANGER_TIME = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXP = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> WET = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> WET_TICK = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Boolean> ACT = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> ACT_TICK = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);

    public int frostWalker = 0;
    private UUID persistentAngerTarget;
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);

    public boolean canPlayHappyAnimation = false;
    public boolean wateringAnim = false;

    public BasePlant(EntityType<? extends BasePlant> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        setPathfindingMalus(BlockPathTypes.LEAVES, 0);
        if (getType().is(FWEntityTypeTags.PEPPER_MINT)) {
            setPathfindingMalus(BlockPathTypes.LAVA, 0);
            setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
            setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
        }
        if (getType().is(FWEntityTypeTags.WINTER_MINT)) {
            setPathfindingMalus(BlockPathTypes.WATER, 0);
            setPathfindingMalus(BlockPathTypes.DANGER_POWDER_SNOW, 0);
        }
        spawnWithPersonality();
        blink(10);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    public void spawnWithPersonality() { Personality.setRandom(this); }

    // -------------------------------- [ DATA ] -------------------------------- //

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
//        entityData.define(SLEEP_STATE, AWAKE);
        entityData.define(CAFFEINATED, false);
        entityData.define(MORALE, 10F);
        entityData.define(TEMP_MORALE, 0F);
        entityData.define(PERSONALITY, "floral_warfare:mood");
        entityData.define(EXP, 0);
        entityData.define(REMAINING_ANGER_TIME, 0);
        entityData.define(WET, false);
        entityData.define(WET_TICK, 0);
        entityData.define(ACT, false);
        entityData.define(ACT_TICK, 0F);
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
        tag.putBoolean("Wet", isWet());
        tag.putInt("WetTick", getWetTick());
        tag.putBoolean("Act", isAct());
        tag.putFloat("ActTick", getActTick());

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
        setWet(tag.getBoolean("Wet"));
        setWetTick(tag.getInt("WetTick"));
        setAct(tag.getBoolean("Act"));
        setActTick(tag.getFloat("ActTick"));

        readPersistentAngerSaveData(level(), tag);
    }

    public boolean canPerformActions() { return isPlantAlive() && !isPlantSleeping() && super.canPerformActions(); }

    public int getFrostWalker() { return frostWalker; }
    public void setFrostWalker(int level) { frostWalker = level; }

    public void setWateringAnim() { wateringAnim = true; }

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

    public void setWet(boolean override) { entityData.set(WET, override); }
    public boolean isWet() { return entityData.get(WET); }

    public void setWetTick(int tick) { entityData.set(WET_TICK, tick); }
    public int getWetTick() { return entityData.get(WET_TICK); }

    public void setAct(boolean override) { entityData.set(ACT, override); }
    public boolean isAct() { return entityData.get(ACT); }

    public void setActTick(float tick) { entityData.set(ACT_TICK, tick); }
    public float getActTick() { return entityData.get(ACT_TICK); }

    @Override
    public void saveToPacketTag(ItemStack stack) {
        super.saveToPacketTag(stack);
        CompoundTag tag = stack.getOrCreateTag();
//        if (isPersistentPlant()) tag.putBoolean("PersistentPlant", isPersistentPlant());
        if (isCaffeinated()) tag.putBoolean("Caffeinated", isCaffeinated());
        if (isTamed()) {
            tag.putFloat("Morale", getMorale());
            tag.putString("Personality", getPersonality());
            tag.putInt("ExpPoints", getExp());
        }
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
//        if (tag.contains("PersistentPlant")) setPersistentPlant(tag.getBoolean("PersistentPlant"));
        if (tag.contains("Caffeinated")) setCaffeinated(tag.getBoolean("Caffeinated"));
        if (tag.contains("Morale")) setMorale(tag.getFloat("Morale"));
        if (tag.contains("Personality")) setPersonality(tag.getString("Personality"));
        if (tag.contains("ExpPoints")) setExp(tag.getInt("ExpPoints"));
    }

    // -------------------------------- [ ENTITY LOGIC ] -------------------------------- //

    @Override
    public boolean canBeCollidedWith() {
        if (getType().is(FWEntityTypeTags.SOLID_ENTITY)) return true;
        return super.canBeCollidedWith();
    }

    @Override
    protected void onChangedBlock(@NotNull BlockPos pos) {
        if (getType().is(FWEntityTypeTags.WINTER_MINT)) {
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
        goalSelector.addGoal(0, new PlantSleepGoal<>(this, false));
        goalSelector.addGoal(1, new FollowOwnerVehicleGoal(this));
        goalSelector.addGoal(2, new PlantFollowOwnerGoal(this, 1, 4, 3));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        personalityGoals();
    }

    public void targetingGoals() {
        goalSelector.addGoal(2, new TargetSwitchingGoal(this));
        targetSelector.addGoal(0, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(1, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
        targetSelector.addGoal(5, new PlantNearestTargetGoal(this));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    public void personalityGoals() {
        goalSelector.addGoal(3, new CheerUpNearbyPlantsGoal(this));
    }

    @Override
    public void tick() {
        super.tick();

        if (shouldDecrementTempMorale()) {
            setTempMorale(Math.max(getTempMorale() - 1, 0));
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

        if (getType().is(FWEntityTypeTags.THAWING_PLANTS)) {
            List<Mob> list = level().getEntitiesOfClass(Mob.class, getBoundingBox().inflate(5), c -> c.getTicksFrozen() > 0 && !(c instanceof Enemy));
            for (Mob target : list)
                if (target.getTarget() != this && getTarget() != target)
                    if (tickCount % 60 == 0) {
                        target.setTicksFrozen(target.getTicksFrozen() - 80);
                        FWParticleUtil.particleSpawner(level(), position(), ParticleTypes.FLAME, this, UniformInt.of(3, 5));
                        effectUtil(target, FWEffects.CHILLED_EFFECT).decrement();
                        effectUtil(target, FWEffects.FREEZE_EFFECT).clear();
                    }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!level().isClientSide) {
            updatePersistentAnger((ServerLevel)level(), true);
        }
//        if (isPlantSleeping() && tickCount > 20) {
//            sleepParticles();
//            if (isCaffeinated()) { setSleepState(UNABLE_TO_SLEEP); }
//            setSleepState(SLEEPING);
//            if (getSleepDelay() > 0) setSleepDelay(getSleepDelay() - 1);
//        } else {
//            if (getSleepDelay() < getDefaultSleepDelay()) {
//                setSleepDelay(Math.min(getSleepDelay() + 1, getDefaultSleepDelay()));
//            } else setSleepState(AWAKE);
//        }
    }

    @Override
    public void tickPoseStates() {
        super.tickPoseStates();
        if (hasPlantPose(PlantPose.SLEEP)) {
//            if (getSleepDelay() <= 0) sleepParticles();
            if (getAnimDelay() <= 0) sleepParticles();
        }
    }

    public boolean shouldDecrementTempMorale() { return !hasEffect(FWEffects.FLORAL_CHEER.get()); }

    public double getAttackDamage() { return Mth.clamp(getAttributeValue(Attributes.ATTACK_DAMAGE), 0.5, Double.MAX_VALUE) + Mth.clamp((getMorale() - 20) / 50, 0, 2); }
    public double getActionSpeed() { return Mth.clamp(getAttributeValue(Attributes.ATTACK_SPEED), 0.5, Double.MAX_VALUE); }
    public double getFollowRange() { return getAttributeValue(Attributes.FOLLOW_RANGE); }

    @Override public int getRemainingPersistentAngerTime() { return entityData.get(REMAINING_ANGER_TIME); }
    @Override public void setRemainingPersistentAngerTime(int time) { entityData.set(REMAINING_ANGER_TIME, time); }

    @Override public @Nullable UUID getPersistentAngerTarget() { return persistentAngerTarget; }
    @Override public void setPersistentAngerTarget(@Nullable UUID target) { persistentAngerTarget = target; }

    @Override public void startPersistentAngerTimer() { setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(random)); }

//    @Override
//    public void die(@NotNull DamageSource source) {
//        FloralWarfare.LOGGER.info("Plant {} died, message: '{}'", this, source.getLocalizedDeathMessage(this).getString());
//        if (isTamed()) {
//            setHealth(1);
//            if (isPlantAlive()) {
//                setPlantAlive(false);
//                setSwoonTime(2400);
//            }
//            setRooted(false);
//            setOrderedToSit(false);
//            if (!level().isClientSide && level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES)) {
//                Component deathMessage = getCombatTracker().getDeathMessage();
//                if (getOwner() instanceof ServerPlayer) {
//                    getOwner().sendSystemMessage(deathMessage);
//                    getOwner().sendSystemMessage(Component.translatableWithFallback("entity.floral_warfare.plant_fallen", "%s has Fallen", getDisplayName()));
//                }
//            }
//        } else {
//            setSwoonTime(0);
//            dead = true;
//        }
//        if (getSwoonTime() <= 0) super.die(source);
//    }

    public void tame(Player player) {
        super.tame(player);
        addMorale(MoraleValue.ABSOLUTE_CINEMA.value(), MoraleEventType.EXTRINSIC);
        playSound(FWSounds.COLLECT_SUN.get());
    }

    @Override public boolean canBeSeenAsEnemy() { return super.canBeSeenAsEnemy() && isPlantAlive(); }

    public boolean isJumping() { return jumping; }

    @Override
    public boolean sleepingConditions() {
        return !isCaffeinated() && (
                level().isDay() ? getType().is(FWEntityTypeTags.SLEEPS_DURING_DAY) :
                level().isRainingAt(blockPosition()) || level().isThundering() ? getType().is(FWEntityTypeTags.SLEEPS_DURING_CLOUDY_DAY)
                        : level().isNight() && getType().is(FWEntityTypeTags.SLEEPS_DURING_NIGHT)) && super.sleepingConditions();
    }

    @Override
    public void revivePlant(float healAmount) {
        super.revivePlant(healAmount);
        blink(10);
    }

    @Override
    protected boolean canRide(@NotNull Entity vehicle) {
        return !isRooted() && super.canRide(vehicle);
    }

    // -------------------------------- [ INTERACTION ] -------------------------------- //

    @Override public void push(@NotNull Entity entity) { if (!isRooted() || !onGround()) super.push(entity); }

    @Override
    public PlantTileType getTileType() {
        return getType().is(FWEntityTypeTags.AQUATIC_PLANT) ? PlantTileTypes.WATER.getType() : super.getTileType();
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        InteractionResult mobInteract = super.mobInteract(player, hand);
        InteractionResult itemInteract = itemStack.interactLivingEntity(player, this, hand);

        if (isTamed() && !isPlantAlive()) {
            if (itemStack.is(FWItems.RADIANT_SUN.get())) {
                revivePlant(getMaxHealth());
                if (!player.getAbilities().instabuild) itemStack.shrink(1);
                return InteractionResult.SUCCESS;
            } else return mobInteract;
        }

//        if (itemStack.is(FWItemTags.WATERING_CANS)) {
//            setWetTick(60);
//            if (wateringAnim) broadcastAnimEvent(5);
//            return InteractionResult.SUCCESS;
//        }
        if (itemStack.is(FWItems.RADIANT_SUN.get()) && !isTamed() && isTamable()) {
            tame(player);
            if (!player.getAbilities().instabuild) itemStack.shrink(1);
            return InteractionResult.SUCCESS;
        }
//        if (itemStack.is(FWItems.SEED_PACKET.get()) && isPacketable(player)) {
//            Packetable.packetPlantPickup(player, hand, this);
//            return InteractionResult.SUCCESS;
//        }
//        if (!isSleepState(UNABLE_TO_SLEEP) && !isCaffeinated() && itemStack.is(Items.COCOA_BEANS)) {
        if (isPlantSleeping() && !isCaffeinated() && itemStack.is(Items.COCOA_BEANS)) {
            setCaffeinated(true);
            itemStack.shrink(1);
            playSound(SoundEvents.GENERIC_EAT);
            return InteractionResult.SUCCESS;
        }/* else if (isOwnedBy(player) && isTamed()) {
            if (!mobInteract.consumesAction() && !itemInteract.consumesAction() && plantProperties().isAbleToMove()) {
                return sit(player, !isOrderedToSit(), true);
            } else return mobInteract;
        }*/
        return mobInteract;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        amount = hurtOverride(source, amount);
        if (!level().isClientSide && getType().is(FWEntityTypeTags.SOLID_ENTITY)) setOrderedToSit(false);
        return super.hurt(source, amount);
    }

    public float hurtOverride(@NotNull DamageSource source, float amount) {
        amount -= Mth.clamp(getMorale()/50, 0, 2);
        if ((!(source.is(FWDamageTags.PLANT_IMMUNE) || source.is(FWDamageTags.PLANT_RESIST)) && source.is(FWDamageTags.PLANT_WEAK)) || MobUtil.weakTO(this, source)) {
            amount *= 4;
        } else if ((source.is(FWDamageTags.PLANT_RESIST)) || MobUtil.resistTO(this, source)) {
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
    public <T extends AbstractPlant> T extraData(T type) {
        if (type instanceof BasePlant plant) {
            plant.setCaffeinated(isCaffeinated());
            plant.setMorale(getMorale());
            plant.setPersonality(getPersonality());
        }
        return super.extraData(type);
    }

    // -------------------------------- [ CLIENT ] -------------------------------- //

    public void playHydrateSound() {}
    public void playDehydrateSound() {}

    public boolean playIdleAnim() { return isPlantAlive() && !isPlantSleeping(); }
    public boolean playIdleLeafAnim() { return isPlantAlive() && !isPlantSleeping(); }
    public boolean playSitAnim() { return isOrderedToSit() && hasPlantPose(PlantPose.SIT) && canPerformActions(); }
    public boolean playUnsitAnim() { return !isOrderedToSit() && hasPlantPose(PlantPose.UN_SIT) && canPerformActions(); }
//    public boolean playSleepStartAnim() { return isPlantAlive() && getSleepState().equals(SLEEPING) && tickCount > 20; }
//    public boolean playSleepStopAnim() { return isPlantAlive() && !getSleepState().equals(SLEEPING) && tickCount > 20; }
    public boolean playSleepIdleAnim() { return isPlantAlive() && isPlantSleeping() && getAnimDelay() <= 0; }

    public void animationTick() {
//        spawnAnim.animateWhen(hasPlantPose(PlantPose.SPAWN), tickCount);
        idleAnim.animateWhen(playIdleAnim(), tickCount);
        leafAnim.animateWhen(playIdleLeafAnim(), tickCount);
        sitAnim.animateWhen(hasPlantPose(PlantPose.SIT), tickCount);
        unSitAnim.animateWhen(hasPlantPose(PlantPose.UN_SIT), tickCount);
        dyingAnim.animateWhen(hasPlantPose(PlantPose.DYING), tickCount);
        reviveAnim.animateWhen(hasPlantPose(PlantPose.REVIVED), tickCount);
        pottedAnim.animateWhen(isPotted(), tickCount);
        hidingAnim.animateWhen(hasPlantPose(PlantPose.HIDING), tickCount);
        unhideAnim.animateWhen(hasPlantPose(PlantPose.UNHIDE), tickCount);
        sleepStartAnim.animateWhen(hasPlantPose(PlantPose.SLEEP), tickCount);
        sleepStopAnim.animateWhen(hasPlantPose(PlantPose.WAKING_UP), tickCount);
        sleepIdleAnim.animateWhen(playSleepIdleAnim(), tickCount);
    }

    public void blinkTick() {
        super.blinkTick();
        if (isPlantAlive()) {
            if (isPlantSleeping() && getAnimDelay() <= 0) {
                float speed = getMood(IS_DEPRESSED) ? 0.6F : getMood(IS_SAD) ? 0.8F : 1;
                if (blink && tickCount % 20 * speed == 0) {
                    blink = false;
                } else if (tickCount % 20 * speed == 0) {
                    blink = true;
                }
            } else {
                --blinkInterval;
                if (blinkInterval <= 0) {
                    if (blink) blink(false, random.nextIntBetweenInclusive(120, 200));
                    else blink(random.nextIntBetweenInclusive(10, 15));
                }
            }
        } else {
            blink = true;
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
}
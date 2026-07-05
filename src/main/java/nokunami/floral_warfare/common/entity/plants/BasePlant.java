package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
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
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.FWParticleUtil;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.EmotionUtils;
import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.ai.MoraleValue;
import nokunami.floral_warfare.common.entity.ai.PlantMood;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.misc.*;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWPersonalities;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

import static nokunami.floral_warfare.common.entity.MobUtil.EffectUtil.effectUtil;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;
import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_SAD;

public abstract class BasePlant extends AbstractPlant implements NeutralMob, IPlantAction {
    private static final EntityDataAccessor<Boolean> CAFFEINATED = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Float> MORALE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TEMP_MORALE = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<String> PERSONALITY = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.STRING);

    private static final EntityDataAccessor<Integer> REMAINING_ANGER_TIME = SynchedEntityData.defineId(BasePlant.class, EntityDataSerializers.INT);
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
//        setPathfindingMalus(BlockPathTypes.LEAVES, 0);
//        if (getType().is(FWEntityTypeTags.PEPPER_MINT)) {
//            setPathfindingMalus(BlockPathTypes.LAVA, 0);
//            setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0);
//            setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0);
//        }
//        if (getType().is(FWEntityTypeTags.WINTER_MINT)) {
//            setPathfindingMalus(BlockPathTypes.WATER, 0);
//            setPathfindingMalus(BlockPathTypes.DANGER_POWDER_SNOW, 0);
//        }
//        if (getType().is(FWEntityTypeTags.AQUATIC_PLANT)) {
//            setPathfindingMalus(BlockPathTypes.WATER, 0);
//        }
        blink(30);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    public void spawnWithPersonality() {
        if (isPersonality(FWPersonalities.DEFAULT.get()))
            Personality.setRandom(this);
    }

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
        entityData.define(CAFFEINATED, false);
        entityData.define(MORALE, 10F);
        entityData.define(TEMP_MORALE, 0F);
        entityData.define(PERSONALITY, FWPersonalities.DEFAULT.get().getOrCreateDescriptionId());
        entityData.define(REMAINING_ANGER_TIME, 0);
        entityData.define(WET, false);
        entityData.define(WET_TICK, 0);
        entityData.define(ACT, false);
        entityData.define(ACT_TICK, 20F);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Caffeinated", isCaffeinated());
        tag.putFloat("Morale", getMorale());
        tag.putFloat("TempMorale", getTempMorale());
        tag.putString("Personality", getPersonalityId());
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
        setPersonalityId(tag.getString("Personality"));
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

    public void setPersonalityId(String id) { entityData.set(PERSONALITY, id); }
    public String getPersonalityId() { return entityData.get(PERSONALITY); }
    public Personality getPersonality() { return Personality.getPersonality(this); }
    public boolean isPersonality(Personality personality) { return Personality.getPersonality(this) == personality; }

    public void setWet(boolean override) { entityData.set(WET, override); }
    public boolean isWet() { return entityData.get(WET); }

    public void setWetTick(int tick) { entityData.set(WET_TICK, tick); }
    public int getWetTick() { return entityData.get(WET_TICK); }

    public void setAct(boolean override) { entityData.set(ACT, override); }
    public boolean isAct() { return entityData.get(ACT); }

    public void setActTick(float tick) { entityData.set(ACT_TICK, tick); }
    public float getActTick() { return entityData.get(ACT_TICK); }

    @Override
    public void saveToPacketTag(ItemStack stack, boolean isTamed, boolean isBaby) {
        super.saveToPacketTag(stack, isTamed, isBaby);
        CompoundTag tag = stack.getOrCreateTag();
        if (isCaffeinated()) tag.putBoolean("Caffeinated", isCaffeinated());
        if (isTamed) {
            tag.putFloat("Morale", getMorale());
            tag.putString("Personality", getPersonalityId());
        }
    }

    @Override
    public void loadFromPacketTag(CompoundTag tag) {
        super.loadFromPacketTag(tag);
        if (tag.contains("Caffeinated")) setCaffeinated(tag.getBoolean("Caffeinated"));
        if (tag.contains("Morale")) setMorale(tag.getFloat("Morale"));
        if (tag.contains("Personality")) setPersonalityId(tag.getString("Personality"));
    }

    // -------------------------------- [ ENTITY LOGIC ] -------------------------------- //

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
            goalSelector.addGoal(1, new FloatGoal(this) {
                @Override
                public boolean canUse() {
                    return super.canUse() && !isRooted() && !isPlantSleeping() && isAbleToMove();
                }
            });
        }
        goalSelector.addGoal(0, new PlantSleepGoal<>(this, false));
        goalSelector.addGoal(5, new PlantLookAtPlayerGoal(this, 5));
        goalSelector.addGoal(8, new PlantRandomLookAroundGoal(this));
        targetingGoals();
        movementGoals();
        personalityGoals();
    }

    public void targetingGoals() {
        targetSelector.addGoal(1, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(2, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, new HurtByTargetGoal(this, AbstractPlant.class) {
            @Override
            public boolean canUse() {
                return super.canUse() && canPerformActions();
            }
        });
//        targetSelector.addGoal(4, new CustomHurtByGoal(this, AbstractPlant.class).setAlertOthers());
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    public void movementGoals() {
        goalSelector.addGoal(2, new FollowOwnerVehicleGoal(this));
        goalSelector.addGoal(3, new PlantFollowOwnerGoal(this, 1, 4, 3));
    }

    public void personalityGoals() { goalSelector.addGoal(3, new CheerUpNearbyPlantsGoal(this)); }

    @Override
    public void tick() {
        super.tick();

//        if (getTarget() != null) {
//            getTarget().addEffect(new MobEffectInstance(MobEffects.GLOWING, 10));
//        }

        if (shouldDecrementTempMorale()) setTempMorale(Math.max(getTempMorale() - 1, 0));
        wetTick();
        thawTick();
    }

    protected void wetTick() {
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
    }

    protected void thawTick() {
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
    }

    @Override
    public void tickPoseStates() {
        super.tickPoseStates();
        if (hasPlantPose(PlantPose.SLEEP)) {
            if (getAnimDelay() <= 0) sleepParticles();
        }
    }

    public boolean shouldDecrementTempMorale() { return !hasEffect(FWEffects.FLORAL_CHEER.get()); }

    public double getAttackDamage() { return super.getAttackDamage() + Mth.clamp((getMorale() - 20) / 50, 0, 2); }

    @Override public int getRemainingPersistentAngerTime() { return entityData.get(REMAINING_ANGER_TIME); }
    @Override public void setRemainingPersistentAngerTime(int time) { entityData.set(REMAINING_ANGER_TIME, time); }

    @Override public @Nullable UUID getPersistentAngerTarget() { return persistentAngerTarget; }
    @Override public void setPersistentAngerTarget(@Nullable UUID target) { persistentAngerTarget = target; }

    @Override public void startPersistentAngerTimer() { setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(random)); }

    public void tame(Player player) {
        super.tame(player);
        spawnWithPersonality();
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

    @Override protected boolean canRide(@NotNull Entity vehicle) { return !isRooted() && super.canRide(vehicle); }

    // -------------------------------- [ INTERACTION ] -------------------------------- //

    @Override public void push(@NotNull Entity entity) { if (!isRooted() || !onGround()) super.push(entity); }

    @Override
    public boolean isPushable() {
        return super.isPushable();
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (isPlantSleeping() && !isCaffeinated() && itemStack.is(Items.COCOA_BEANS)) {
            setCaffeinated(true);
            itemStack.shrink(1);
            playSound(SoundEvents.GENERIC_EAT);
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        amount = hurtOverride(source, amount);
        return super.hurt(source, amount);
    }

    public float hurtOverride(@NotNull DamageSource source, float amount) {
        amount -= Mth.clamp(getMorale() / 50, 0, 2);
//        if (PlantFamily.weakTo(this, source)) {
//            amount *= 4;
//        } else if (PlantFamily.resistantTo(this, source)) {
//            amount *= 0.5F;
//        }
        amount *= PlantFamily.weakTo(this, source) ? 4 : PlantFamily.resistantTo(this, source) ? 0.5F : 1;
        return amount;
    }

    @Override
    public boolean isInvulnerableTo(@NotNull DamageSource source) {
        return super.isInvulnerableTo(source) || PlantFamily.immuneTo(this, source) || !isPlantAlive();
    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (entity instanceof BasePlant basePlant) basePlant.navigation.stop();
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
            plant.setPersonalityId(getPersonalityId());
        }
        return super.extraData(type);
    }

    @Override
    public void displayInfo(Player player, List<AlmanacText> almanacTexts) {
        super.displayInfo(player, almanacTexts);
        almanacTexts.add(AlmanacText.component(Component.translatableWithFallback(FWIdentifiers.AlmanacTooltip.experience, "Exp: %s", getExp())));
        if (getActTick() != getDefaultDelay())
            almanacTexts.add(AlmanacText.component(Component.translatableWithFallback(FWIdentifiers.AlmanacTooltip.actDelay, "Action time: %s (%s)", Math.round(getActTick() / 20), getActTick())));
    }

    // -------------------------------- [ CLIENT ] -------------------------------- //

    public void playHydrateSound() {}
    public void playDehydrateSound() {}

    public boolean playIdleAnim() { return !hasPlantPose(PlantPose.SPAWN) && isPlantAlive() && !isPlantSleeping(); }
    public boolean playIdleLeafAnim() { return isPlantAlive() && !isPlantSleeping(); }
//    public boolean playSleepIdleAnim() { return isPlantAlive() && isPlantSleeping() && getAnimDelay() <= 0; }

    public void animationTick() {
        idleAnim.animateWhen(playIdleAnim(), tickCount);
        leafAnim.animateWhen(playIdleLeafAnim(), tickCount);
        sitAnim.animateWhen(hasPlantPose(PlantPose.SIT), tickCount);
        unSitAnim.animateWhen(hasPlantPose(PlantPose.UN_SIT), tickCount);
        dyingAnim.animateWhen(hasPlantPose(PlantPose.DYING), tickCount);
        reviveAnim.animateWhen(hasPlantPose(PlantPose.REVIVED), tickCount);
        pottedAnim.animateWhen(isPotted(), tickCount);
        hidingAnim.animateWhen(hasPlantPose(PlantPose.HIDING), tickCount);
        unhideAnim.animateWhen(hasPlantPose(PlantPose.UNHIDE), tickCount);
        sleepStartAnim.animateWhen(hasPlantPose(PlantPose.SLEEPING), tickCount);
        sleepStopAnim.animateWhen(hasPlantPose(PlantPose.WAKING_UP), tickCount);
        sleepIdleAnim.animateWhen(hasPlantPose(PlantPose.SLEEP), tickCount);
        transforming.animateWhen(hasPlantPose(PlantPose.TRANSFORMING), tickCount);
        transformed.animateWhen(hasPlantPose(PlantPose.TRANSFORMED), tickCount);
    }

    public void blinkTick() {
        super.blinkTick();
        if (isPlantAlive()) {
            if (isPlantSleeping() && getAnimDelay() <= 0) {
                float speed = getMood(IS_DEPRESSED) ? 0.6F : getMood(IS_SAD) ? 0.8F : 1;
                if (blink && tickCount % 20 * speed == 0) blink = false;
                else if (tickCount % 20 * speed == 0) blink = true;
            } else {
                --blinkInterval;
                if (blinkInterval <= 0) {
                    if (blink) blink(false, random.nextIntBetweenInclusive(120, 200));
                    else blink(random.nextIntBetweenInclusive(10, 15));
                }
            }
        } else blink = true;
    }

    public void sleepParticles() {
        if (tickCount % random.nextIntBetweenInclusive(20, 30) == 0) {
            Vec3 eyePos = getEyePosition();
            Vec3 pos = eyePos.add(eyePos.add(Vec3.directionFromRotation(getViewXRot(tickCount), getViewYRot(tickCount)).scale(1))
                    .subtract(eyePos)
                    .normalize().scale(0.35));

            level().addParticle(FWParticles.SLEEPING.get(), pos.x, pos.y, pos.z, 0, 10, 0);
        }
    }

//    @Override
//    public void seedPacketList(Player player, List<Component> textList, ItemStack stack) {
//        super.seedPacketList(player, textList, stack);
//        if (isTamed()) {
//            if (isCaffeinated()) textList.add(Component.literal("| ").append(Component.translatableWithFallback("desc.floral_warfare.packet.caffeinated", "Caffeinated")).withStyle(ChatFormatting.GRAY));
//            textList.add(Component.translatableWithFallback("desc.floral_warfare.packet.morale", "Morale: %s", getMorale()).withStyle(ChatFormatting.GRAY));
//            textList.add(Component.translatableWithFallback("desc.floral_warfare.packet.personality", "Personality: %s", getPersonality()).withStyle(ChatFormatting.GRAY));
//        }
//    }

    // -------------------------------- [ PLANT ACTION ] -------------------------------- //

    @Override public ActionConfig actConfig() { return new ActionConfig(); }

//    @Override public boolean canUseActionGoal(Entity target) { return false; }

    @Override public void preAction() { broadcastAnimEvent(1, false); }

    @Override public void performAction(double damage) { }

    @Override public void postActionTick() { }

    @Override public void resetAction() { }

//    @Override
//    public void startAction() {
//        double baseValue = getActionSpeed();
//        float randomValue = Mth.randomBetweenInclusive(random, getStartAnimDelay(), getDefaultDelay());
//        setActTick(Mth.clamp(randomValue, getStartAnimDelay(), getDefaultDelay()));
//    }
}
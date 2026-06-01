package nokunami.floral_warfare.common.entity.plants;

import com.google.common.collect.Lists;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.Team;
import net.minecraftforge.common.Tags;
import nokunami.floral_warfare.FWIdentifiers;
import nokunami.floral_warfare.api.common.IGardenGrown;
import nokunami.floral_warfare.api.common.ISleepingPlant;
import nokunami.floral_warfare.api.common.Packetable;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.PlantProperties;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingState;
import nokunami.floral_warfare.common.entity.ai.control.PlantBodyRotation;
import nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl;
import nokunami.floral_warfare.common.entity.sunOrb.AbstractSunOrb;
import nokunami.floral_warfare.common.item.PlantCosmeticItem;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.item.SunPouchItem;
import nokunami.floral_warfare.common.network.syncher.FWEntityDataSerializers;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWBiomeTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

import static nokunami.floral_warfare.common.entity.MobUtil.isEntityHurt;
import static nokunami.floral_warfare.common.entity.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.entity.ai.PlantSleepingState.AWAKE;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.normalHealth;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.normalTamedHealth;

public abstract class AbstractPlant extends PathfinderMob implements IGardenGrown, Packetable, ISleepingPlant {
//    private static final EntityDataAccessor<Boolean> PERSISTENT_PLANT = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_PLANT_ALIVE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> TAMED = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SITTING = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> ROOT_STATUS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SLEEPING = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> AGE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> AGE_LOCKED = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_BABY = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> GROWTH_STAGE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SWOON_TIME = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Optional<UUID>> OWNER = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Optional<UUID>> GARDENER = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_UUID);
//    private static final EntityDataAccessor<Boolean> FROM_PACKET = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ANIM_EVENT = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> ANIM_OVERRIDE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SYNCED_ACT_ID = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> AGGRO = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<PlantPose> PLANT_POSE = SynchedEntityData.defineId(AbstractPlant.class, FWEntityDataSerializers.PLANT_POSE);
    private static final EntityDataAccessor<Optional<BlockPos>> POT_POS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);
    private static final EntityDataAccessor<Integer> ANIM_DELAY = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
//    private static final EntityDataAccessor<Integer> STATE_ANIM_ID = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);

    public final WalkAnimationState customWalkAnim = new WalkAnimationState();
    public final WalkAnimationState bodyRotation = new WalkAnimationState();
    public float
            brightnessLayer, brightnessLayerO,
            idleTick, idleTickO,
            fallAnim, fallAnimO,
            ageIdleTick,
            landTick, landTickO, landTickTime;

    public boolean blink = false, landed = false, sendDeathMsg = false;
    public int blinkIntervalO, blinkInterval = 30, takeSunDelay;
    public PlantSleepingState sleepState = AWAKE;
    public PlantSleepingState defaultSleepState = AWAKE;
    public AnimationState
            spawnAnim = new AnimationState(),
            idleAnim = new AnimationState(),
            leafAnim = new AnimationState(),
            sitAnim = new AnimationState(),
            unSitAnim = new AnimationState(),
            dyingAnim = new AnimationState(),
            reviveAnim = new AnimationState(),
            pottedAnim = new AnimationState(),
            hidingAnim = new AnimationState(),
            unhideAnim = new AnimationState(),
            sleepStartAnim = new AnimationState(),
            sleepStopAnim = new AnimationState(),
            sleepIdleAnim = new AnimationState(),
            actionAnim1 = new AnimationState(), // Primary Action
            actionAnim2 = new AnimationState(), // Misc
            actionAnim3 = new AnimationState(), // Misc
            actionAnim4 = new AnimationState(), // Happy Animation State/Misc
            actionAnim5 = new AnimationState(); // Watering Animation State/Misc

    protected AbstractPlant(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        reassessTameGoals();
        moveControl = createMoveControl();
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
//        setPersistentPlant(false);
        setPlantAlive(true);
        setRooted(true);
        setSwoonTime(2400);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    // ----- [ DATA ]

    protected void defineSynchedData() {
        super.defineSynchedData();
//        entityData.define(PERSISTENT_PLANT, false);
        entityData.define(IS_PLANT_ALIVE, true);
        entityData.define(TAMED, false);
        entityData.define(ROOT_STATUS, true);
        entityData.define(SITTING, false);
        entityData.define(SLEEPING, false);
        entityData.define(AGE, 0);
        entityData.define(AGE_LOCKED, false);
        entityData.define(IS_BABY, false);
        entityData.define(GROWTH_STAGE, 0);
        entityData.define(SWOON_TIME, 2400);
        entityData.define(OWNER, Optional.empty());
        entityData.define(GARDENER, Optional.empty());
//        entityData.define(FROM_PACKET, false);
        entityData.define(ANIM_EVENT, 0);
        entityData.define(ANIM_OVERRIDE, false);
        entityData.define(SYNCED_ACT_ID, 0);
        entityData.define(AGGRO, true);
        entityData.define(PLANT_POSE, PlantPose.SPAWN);
        entityData.define(POT_POS, Optional.empty());
        entityData.define(ANIM_DELAY, 0);
//        entityData.define(STATE_ANIM_ID, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
//        tag.putBoolean("PersistentPlant", isPersistentPlant());
        tag.putBoolean("Living", isPlantAlive());
        tag.putBoolean("IsTamed", isTamed());
        tag.putBoolean("Sitting", isOrderedToSit());
        tag.putBoolean("Rooted", isRooted());
        tag.putBoolean("PlantSleeping", isPlantSleeping());
        tag.putInt("PlantAge", getAge());
        tag.putBoolean("AgeLock", isAgeLocked());
        tag.putBoolean("IsBaby", isPlantBaby());
        tag.putInt("GrowthStage", getGrowthStage());
//        tag.putBoolean("FromPacket", fromPacket());
        tag.putInt("AnimEvent", getAnimEvent());
        tag.putBoolean("AnimOverride", getAnimOverride());
        tag.putInt("SyncedActId", getSyncedActId());
//        if (getOwnerUUID() != null) tag.putUUID("Owner", getOwnerUUID());
//        if (getGardenerUUID() != null) tag.putUUID("Gardener", getGardenerUUID());
        addGardenGrownData(tag);
        tag.putBoolean("AggroState", shouldAttackOnSight());
        tag.putString("PlantPose", getPlantPose().getId());
        getPotPos().ifPresent((pos) -> {
            tag.putInt("PottedX", pos.getX());
            tag.putInt("PottedY", pos.getY());
            tag.putInt("PottedZ", pos.getZ());
        });
        tag.putInt("AnimDelay", getAnimDelay());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
//        setPersistentPlant(tag.getBoolean("PersistentPlant"));
        setPlantAlive(tag.getBoolean("Living"));
        setTame(tag.getBoolean("IsTamed"));
        setOrderedToSit(tag.getBoolean("Sitting"));
        setRooted(tag.getBoolean("Rooted"));
        setPlantSleeping(tag.getBoolean("PlantSleeping"));
        setAge(tag.getInt("PlantAge"));
        setAgeLock(tag.getBoolean("AgeLock"));
        setPlantBaby(tag.getBoolean("IsBaby"));
        setGrowthStage(tag.getInt("GrowthStage"));
//        setFromPacket(tag.getBoolean("FromPacket"));
        setAnimEvent(tag.getInt("AnimEvent"));
        setAnimOverride(tag.getBoolean("AnimOverride"));
        setSyncedActId(tag.getInt("SyncedActId"));
        readGardenGrownData(tag, getServer());
        setAttackOnSight(tag.getBoolean("AggroState"));
//        setPlantPose(PlantPose.values()[tag.getInt("PlantPose")]);
        setPlantPose(tag.getString("PlantPose"));
        if (tag.contains("PottedX", 99) && tag.contains("PottedY", 99) && tag.contains("PottedZ", 99)) {
            BlockPos blockpos = new BlockPos(tag.getInt("PottedX"), tag.getInt("PottedY"), tag.getInt("PottedZ"));
            setPotPos(blockpos);
            if (!firstTick) setPosToPot(blockpos);
        }
        setAnimDelay(tag.getInt("AnimDelay"));
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> key) {
        if (IS_BABY.equals(key)) refreshDimensions();
        if (SITTING.equals(key)) refreshDimensions();
        if (PLANT_POSE.equals(key)) refreshDimensions();
        super.onSyncedDataUpdated(key);
    }

//    public boolean isPersistentPlant() { return entityData.get(PERSISTENT_PLANT); }
//    public void setPersistentPlant(boolean set) { entityData.set(PERSISTENT_PLANT, set); }

    public boolean isPlantAlive() { return entityData.get(IS_PLANT_ALIVE); }
    public void setPlantAlive(boolean set) { entityData.set(IS_PLANT_ALIVE, set); }

    @Override public boolean isTamed() { return entityData.get(TAMED); }
    @Override public void setTame(boolean tame) { entityData.set(TAMED, tame); }

    public boolean isOrderedToSit() { return entityData.get(SITTING); }
    public void setOrderedToSit(boolean shouldSit) { entityData.set(SITTING, shouldSit); }

    public boolean isRooted() { return entityData.get(ROOT_STATUS); }
    public void setRooted(boolean root) { entityData.set(ROOT_STATUS, root); }

    @Override public boolean isPlantSleeping() { return entityData.get(SLEEPING); }
    @Override public void setPlantSleeping(boolean sleep) { entityData.set(SLEEPING, sleep); }

    public int getAge() { return entityData.get(AGE); }
    public void setAge(int age) { entityData.set(AGE, age); }

    public boolean isAgeLocked() { return entityData.get(AGE_LOCKED); }
    public void setAgeLock(boolean b) { entityData.set(AGE_LOCKED, b); }

    public boolean isPlantBaby() { return entityData.get(IS_BABY); }
    public void setPlantBaby(boolean b) { entityData.set(IS_BABY, b); }

    public int getGrowthStage() { return entityData.get(GROWTH_STAGE); }
    public void setGrowthStage(int i) { entityData.set(GROWTH_STAGE, i); }

    public void setSwoonTime(int time) { entityData.set(SWOON_TIME, time); }
    public int getSwoonTime() { return entityData.get(SWOON_TIME); }

    @Override public @Nullable UUID getOwnerUUID() { return entityData.get(OWNER).orElse(null); }
    public void setOwnerUUID(@Nullable UUID pUuid) { entityData.set(OWNER, Optional.ofNullable(pUuid)); }

    @Override public @Nullable UUID getGardenerUUID() { return entityData.get(GARDENER).orElse(null); }
    public void setGardenerUUID(@Nullable UUID uuid) { entityData.set(GARDENER, Optional.ofNullable(uuid)); }

//    @Override public boolean isPacketable(Player player) { return isTamed() ? getOwner() != null && getOwner().is(player) : getTarget() == null; }

//    @Override public boolean fromPacket() { return entityData.get(FROM_PACKET); }
//    @Override public void setFromPacket(boolean fromPacket) { entityData.set(FROM_PACKET, fromPacket); }

    @Override public void saveToPacketTag(ItemStack stack) { Packetable.saveDefaultDataToPacketTag(this, stack); }
    @Override public void loadFromPacketTag(CompoundTag tag) { Packetable.loadDefaultDataFromBucketTag(this, tag); }

    public void setAnimEvent(int anim) { entityData.set(ANIM_EVENT, anim); }
    public int getAnimEvent() { return entityData.get(ANIM_EVENT); }

    public void setAnimOverride(boolean override) { entityData.set(ANIM_OVERRIDE, override); }
    public boolean getAnimOverride() { return entityData.get(ANIM_OVERRIDE); }

    public void setSyncedActId(int id) { entityData.set(SYNCED_ACT_ID, id); }
    public int getSyncedActId() { return entityData.get(SYNCED_ACT_ID); }

    public void setAttackOnSight(boolean attack) { entityData.set(AGGRO, attack); }
    public boolean shouldAttackOnSight() { return entityData.get(AGGRO); }

    public PlantPose getPlantPose() { return entityData.get(PLANT_POSE); }
    public void setPlantPose(PlantPose pose) { entityData.set(PLANT_POSE, pose); }
    public void setPlantPose(String pose) { setPlantPose(PlantPose.getAsString(pose)); }
    public boolean hasPlantPose(PlantPose pose) { return getPlantPose().equals(pose); }

    public Optional<BlockPos> getPotPos() { return entityData.get(POT_POS); }
    public void setPotPos(BlockPos pos) { entityData.set(POT_POS, Optional.of(pos)); }
    public void clearPotPos() { entityData.set(POT_POS, Optional.empty()); }
    public boolean isPotted() { return getPotPos().isPresent(); }
    public void setPosToPot(BlockPos pos) { setPos(pos.getX() + 0.5, pos.getY() + 0.6875, pos.getZ() + 0.5); }

    public int getAnimDelay() { return entityData.get(ANIM_DELAY); }
    public void setAnimDelay(int delay) { entityData.set(ANIM_DELAY, delay); }

    public <T extends AbstractPlant> T convertPlant(EntityType<?> type, boolean transferInv) {
        if (isRemoved()) return null;
        else {
            T t = (T) type.create(level());
            if (t == null) return null;
            else {
                t.copyPosition(this);
                t.setPlantBaby(isPlantBaby());
                t.setNoAi(isNoAi());
                if (hasCustomName()) {
                    t.setCustomName(getCustomName());
                    t.setCustomNameVisible(isCustomNameVisible());
                }

                if (isPersistenceRequired()) {
                    t.setPersistenceRequired();
                }

                t.setInvulnerable(isInvulnerable());
                if (transferInv) {
                    t.setCanPickUpLoot(canPickUpLoot());

                    for(EquipmentSlot equipmentslot : EquipmentSlot.values()) {
                        ItemStack itemstack = getItemBySlot(equipmentslot);
                        if (!itemstack.isEmpty()) {
                            t.setItemSlot(equipmentslot, itemstack.copyAndClear());
                            t.setDropChance(equipmentslot, getEquipmentDropChance(equipmentslot));
                        }
                    }
                }

                t = (T) extraData(t);

                level().addFreshEntity(t);
                if (isPassenger()) {
                    Entity entity = getVehicle();
                    stopRiding();
                    t.startRiding(entity, true);
                }

                discard();
                return t;
            }
        }
    }

    public <T extends AbstractPlant> T extraData(T type) {
        if (isTamed()) type.tame((Player) getOwner());
        if (getGardener() != null) type.setGardenerUUID(getGardenerUUID());
        return type;
    }

    public int getMaxLevel() { return plantProperties().maxLevel(); }
    public int getDefaultSleepDelay() { return plantProperties().defaultSleepDelay(); }

    public abstract PlantProperties plantProperties();

    public ItemStack getCosmeticItem() { return getItemBySlot(EquipmentSlot.HEAD); }

    // ----- [ ENTITY LOGIC ]

    @Override protected @NotNull BodyRotationControl createBodyControl() { return new PlantBodyRotation(this); }
    protected @NotNull MoveControl createMoveControl() { return new PlantMoveControl(this); }

    public boolean canBeLeashed(@NotNull Player player) { return !isLeashed(); }

    public void handleEntityEvent(byte pId) {
//        if (pId == 7) spawnTamingParticles(true);
//        else if (pId == 6) spawnTamingParticles(false);

        if (pId == 7) {
            plantedParticle();
        } else if (pId == 5) syncedActions(getSyncedActId());
        else if (pId == 4) {
            stopAllActionAnimation();
            actionAnim(getAnimEvent()).start(tickCount);
        }
        super.handleEntityEvent(pId);
    }

    @Override
    public void onSleepStart() {
        setPlantPose(PlantPose.SLEEP);
        setAnimDelay(getDefaultSleepDelay());
        ISleepingPlant.super.onSleepStart();
    }

    @Override
    public void onSleepStop() {
        setPlantPose(PlantPose.WAKING_UP);
        setAnimDelay(getDefaultSleepDelay());
        ISleepingPlant.super.onSleepStop();
    }

    public void syncedActions(int id) {
//        if (getSyncedActId() == 1) {
////            setSleepDelay(getDefaultSleepDelay());
//            setAnimDelay(getDefaultSleepDelay());
//        }
    }

    public void broadcastSyncedActionsEvent() { broadcastSyncedActionsEvent(0); }
    public void broadcastSyncedActionsEvent(int id) {
        setSyncedActId(id);
        level().broadcastEntityEvent(this, (byte) 5);
    }

    public void broadcastAnimEvent(int type) { broadcastAnimEvent(type, true); }
    public void broadcastAnimEvent(int type, boolean stopOtherAnim) {
        setAnimOverride(stopOtherAnim);
        setAnimEvent(type);
        level().broadcastEntityEvent(this, (byte) 4);
    }

    public List<AbstractPlant> getNearbyPlants(double dist) { return level().getEntitiesOfClass(AbstractPlant.class, getBoundingBox().inflate(dist)); }

    @Override
    public LookControl getLookControl() {
        return super.getLookControl();
    }

    /**
     * Called to update the entity's position/logic.
     * Ticks for both client and server.
     */
    @Override
    public void tick() {
        super.tick();
        tickPoseStates();

        if (level().isClientSide()) {
            blinkTick();
        }
        if (!isPlantAlive()) {
            blink = true;
        }
    }

    /**
     * Called every tick so the entity can update its state as required. For example, zombies and skeletons use this to
     * react to sunlight and start to burn.
     * Only ticks on server side.
     */
    @Override
    public void aiStep() {
        super.aiStep();

        if (isTamed()) {
            if (!isPlantAlive() && !isPotted()) setSwoonTime(getSwoonTime() - 1);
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
        } else if (isDeadOrDying()) setPlantAlive(false);

        if (getHealth() > 0 && !isSpectator()) {
            AABB aabb;
            if (isPassenger() && !Objects.requireNonNull(getVehicle()).isRemoved()) {
                aabb = getBoundingBox().minmax(getVehicle().getBoundingBox()).inflate(0.5, 0, 0.5);
            } else aabb = getBoundingBox().inflate(0.5, 0.25, 0.5);

            List<AbstractSunOrb> list = level().getEntitiesOfClass(AbstractSunOrb.class, aabb);
            List<AbstractSunOrb> list1 = Lists.newArrayList();

            for (AbstractSunOrb entity : list) {
                if (entity.shouldGravitateTowardsPlants()) {
                    list1.add(entity);
                } else if (!entity.isRemoved()) touch(entity);
            }

            if (!list1.isEmpty()) touch(Util.getRandom(list1, random));
        }

        if (takeSunDelay > 0) --takeSunDelay;

        ageTick();
        idleTick();
        tickBiome(level().getBiome(blockPosition()));
        if (level().isClientSide()) {
            animationTick();
        }

        float yDelta = (float) getDeltaMovement().y;
//        float fall = onGround() ? (fallAnim > 0 ? -0.05F : 0) : yDelta > 0 && yDelta < 0.1 || yDelta < -0 && yDelta > -0.05 ? 0 : yDelta;
        float fall = yDelta > 0.1F || yDelta < -0.1F ? yDelta : 0;
        fallAnimO = fallAnim;

        if (!onGround()) fallAnim = Mth.clamp(fallAnim + fall, -1, 1);
        else fallAnim = Mth.clampedLerp(fallAnim, 0, 1);
        landTick();

        if (isPotted()) {
            if (!checkPotExist()) clearPotPos();
            else {
                if (isPassenger()) stopRiding();
                if (isPlantAlive()) AbstractPotBlock.setOccupied(this, level(), true);
                setPosToPot(blockPosition());
                setDeltaMovement(Vec3.ZERO);
                hasImpulse = true;
            }
        }
    }

    protected void touch(AbstractSunOrb orb) { orb.plantTouch(this); }

    public void ageTick() {
        if (getAge() > getAgeLimit()) {
            if (!isAgeLocked()) {
                if (isPlantAlive() && !isPlantSleeping()) {
                    if (getAge() < 0) setAge(getAge() + 1);
                    else if (getAge() > 0) setAge(getAge() - 1);
                }
                if (getAge() <= 0) setPlantBaby(false);
            }
        }
        growUp();
    }

    protected void growUp() {
        if (getAge() >= 2999 && getGrowthStage() == 1 || getAge() >= -1 && getGrowthStage() == 2) playSound(FWSounds.GROWTH.get());
        if (getAge() == 3000 && getGrowthStage() == 0 || getAge() == 0 && getGrowthStage() == 2)
            if (tickCount % 30 == 0) {
                double d0 = random.nextGaussian() * 0.02, d1 = random.nextGaussian() * 0.02, d2 = random.nextGaussian() * 0.02;
                level().addParticle(FWParticles.WATER_DROPLET.get(), getRandomX(0.25), getRandomY(), getRandomZ(0.25), d0, d1, d2);
            }
    }

    public int getAgeLimit() { return getGrowthStage() < 0 ? 3000 : 0; }

    public void tickBiome(Holder<Biome> biome) {
        if (getType().is(FWEntityTypeTags.WINTER_MINT) && biome.is(FWBiomeTags.COLD_BIOMES)) {
            if (!level().isClientSide && isAlive() && tickCount % 30 == 0) heal(1);
            setTicksFrozen(Math.min(getTicksRequiredToFreeze(), getTicksFrozen() + 3));
        }
        if (getType().is(FWEntityTypeTags.PEPPER_MINT) && biome.is(FWBiomeTags.HOT_BIOMES)) {
            if (!level().isClientSide && isAlive() && tickCount % 30 == 0) heal(1);
        }
    }

    public void tickPoseStates() {
        if (getAnimDelay() > 0) setAnimDelay(getAnimDelay() - 1);
        PlantPose defaultPose = isPlantSleeping() ? PlantPose.SLEEP : PlantPose.STAND;

        if (hasPlantPose(PlantPose.SPAWN)) {
            if (tickCount <= 1) if (level().isClientSide()) plantedParticle();
            if (tickCount >= spawnAnimDuration()) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.UN_SIT)) {
//            if (sitTick++ >= sitAnimDuration()) setPlantPose(PlantPose.STAND);
            if (getAnimDelay() <= 0) setPlantPose(PlantPose.STAND);
        }
        if (hasPlantPose(PlantPose.SLEEP)) {
//            if (level().isClientSide() && getSleepDelay() > 0) incrementSleepDelay(-1);
//            if (getSleepDelay() > 0) incrementSleepDelay(-1);
        }
        if (hasPlantPose(PlantPose.WAKING_UP)) {
//            if (level().isClientSide() && getSleepDelay() > 0) incrementSleepDelay(-1);
//            if (getSleepDelay() > 0) incrementSleepDelay(-1);
//            if (getSleepDelay() <= 0) {
//                setPlantPose(PlantPose.STAND);
//            }
            if (getAnimDelay() <= 0) setPlantPose(PlantPose.STAND);
        }
    }

    public boolean checkPotExist() {
        return getPotPos().map(pos -> {
            BlockState state = level().getBlockState(pos);
            return state.getBlock() instanceof AbstractPotBlock;
        }).orElse(false);
    }

    @Override
    protected float tickHeadTurn(float yRot, float animStep) {
        updateBodyRotationAnimation(animStep);
        return super.tickHeadTurn(yRot, animStep);
    }

    protected void reassessTameGoals() { }

    public void tamedAttributes(boolean tamed) {
        tamedHealthStat(this, normalHealth, normalTamedHealth);
    }

    @Override protected @NotNull MovementEmission getMovementEmission() { return MovementEmission.NONE; }

//    @Override public @NotNull Vec3 getDeltaMovement() { return isRooted() || !isAbleToMove() ? Vec3.ZERO : super.getDeltaMovement(); }
//    @Override public void setDeltaMovement(@NotNull Vec3 vec3) { if (!isRooted() || !isAbleToMove()) super.setDeltaMovement(vec3); }
    @Override public void setDeltaMovement(@NotNull Vec3 vec3) {
        double y = vec3.y;
        super.setDeltaMovement(new Vec3(vec3.x, isRooted() && y > 0 ? 0 : y, vec3.z));
    }

    public boolean isTamable() { return !getType().is(FWEntityTypeTags.IS_NOT_TAMABLE); }

    public boolean canPerformActions() { return !hasPlantPose(PlantPose.SPAWN) && tickCount > spawnAnimDuration(); }

    public boolean canAttack(@NotNull LivingEntity target) { return !isOwnedBy(target) && super.canAttack(target); }

    @Override public boolean isOwnedBy(LivingEntity entity) { return isTamed() && entity == getOwner(); }
    @Override public boolean isGrownBy(LivingEntity entity) { return entity == getGardener(); }

    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (!(target instanceof Creeper) && !(target instanceof Ghast)) {
            if (target instanceof AbstractPlant plant) {
                return !plant.isTamed() || plant.getOwner() != owner;
            } else if (target instanceof Player pt && owner instanceof Player po && !po.canHarmPlayer(pt)) {
                return false;
            } else return !(target instanceof OwnableEntity o) || o.getOwner() != null;
        } else return false;
    }

    @Override public Team getTeam() { return isTamed() && getOwner() != null ? getOwner().getTeam() : getGardener() != null ? getGardener().getTeam() : super.getTeam(); }

    @Override public boolean isAlliedTo(@NotNull Entity entity) { return isTamed() ? (getOwner() != null ? (entity == getOwner() || getOwner().isAlliedTo(entity)) : super.isAlliedTo(entity)) : super.isAlliedTo(entity); }

    public void die(@NotNull DamageSource cause) {
        // FORGE: Super moved to top so that death message would be cancelled properly
        Component deathMessage = getCombatTracker().getDeathMessage();
        boolean showDeathMsg = level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES);
        setPlantPose(PlantPose.DYING);

//        if (dead && !level().isClientSide && showDeathMsg && getOwner() instanceof ServerPlayer) getOwner().sendSystemMessage(deathMessage);

        if (isTamed()) {
            if (isPlantAlive()) {
                setHealth(1);
                setPlantAlive(false);
                setSwoonTime(2400);
                dead = false;
            } else {
                dead = true;
            }
            setRooted(false);
            setOrderedToSit(false);
            if (!level().isClientSide() && showDeathMsg) {
                if (getOwner() instanceof ServerPlayer) getOwner().sendSystemMessage(Component.translatableWithFallback(FWIdentifiers.Entity.plantSwooned, "%s has Fallen (%s)", getDisplayName(), deathMessage));
            }
        } else {
            if (isPotted()) {
                setHealth(1);
                setPlantAlive(false);
                setSwoonTime(4800);
                dead = false;
            } else {
                setSwoonTime(0);
                dead = true;
            }
        }

        if (getSwoonTime() <= 0) {
            AbstractPotBlock.setOccupied(this, level(), false);
            super.die(cause);
        }
    }

    @Override public boolean removeWhenFarAway(double pDistanceToClosestPlayer) { return false; }

    @Override public void setHealth(float health) { if (isPlantAlive()) super.setHealth(health); }

    public void revivePlant(float healAmount) {
        setPlantPose(PlantPose.REVIVED);
        setPlantAlive(true);
        heal(healAmount);
        setSwoonTime(2400);
    }

    /**
     * [ ENTITY LOGIC ] Returns whether entity should start sleep goal
     * */
    public boolean sleepingConditions() { return !hasPlantPose(PlantPose.SPAWN); }

    @Override public boolean isBaby() { return isPlantBaby(); }
    @Override public void setBaby(boolean b) { setPlantBaby(b); }

    @Override public float getScale() { return 1; }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (hasPlantPose(PlantPose.SPAWN)) return false;
        boolean flag = super.hurt(source, amount);
        if (flag && !isRooted()) customWalkAnim.setSpeed(1.5F);
        return flag;
    }

    @Override
    protected void updateWalkAnimation(float partialTick) {
        super.updateWalkAnimation(partialTick);
        float f = Math.min(partialTick * 4, 1);
        customWalkAnim.update(f, 0.4F);
    }

    public void updateBodyRotationAnimation(float partialTick) {
        float f = Math.min(partialTick * 4, 1);
        bodyRotation.update(f, 0.4F);
    }

    @Override public void push(double pX, double pY, double pZ) { if (!isRooted()) super.push(pX, pY, pZ); }

    // ----- [ INTERACTION ]

    @Override
    protected @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        InteractionResult mobInteract = super.mobInteract(player, hand);
        InteractionResult itemInteract = itemStack.interactLivingEntity(player, this, hand);

        if (itemStack.is(FWItems.FERTILIZER.get()) && isEntityHurt(this)) {
            heal(10 + (getMaxHealth() * 0.5F));
            return InteractionResult.SUCCESS;
        }

        if (getHealth() < getMaxHealth() && (itemStack.is(FWItems.SUN.get()) || itemStack.getItem() instanceof SunPouchItem && SunPouchItem.getSun(itemStack) > 0)) {
            if (itemStack.is(FWItems.SUN.get())) {
                if (!player.getAbilities().instabuild)
                    itemStack.shrink(1);
            } else if (itemStack.getItem() instanceof SunPouchItem) {
                if (!player.getAbilities().instabuild)
                    SunPouchItem.removeSun(itemStack, 1);
            }
            heal(Math.max(getMaxHealth() / Math.max(getSunCost(), 1), 1));
            playSound(FWSounds.COLLECT_SUN.get());
            return InteractionResult.SUCCESS;
        }
        if ((itemStack.is(ItemTags.SHOVELS) || itemStack.is(FWItems.GARDENING_SHOVEL.get())) && cenBeShoveled(player)) {
            playSound(getTileType().getShoveledSound().get(), 0.5F, 1);
            level().broadcastEntityEvent(this, (byte) 7);
            if (isPotted()) AbstractPotBlock.setOccupied(this, level(), false);
            return shoveled(player);
        }

        if (isOwnedBy(player) && isTamed()) {
            if ((itemStack.is(ItemTags.SWORDS) || itemStack.is(ItemTags.AXES)) && player.isSecondaryUseActive()) {
                return switchAttackState(player);
            } else if (itemStack.getItem() instanceof PlantCosmeticItem cosmeticItem && cosmeticItem.getType() == plantProperties().cosmeticType() && getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
                equipItemIfPossible(itemStack);
                return InteractionResult.SUCCESS;
            } else if (itemStack.is(Tags.Items.SHEARS) && !getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
                itemStack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(EquipmentSlot.MAINHAND));
                playSound(SoundEvents.SHEEP_SHEAR);
                spawnAtLocation(getCosmeticItem());
                setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
                return InteractionResult.SUCCESS;
            } else if (!mobInteract.consumesAction() && !itemInteract.consumesAction() && isAbleToMove()) {
                return sit(player, !isOrderedToSit(), true);
            } else return mobInteract;
        }
        if (itemStack.is(FWItems.SUN.get()) && getSpeedUpSecondsWhenFeeding(getAge()) > 0) {
            ageUp(getSpeedUpSecondsWhenFeeding(getAge()));
            if (!player.getAbilities().instabuild) itemStack.shrink(1);
            return InteractionResult.sidedSuccess(level().isClientSide());
        }
        if (secondaryInteract(player, itemStack)) return secondaryResult(player, itemStack);
        return super.mobInteract(player, hand);
    }

    public void ageUp(int amount) {
        int i = getAge();
        i -= amount * 20;
        if (i < 0) i = 0;
        setAge(Math.max(i, getAgeLimit()));
    }

    public int getSpeedUpSecondsWhenFeeding(int ticksUntilAdult) {
        int i = (int) ((float) (ticksUntilAdult / 20) * 0.1F);;
        return getAge() - i < getAgeLimit() ? 0 : i;
    }

    public void tame(Player player) {
        reassessTameGoals();
        setPersistenceRequired();
        setTame(true);
        setOwnerUUID(player.getUUID());
//        setPersistentPlant(true);
        tamedAttributes(isTamed());
        setRooted(false);
//        if (player instanceof ServerPlayer serverPlayer)
        FWCriteriaTriggers.TAME_PLANT.trigger(player, this);
    }

    public InteractionResult switchAttackState(Player player) {
        setAttackOnSight(!shouldAttackOnSight());
        setTarget(null);
        if (shouldAttackOnSight()) player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_aggro_true_desc", "Aggressive"), true);
        else player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_aggro_false_desc", "Neutral"), true);

        return InteractionResult.SUCCESS;
    }

    public InteractionResult sit(Player player, boolean state, boolean sendSystemMsg) {
        if (isTamed()) {
            if (!isPlantSleeping()) {
//                sitTick = 0;
                setAnimDelay(sitAnimDuration());
                String sit = state ? FWIdentifiers.Entity.plantSit : FWIdentifiers.Entity.plantUnSit;
                String fallback = state ? "Following" : "Waiting";
                if (sendSystemMsg && player != null) player.displayClientMessage(Component.translatableWithFallback(sit, fallback), true);
                setPlantPose(state ? PlantPose.SIT : PlantPose.UN_SIT);
                setOrderedToSit(state);
                setRooted(state);
            } else {
                if (player != null) player.displayClientMessage(Component.translatableWithFallback(FWIdentifiers.Entity.plantSleepInteract, "%s is asleep.", getName()), true);
            }
            setTarget(null);
        }
        return InteractionResult.SUCCESS;
    }

    public boolean cenBeShoveled(Player player) {
        return isTamed() ? isOwnedBy(player) : getTeam() != null ? player.isAlliedTo(getTeam()) : player instanceof ServerPlayer && getTarget() == null;
    }

    public InteractionResult shoveled(Player player) {
        ItemStack itemStack = getPickedResult(null);
        /*if (isTamed() || getGardenerUUID() != null) */saveToPacketTag(itemStack);
        if (!player.getAbilities().instabuild || isTamed()) spawnAtLocation(itemStack);
        discard();
        return InteractionResult.SUCCESS;
    }

//    @Override
//    public ItemStack getPacketItemStack() {
//        ItemStack result = self().getPickResult();
//        if (result == null) {
//            SeedPacketItem packet = SeedPacketItem.fromEntityType(self().getType());
//            if (packet != null) result = new ItemStack(packet);
//            else result = ItemStack.EMPTY;
//        }
//        return result;
//    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        ItemStack result = self().getPickResult();
        if (result == null) {
            SeedPacketItem packet = SeedPacketItem.fromEntityType(self().getType());
            if (packet != null) result = new ItemStack(packet);
            else result = ItemStack.EMPTY;
        }
        return result;
    }

    @Override public int getSunCost() { return plantProperties().sunCost(); }
    @Override public int getPacketCooldown() { return plantProperties().packetCooldown(); }
    public boolean isAbleToMove() { return plantProperties().isAbleToMove() && !isPotted(); }
    public boolean canVisuallyShake() { return plantProperties().canVisuallyShake(); }
    public int spawnAnimDuration() { return plantProperties().spawnAnimDuration(); }
//    public long sitAnimDuration() { return (long) (((float) plantProperties().sitAnimDuration() / 20F) * 1000); }
    public int sitAnimDuration() { return plantProperties().sitAnimDuration(); }

    public void plantedParticle() {
        RandomSource random = getRandom();
        BlockState blockstate = getBlockStateOn();
        for(int i = 0; i < 30; ++i) {
            double d0 = getX() + (double) Mth.randomBetween(random, -0.3F, 0.3F);
            double d1 = getY();
            double d2 = getZ() + (double) Mth.randomBetween(random, -0.3F, 0.3F);
//            level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()), d0, d1, d2, 0, 0, 0);
            level().addParticle(new BlockParticleOption(ParticleTypes.BLOCK, getTileType().getBlockParticle()), d0, d1, d2, 0, 0, 0);
        }
    }

    public boolean isReadyToBeWatered() { return false; }

    public void watered() { }

    public boolean secondaryInteract(Player player, ItemStack stack) { return player.isSecondaryUseActive(); }
    public InteractionResult secondaryResult(Player player, ItemStack stack) { return InteractionResult.SUCCESS; }

    public PlantTileType getTileType() { return PlantTileTypes.LAND.getType(); }

//    public boolean isPlantableOn(BlockState state) { return getTileType().isPlantableOn(state); }
    public boolean isPlantableOn(Level level, BlockPos spawnPos, BlockState blockState, VoxelShape shape) { return getTileType().isPlantableOn(level, spawnPos, blockState, shape, this); }
    public boolean isPlantableOn(Map<Item, PotInteraction> map) { return getTileType().isPlantableOn(map); }
    public boolean canBePlantedOn() { return (!getType().is(FWEntityTypeTags.CANT_PLANT_ON) || !isTamed()); }
    public boolean canBePlantedAround() { return (!getType().is(FWEntityTypeTags.CANT_PLANT_ON) || !isTamed()); }
    public boolean ignorePacket() { return getBbWidth() < 0.8; }
    public SoundEvent getPacketSound() { return getType().is(FWEntityTypeTags.AQUATIC_PLANT) ? FWSounds.PLANTING_AQUATIC.get() : FWSounds.PLANTING.get(); }

    // ----- [ CLIENT ]

    public abstract void animationTick();

    public void blinkTick() { blinkIntervalO = blinkInterval; }

    public void blink(int interval) { blink(true, interval); }

    public void blink(boolean shouldBlink, int interval) {
        blink = shouldBlink;
        blinkInterval = interval;
    }

    public float getBlinkInterval(float partialTick) {
        return Mth.lerp(partialTick, blinkIntervalO, blinkInterval);
    }

    public void idleTick() {
        ageIdleTick++;
        idleTickO = idleTick;
        float f1 = walkAnimation.isMoving() || getAnimDelay() > 0 ? 1 : -1;
        idleTick = Mth.clamp(idleTick + (f1 * 0.1F), 0, 1);
    }

    public void landTick() {
        landTickO = landTick;
        if (onGround()) {
            if (landTickTime < 2) landTickTime++;
            landed = landTickTime == 1;
        }
        if (landed) landTick = 10;
        if (landTick > 0) landTick--;
    }

    public float getIdleAgeTick(float partialTick) { return ageIdleTick + partialTick; }

    public float brightness(float partialTick) { return Mth.lerp(partialTick, brightnessLayerO, brightnessLayer); }
    public float fall(float partialTick) { return Mth.lerp(partialTick, fallAnimO, fallAnim); }
    public float getIdleTick(float partialTick) { return Mth.lerp(partialTick, idleTickO, idleTick); }

    public void playAttackSound() { playSound(FWSounds.THROW.get()); }

    public AnimationState actionAnim(int i) {
        return switch (i) {
            case 2 -> actionAnim2;
            case 3 -> actionAnim3;
            case 4 -> actionAnim4;
            case 5 -> actionAnim5;
            case 6 -> sitAnim;
            case 7 -> unSitAnim;
            case 8 -> dyingAnim;
            case 9 -> reviveAnim;
            case 10 -> spawnAnim;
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

    /**
     * Play the taming effect, will either be hearts or smoke depending on status
     */
    protected void spawnTamingParticles(boolean tamed) {
        ParticleOptions particleoptions = tamed ? ParticleTypes.HEART : ParticleTypes.SMOKE;

        for(int i = 0; i < 7; ++i) {
            double d0 = random.nextGaussian() * 0.02D;
            double d1 = random.nextGaussian() * 0.02D;
            double d2 = random.nextGaussian() * 0.02D;
            level().addParticle(particleoptions, getRandomX(1), getRandomY() + 0.5D, getRandomZ(1), d0, d1, d2);
        }
    }

    public boolean isShaking() { return canVisuallyShake() && isFullyFrozen(); }

    @Override
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this, hasPlantPose(PlantPose.SPAWN) ? 1 : 0);
    }

    @Override
    public void recreateFromPacket(@NotNull ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        if (packet.getData() == 1) spawnAnim.start(tickCount);
    }
}
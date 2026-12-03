package nokunami.floral_warfare.common.entity.plants;

import com.google.common.collect.Lists;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.portal.PortalInfo;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.Team;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.Tags;
import net.minecraftforge.fluids.FluidType;
import nokunami.floral_warfare.FWHooks;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.api.common.IGardenGrown;
import nokunami.floral_warfare.api.common.IMultiHeadedEntity;
import nokunami.floral_warfare.api.common.IPlantLike;
import nokunami.floral_warfare.api.common.Packetable;
import nokunami.floral_warfare.api.common.ai.IBeneficialTargeting;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.api.common.item.ISunStorage;
import nokunami.floral_warfare.api.common.plantTypes.ISleepingPlant;
import nokunami.floral_warfare.api.event.entity.living.LivingChangeAllyTargetEvent;
import nokunami.floral_warfare.api.event.entity.living.PlantGainExpEvent;
import nokunami.floral_warfare.api.util.TargetUtil;
import nokunami.floral_warfare.common.block.AbstractPotBlock;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.ai.control.PlantBodyRotation;
import nokunami.floral_warfare.common.entity.ai.control.PlantLookControl;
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
import nokunami.floral_warfare.common.tag.FWBlockTags;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.ids.InteractionIds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

import static net.minecraftforge.event.entity.living.LivingChangeTargetEvent.LivingTargetType.MOB_TARGET;
import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;
import static nokunami.floral_warfare.api.util.MobUtil.tamedHealthStat;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;
import static nokunami.floral_warfare.common.entity.plants.PlantAttributeValues.normalTamedHealth;

public abstract class AbstractPlant extends PathfinderMob implements IGardenGrown, Packetable, ISleepingPlant, IFWAction/*, IAlmanacHoverInfo, ISeedPacketInfo*/, IBeneficialTargeting, IPlantLike {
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

    private static final EntityDataAccessor<Integer> SYNCED_ACT_ID = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> AGGRO = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<PlantPose> PLANT_POSE = SynchedEntityData.defineId(AbstractPlant.class, FWEntityDataSerializers.PLANT_POSE);
    private static final EntityDataAccessor<Optional<BlockPos>> POT_POS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);
    private static final EntityDataAccessor<Integer> ANIM_DELAY = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> EXP = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Boolean> ACT = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Float> ACT_TICK = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> REPEATS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<ActionState> ACTION_STATE = SynchedEntityData.defineId(AbstractPlant.class, FWEntityDataSerializers.ACTION_STATE);

    private static final EntityDataAccessor<Float> BRIGHTNESS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.FLOAT);

    private static final EntityDataAccessor<Boolean> MITOSIS_STATE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> MITOSIS_STAGE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);

    private boolean droppedSprout = false;
    private boolean shoveled = false;
    private boolean shoveledPacket = false;

    public final WalkAnimationState customWalkAnim = new WalkAnimationState();
    public final WalkAnimationState bodyRotation = new WalkAnimationState();
    public float
            /*brightnessLayer, */brightnessO,
            idleTick, idleTickO,
            fallAnim, fallAnimO,
            ageIdleTick,
            landTick, landTickO, landTickTime;

    protected boolean blink = false, landed = false, sendDeathMsg = false;
    public int blinkIntervalO, blinkInterval = 50, takeSunDelay;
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
            transforming = new AnimationState(),
            transformed = new AnimationState(),
            actionAnim = new AnimationState(); // Primary Action
//            actionAnim2 = new AnimationState(), // Misc
//            actionAnim3 = new AnimationState(), // Misc
//            actionAnim4 = new AnimationState(), // Happy Animation State/Misc
//            actionAnim5 = new AnimationState(); // Watering Animation State/Misc

    private LivingEntity allyTarget;
//    private PlantInfo plantInfo;
    private Block cachedPot;
    private int mitosisCooldown;
    private boolean shouldRotateHeadTowardsMovement = true;
    private final NonNullList<ItemStack> cosmeticItems;

    protected AbstractPlant(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        reassessTameGoals();
        moveControl = createMoveControl();
        lookControl = createLookControl();
        PlantFamily.setPathfinding(this);
        PlantTileType.setPathfinding(this);
//        plantInfo = createPlantInfo();
        cosmeticItems = createCosmeticSlots();
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setPlantAlive(true);
        setRooted(true);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        var babyBb = plantInfo().getBabyBoundingBox();
        var dimension = isPlantBaby() && babyBb != null ? babyBb : super.getDimensions(pose);
        return dimension.scale(1, isOrderedToSit() ? plantInfo().sittingHeight() : 1);
    }

    @Override protected float getStandingEyeHeight(@NotNull Pose pose, @NotNull EntityDimensions dim) { return dim.height * plantInfo().eyeHeight(); }

    // ----- [ DATA ]

    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(IS_PLANT_ALIVE, true);
        entityData.define(TAMED, false);
        entityData.define(ROOT_STATUS, true);
        entityData.define(SITTING, false);
        entityData.define(SLEEPING, false);
        entityData.define(AGE, 0);
        entityData.define(AGE_LOCKED, false);
        entityData.define(IS_BABY, false);
        entityData.define(GROWTH_STAGE, 0);
        entityData.define(SWOON_TIME, 0);
        entityData.define(OWNER, Optional.empty());
        entityData.define(GARDENER, Optional.empty());
        entityData.define(SYNCED_ACT_ID, 0);
        entityData.define(AGGRO, true);
        entityData.define(PLANT_POSE, PlantPose.SPAWN);
        entityData.define(POT_POS, Optional.empty());
        entityData.define(ANIM_DELAY, 0);
        entityData.define(EXP, 0);
        entityData.define(ACT, false);
        entityData.define(ACT_TICK, 20F);
        entityData.define(REPEATS, 1);
        entityData.define(ACTION_STATE, ActionState.NONE);
        entityData.define(BRIGHTNESS, 0F);
        entityData.define(MITOSIS_STATE, false);
        entityData.define(MITOSIS_STAGE, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Living", isPlantAlive());
        tag.putBoolean("IsTamed", isTamed());
        tag.putBoolean("Sitting", isOrderedToSit());
        tag.putBoolean("Rooted", isRooted());
        tag.putBoolean("PlantSleeping", isPlantSleeping());
        tag.putInt("PlantAge", getAge());
        tag.putBoolean("AgeLock", isAgeLocked());
        tag.putBoolean("IsBaby", isPlantBaby());
        tag.putInt("GrowthStage", getGrowthStage());
        tag.putInt("SwoonTime", getSwoonTime());
        tag.putInt("SyncedActId", getSyncedActId());
        addGardenGrownData(tag);
        tag.putBoolean("AggroState", shouldAttackOnSight());
        tag.putString("PlantPose", getPlantPose().getId());
        getPotPos().ifPresent((pos) -> {
            tag.putInt("PottedX", pos.getX());
            tag.putInt("PottedY", pos.getY());
            tag.putInt("PottedZ", pos.getZ());
        });
        tag.putInt("AnimDelay", getAnimDelay());
        tag.putInt("ExpPoints", getExp());
        saveFWAction(tag);
        tag.putFloat("Brightness", getBrightness());
        tag.putBoolean("Mitosis", isInMitosisState());
        if (getMitosisStage() > 0) tag.putInt("MitosisStage", getMitosisStage());
        if (getMitosisCooldown() > 0) tag.putInt("MitosisCooldown", getMitosisCooldown());
        if (hasSproutDropped()) tag.putBoolean("DroppedSprout", true);

        var cosmeticListTag = new ListTag();
        for (ItemStack cosmeticStack : getCosmeticItems()) {
            var cosmeticTag = new CompoundTag();
            if (!cosmeticStack.isEmpty()) cosmeticStack.save(cosmeticTag);
            cosmeticListTag.add(cosmeticTag);
        }
        tag.put("Cosmetics", cosmeticListTag);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPlantAlive(tag.getBoolean("Living"));
        setTame(tag.getBoolean("IsTamed"));
        setOrderedToSit(tag.getBoolean("Sitting"));
        setRooted(tag.getBoolean("Rooted"));
        setPlantSleeping(tag.getBoolean("PlantSleeping"));
        setAge(tag.getInt("PlantAge"));
        setAgeLock(tag.getBoolean("AgeLock"));
        setPlantBaby(tag.getBoolean("IsBaby"));
        setGrowthStage(tag.getInt("GrowthStage"));
        setSwoonTime(tag.getInt("SwoonTime"));
        setSyncedActId(tag.getInt("SyncedActId"));
        readGardenGrownData(tag, getServer());
        setAttackOnSight(tag.getBoolean("AggroState"));
        setPlantPose(tag.getString("PlantPose"));
        if (tag.contains("PottedX", 99) && tag.contains("PottedY", 99) && tag.contains("PottedZ", 99)) {
            BlockPos blockpos = new BlockPos(tag.getInt("PottedX"), tag.getInt("PottedY"), tag.getInt("PottedZ"));
            setPotPos(blockpos);
            if (!firstTick) setPosToPot(blockpos);
        }
        setAnimDelay(tag.getInt("AnimDelay"));
        setExp(tag.getInt("ExpPoints"));
        loadFWAction(tag);
        setBrightness(tag.getFloat("Brightness"));
        setMitosisState(tag.getBoolean("Mitosis"));
        if (tag.contains("MitosisStage")) setMitosisStage(tag.getInt("MitosisStage"));
        if (tag.contains("MitosisCooldown")) setMitosisCooldown(tag.getInt("MitosisCooldown"));
        if (tag.contains("DroppedSprout")) setSproutDrop(true);

        if (tag.contains("Cosmetics", 9)) {
            ListTag listtag = tag.getList("Cosmetics", 10);
            for(int i = 0; i < getCosmeticItems().size(); ++i)
                getCosmeticItems().set(i, ItemStack.of(listtag.getCompound(i)));
        }
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> key) {
        if (IS_BABY.equals(key)) refreshDimensions();
        if (SITTING.equals(key)) refreshDimensions();
        if (PLANT_POSE.equals(key)) refreshDimensions();
        if (GROWTH_STAGE.equals(key)) refreshDimensions();
        super.onSyncedDataUpdated(key);
    }

    public boolean isPlantAlive() { return entityData.get(IS_PLANT_ALIVE); }
    public void setPlantAlive(boolean set) { entityData.set(IS_PLANT_ALIVE, set); }

    @Override public boolean isTamed() { return entityData.get(TAMED); }
    @Override public void setTame(boolean tame) { entityData.set(TAMED, tame); }

    @Override public boolean isInPortal() { return isInsidePortal; }
    @Override public void setInPortal(boolean set) { isInsidePortal = set; }

    @Override public int getPortalTime() { return portalTime; }
    @Override public void setPortalTime(int time) { portalTime = time; }

    @Override public BlockPos getPortalEntrancePos() { return portalEntrancePos; }
    @Override public void setPortalEntrancePos(BlockPos pos) { portalEntrancePos = pos; }

    @Override public PortalInfo findDimEntryPoint(ServerLevel serverLevel) { return findDimensionEntryPoint(serverLevel); }
    @Override public void removeAfterChangingDims() {
        if (this instanceof IMultiHeadedEntity multi) multi.removeAfterChangingDimHeads();
        removeAfterChangingDimensions();
    }

    public boolean isOrderedToSit() { return entityData.get(SITTING); }
    public void setOrderedToSit(boolean shouldSit) { entityData.set(SITTING, shouldSit); }

    public boolean isRooted() { return entityData.get(ROOT_STATUS); }
    public void setRooted(boolean root) { entityData.set(ROOT_STATUS, root); }

    @Override public boolean isPlantSleeping() { return entityData.get(SLEEPING); }
    @Override public void setPlantSleeping(boolean sleep) { entityData.set(SLEEPING, sleep); }

    public int getAge() { return entityData.get(AGE); }
    public void setAge(int age) { entityData.set(AGE, age); }
    public String getFormattedAge() {
        int i = Math.abs(getAge());
        return StringUtil.formatTickDuration(i);
    }

    public boolean isAgeLocked() { return entityData.get(AGE_LOCKED); }
    public void setAgeLock(boolean b) { entityData.set(AGE_LOCKED, b); }

    /**
     * This only applies as visual and boundingBox, to check if a plant is a baby, use {@link LivingEntity#isBaby()}
     * @return If the plant should use it's baby model. (if available)
     */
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

    @Override public void saveToPacketTag(ItemStack stack, CompoundTag tag, boolean isTamed, boolean isBaby) { Packetable.saveDefaultDataToPacketTag(this, stack, tag); }
    @Override public void loadFromPacketTag(CompoundTag tag) { Packetable.loadDefaultDataFromBucketTag(this, tag); }

    public void setSyncedActId(int id) { entityData.set(SYNCED_ACT_ID, id); }
    public int getSyncedActId() { return entityData.get(SYNCED_ACT_ID); }

    public void setAttackOnSight(boolean attack) { entityData.set(AGGRO, attack); }
    public boolean shouldAttackOnSight() { return entityData.get(AGGRO); }

    public PlantPose getPlantPose() { return entityData.get(PLANT_POSE); }
    public void setPlantPose(PlantPose pose) { entityData.set(PLANT_POSE, pose); }
    public void setPlantPose(PlantPose pose, int animDelay) {
        if (plantInfo().canSwitchPose(this, pose)) {
            setAnimDelay(animDelay);
            setPlantPose(pose);
        }
    }
    public void setPlantPose(String pose) { setPlantPose(PlantPose.getAsString(pose)); }
    public boolean hasPlantPose(PlantPose pose) { return getPlantPose().equals(pose); }

    public Optional<BlockPos> getPotPos() { return entityData.get(POT_POS); }
    public void setPotPos(BlockPos pos) { entityData.set(POT_POS, Optional.of(pos)); }
    public void clearPotPos() { entityData.set(POT_POS, Optional.empty()); }
    public boolean isPotted() { return getPotPos().isPresent(); }
    public void setPosToPot(BlockPos pos) { setPos(pos.getX() + 0.5, pos.getY() + 0.6875, pos.getZ() + 0.5); }

    public int getAnimDelay() { return entityData.get(ANIM_DELAY); }
    public void setAnimDelay(int delay) { entityData.set(ANIM_DELAY, delay); }

    public void setExp(int exp) { entityData.set(EXP, exp); }
    public int getExp() { return entityData.get(EXP); }

    public void gainExp(int exp) {
        PlantGainExpEvent event = FWHooks.onPlantExpGain(this, exp);
        if (!event.isCanceled()) {
            setExp(Mth.clamp(getExp() + event.getIncomingExp(), 0, getMaxLevel()));
        }
    }

    @Override public boolean isAct() { return entityData.get(ACT); }
    @Override public void setAct(boolean override) { entityData.set(ACT, override); }

    @Override public void setActTick(float tick) { entityData.set(ACT_TICK, tick); }
    @Override public float getActTick() { return entityData.get(ACT_TICK); }

    @Override public void setRepeats(int amount) { entityData.set(REPEATS, amount); }
    @Override public int getRepeats() { return entityData.get(REPEATS); }

    @Override public ActionState getActionState() { return entityData.get(ACTION_STATE); }
    @Override public void setActionState(ActionState state) { entityData.set(ACTION_STATE, state); }

    public void setBrightness(float brightness) { entityData.set(BRIGHTNESS, brightness); }
    public float getBrightness() { return entityData.get(BRIGHTNESS); }

    public void setMitosisState(boolean commitMitosis) { entityData.set(MITOSIS_STATE, commitMitosis); }
    public boolean isInMitosisState() { return entityData.get(MITOSIS_STATE); }

    public int getMitosisStage() { return entityData.get(MITOSIS_STAGE); }
    public void setMitosisStage(int i) { entityData.set(MITOSIS_STAGE, i); }

    public boolean hasSproutDropped() { return droppedSprout; }
    public void setSproutDrop(boolean b) { droppedSprout = b; }

    public boolean isShoveled() { return shoveled; }
    public void setShoveled(boolean b) { shoveled = b; }

    public boolean isShoveledDropPacket() { return shoveledPacket; }
    public void setShoveledDropPacket(boolean b) { shoveledPacket = b; }

    public int getMitosisCooldown() { return mitosisCooldown; }
    public void setMitosisCooldown(int i) { mitosisCooldown = i; }

    @Override public void setDead(boolean b) { dead = b; }

    public <T extends AbstractPlant> T convertPlant(EntityType<?> type, boolean transferInv) {
        if (isRemoved()) return null;
        else {
            T t = (T) type.create(level());
            if (t == null) return null;
            else {
                t.copyPosition(this);

                t.setYBodyRot(yBodyRot);
                t.setYHeadRot(getYHeadRot());
                t.setXRot(getXRot());
                t.setYRot(getYRot());

                t.setPlantBaby(isPlantBaby());
                t.setNoAi(isNoAi());
                if (hasCustomName()) {
                    t.setCustomName(getCustomName());
                    t.setCustomNameVisible(isCustomNameVisible());
                }

                if (isPersistenceRequired()) t.setPersistenceRequired();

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
                t.setHealth(getHealth());

                t = extraData(t);

                level().addFreshEntity(t);
                if (isPassenger() && getVehicle() != null) {
                    stopRiding();
                    t.startRiding(getVehicle(), true);
                }

                if (isPotted() && getPotPos().isPresent()) t.setPotPos(getPotPos().get());

                setSproutDrop(true);
                discard();
                return t;
            }
        }
    }

    public <T extends AbstractPlant> T extraData(T type) {
        if (isTamed()) type.tame((Player) getOwner());
        if (getGardener() != null) type.setGardenerUUID(getGardenerUUID());
        if (getExp() > 0) type.setExp(getExp());
        return type;
    }

    public int getMaxLevel() { return plantInfo().maxLevel(); }
    public int getDefaultSleepDelay() { return plantInfo().defaultSleepDelay(); }

    public abstract PlantInfo plantInfo();

    public ItemStack getCosmeticItem() { return getItemBySlot(EquipmentSlot.HEAD); }

    // ----- [ ENTITY LOGIC ]

    @Override
    public void thunderHit(@NotNull ServerLevel level, @NotNull LightningBolt lightningBolt) {
        if (!PlantFamily.shouldDefaultThunderHit(this)) super.thunderHit(level, lightningBolt);
        getPlantFamily().forEach(family -> family.thunderHit(this, level, lightningBolt));
    }

    @Override public boolean canBeCollidedWith() { return getType().is(FWEntityTypeTags.SOLID_ENTITY); }

    public List<PlantFamily> getPlantFamily() { return PlantFamily.getFamilyForTag(this); }

    @Override protected @NotNull BodyRotationControl createBodyControl() { return new PlantBodyRotation(this); }
    protected @NotNull MoveControl createMoveControl() { return new PlantMoveControl(this); }
    protected LookControl createLookControl() { return new PlantLookControl(this); }

    public boolean canBeLeashed(@NotNull Player player) { return !isLeashed(); }

    public void handleEntityEvent(byte pId) {
        if (pId == 7)
            plantedParticle();
        else if (pId == 6)
            syncedActions(getSyncedActId());
        else if (pId == 5)
            syncedActions(getSyncedActId());
        else if (pId == 4)
            actionAnim.start(tickCount);
        else
            super.handleEntityEvent(pId);
    }

    @Override public void onSleepStart() {
        setPlantPose(PlantPose.SLEEPING, getDefaultSleepDelay());
        ISleepingPlant.super.onSleepStart();
    }

    @Override public void onSleepStop() {
        setPlantPose(PlantPose.WAKING_UP, getDefaultSleepDelay());
        ISleepingPlant.super.onSleepStop();
    }

    /**
     * Use {@link AbstractPlant#broadcastPlantingParticles()} to broadcast particles
     */
    public void plantedParticle() {
        RandomSource random = getRandom();
        for(int i = 0; i < 30; ++i) {
            double d0 = getX() + (double) Mth.randomBetween(random, -0.3F, 0.3F);
            double d1 = getY();
            double d2 = getZ() + (double) Mth.randomBetween(random, -0.3F, 0.3F);
//            particleUtil(level(), getPlantingParticle(), new Vec3(d0, d1, d2)).addParticle();
            var blockState = getBlockStateOn();
            if (blockState != null) {
                var part = new BlockParticleOption(ParticleTypes.BLOCK, blockState);
                if (part != null)
                    particleUtil(level(), part, new Vec3(d0, d1, d2)).addParticle();
            }
        }
    }

    public void syncedActions(int id) {
        if (id == 64)
            blink(!isPlantAlive(), 0);
        if (id == 5)
            particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(false, this, UniformInt.of(3, 5));
    }

    public void broadcastSyncedActionsEvent() { broadcastSyncedActionsEvent(0); }
    public void broadcastSyncedActionsEvent(int id) {
        setSyncedActId(id);
        level().broadcastEntityEvent(this, (byte) 5);
    }

    public void broadcastActionAnim() { level().broadcastEntityEvent(this, (byte) 4); }

    public void broadcastPlantingParticles() { level().broadcastEntityEvent(this, (byte) 7); }

    public List<AbstractPlant> getNearbyPlants(double dist) { return level().getEntitiesOfClass(AbstractPlant.class, getBoundingBox().inflate(dist)); }

    /**
     * Called to update the entity's position/logic.
     * Ticks for both client and server.
     */
    @Override
    public void tick() {
        if (!level().isClientSide()) {
            tickPoseStates();
            floatTick();

            if (tickCount % 10 == 0) {
                if (getHealth() > 0 && !isSpectator()) {
                    AABB aabb = getBoundingBox().inflate(0.5, 0.25, 0.5);
                    if (isPassenger() && !Objects.requireNonNull(getVehicle()).isRemoved()) {
                        aabb = getBoundingBox().minmax(getVehicle().getBoundingBox()).inflate(0.5, 0, 0.5);
                    }
                    ;

                    List<AbstractSunOrb> list = level().getEntitiesOfClass(AbstractSunOrb.class, aabb);
                    List<AbstractSunOrb> list1 = Lists.newArrayList();

                    for (AbstractSunOrb entity : list) {
                        if (entity.shouldGravitateTowardsPlants()) {
                            list1.add(entity);
                        } else if (!entity.isRemoved()) touch(entity);
                    }

                    if (!list1.isEmpty()) touch(Util.getRandom(list1, random));
                }
            }

            if (takeSunDelay > 0) --takeSunDelay;

            swoonTick();
            ageTick();
            if (tickCount % 10 == 0) {
                biomeTick(level().getBiome(blockPosition()));
            }
//            landTick();
            pottedTick();
        }

        if (level().isClientSide()) {
            fallTick();
            blinkTick();
            animationTick();
        }

        brightnessTick();

//        idleTick();
        super.tick();
    }

    public void swoonTick() {
        if (!isPlantAlive()) {
            if (getSwoonTime() > 0 && !isPotted())
                setSwoonTime(getSwoonTime() - 1);
            if (getSwoonTime() <= 0) {
                if (isTamed()) {
                    Component deathMessage = getCombatTracker().getDeathMessage();
                    if (!sendDeathMsg && !level().isClientSide && level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES) && getOwner() instanceof ServerPlayer) {
                        getOwner().sendSystemMessage(deathMessage);
//                        dropSproutOnDeath();
                        sendDeathMsg = true;
                    }
                }
                setRawHealth(0);
            }
        }
    }

    public boolean showSwoonTick() { return !isPlantAlive() && getSwoonTime() > 0 && isTamed(); }

    protected void touch(AbstractSunOrb orb) { orb.plantTouch(this); }

    public void pottedTick() {
        if (isPotted()) {
            if (!checkPotExist()) {
                clearPotPos();
                if (isTamed()) sit(true);
            }
            else {
                if (isPassenger()) stopRiding();
                if (isPlantAlive() && !AbstractPotBlock.isOccupied(this, level())) AbstractPotBlock.setOccupied(this, level(), true);
                if (getPotPos().isPresent() && !blockPosition().equals(getPotPos().get())) setPosToPot(getPotPos().get());
//                setDeltaMovement(Vec3.ZERO);
                hasImpulse = true;
            }
            if (cachedPot == null && getPotPos().isPresent()) {
                var blockState = level().getBlockState(getPotPos().get());
                if (blockState.is(FWBlockTags.REPRODUCIBLE_POT))
                    cachedPot = blockState.getBlock();
            }
        } else {
            if (isTamed() && isOrderedToSit() || !isTamed()) {
                if (checkPotExist(blockPosition()) && !AbstractPotBlock.isOccupied(this, level()) && isPottableOn(AbstractPotBlock.getPotType(this, level()))) {
                    sit(false);
                    setPotPos(blockPosition());
                    if (getPotPos().isPresent()) setPosToPot(getPotPos().get());
//                    setDeltaMovement(Vec3.ZERO);
                }
            }
        }
    }

    public void biomeTick(Holder<Biome> biome) {
        if (!level().isClientSide) {
            getPlantFamily().forEach(family -> family.biomeTick(this, biome));
        }
    }

    public void tickPoseStates() {
        if (getAnimDelay() > 0) setAnimDelay(getAnimDelay() - 1);
        PlantPose defaultPose = plantInfo().getDefaultPose(this);

        if (hasPlantPose(PlantPose.SPAWN)) {
            if (tickCount <= 1) broadcastPlantingParticles();
            if (tickCount >= spawnAnimDuration()) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.UN_SIT)) {
            if (getAnimDelay() <= 0) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.SLEEPING)) {
            if (getAnimDelay() <= 0) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.WAKING_UP)) {
            if (getAnimDelay() <= 0) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.REVIVED)) {
            if (getAnimDelay() <= 0) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.UNHIDE)) {
            if (getAnimDelay() <= 0) setPlantPose(defaultPose);
        }
        if (hasPlantPose(PlantPose.TRANSFORMED)) {
            if (getAnimDelay() <= 0) setPlantPose(defaultPose);
        }
    }

    public boolean checkPotExist() {
        return getPotPos().map(pos -> {
            BlockState state = level().getBlockState(pos);
            return state.getBlock() instanceof AbstractPotBlock;
        }).orElse(false);
    }
    public boolean checkPotExist(BlockPos optPos) {
        return Optional.of(optPos).map(pos -> {
            BlockState state = level().getBlockState(pos);
            return state.getBlock() instanceof AbstractPotBlock;
        }).orElse(false);
    }

    protected void floatTick() {
        if (isInWater() && isRooted() && floatsInLiquid()) {
            CollisionContext collisioncontext = CollisionContext.of(this);
            var fluidHeight = getFluidTypeHeight(ForgeMod.WATER_TYPE.get());
            var shape = Block.box(0, 0, 0, 16, 15.5, 16);
            if (collisioncontext.isAbove(shape, blockPosition(), true) && !level().getFluidState(blockPosition().below()).is(FluidTags.WATER)) {
                setOnGround(true);
            } else setDeltaMovement(getDeltaMovement().scale(0.5).add(0, fluidHeight / 4, 0));
        }
    }

    @Override public boolean isPushedByFluid(FluidType type) { return !floatsInLiquid(); }

    @Override
    public boolean canStandOnFluid(@NotNull FluidState state) {
        return floatsInLiquid() && state.is(FluidTags.WATER) && isRooted();
    }

    @Override
    protected int decreaseAirSupply(int pCurrentAir) {
        return floatsInLiquid() ? pCurrentAir : super.decreaseAirSupply(pCurrentAir);
    }

    @Override
    protected float tickHeadTurn(float yRot, float animStep) {
        updateBodyRotationAnimation(animStep);
        return super.tickHeadTurn(yRot, animStep);
    }

    public double getAttackDamage() { return Mth.clamp(getAttributeValue(Attributes.ATTACK_DAMAGE), 0.5, Double.MAX_VALUE); }
    public double getActionSpeed() { return Mth.clamp(getAttributeValue(Attributes.ATTACK_SPEED), 0.5, Double.MAX_VALUE); }
    public double getFollowRange() { return getAttributeValue(Attributes.FOLLOW_RANGE); }

    protected void reassessTameGoals() { }

    public void tamedAttributes(boolean tamed) { tamedHealthStat(this, normalTamedHealth); }

    @Override protected @NotNull MovementEmission getMovementEmission() { return MovementEmission.NONE; }

    @Override public @NotNull Vec3 getDeltaMovement() { return isPotted() ? Vec3.ZERO : super.getDeltaMovement(); }
    @Override public void setDeltaMovement(@NotNull Vec3 vec3) { if (!isPotted()) super.setDeltaMovement(vec3); }

    public boolean isTamable() { return !getType().is(FWEntityTypeTags.IS_NOT_TAMABLE); }

    public boolean canPerformActions() { return !hasPlantPose(PlantPose.SPAWN) && tickCount > spawnAnimDuration() && !isBaby() && !isInMitosisState(); }

    public boolean canAttack(@NotNull LivingEntity target) { return !(isOwnedBy(target) || isGrownBy(target)) && super.canAttack(target); }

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

    @Override public boolean isAlliedTo(@NotNull Entity entity) {
        var owner = getOwner();
        var gardener = getGardener();
        boolean alliedToOrIsOwner = entity.equals(owner) || owner != null && owner.isAlliedTo(entity);
        boolean alliedToOrIsGardener = entity.equals(gardener) || gardener != null && gardener.isAlliedTo(entity);

        return isTamed() ? alliedToOrIsOwner : alliedToOrIsGardener  || super.isAlliedTo(entity);
    }

    @Override public void die(@NotNull DamageSource cause) {
        // FORGE: Super moved to top so that death message would be cancelled properly
        Component deathMessage = getCombatTracker().getDeathMessage();
        boolean showDeathMsg = level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES);
        setPlantPose(PlantPose.DYING);

        if (isTamed() && isPlantAlive() || isPotted()) setHealth(1);
        if (isPlantAlive() && (isTamed() || isPotted()))
            setSwoonTime(isPotted() ? 4800 : 2400);
        setPlantAlive(false);
        dead = (!isTamed() || !isPlantAlive()) && !isPotted();

        if (isTamed()) {
            setRooted(false);
            setOrderedToSit(false);
            if (!level().isClientSide() && showDeathMsg)
                if (getOwner() instanceof ServerPlayer)
                    getOwner().sendSystemMessage(Component.translatable(InteractionIds.plantSwooned.id(), getDisplayName(), deathMessage));
        }

        if (getSwoonTime() <= 0) {
            AbstractPotBlock.setOccupied(this, level(), false);
            super.die(cause);
        }
    }

    @Override protected void tickDeath() {
        ++deathTime;
        if (deathTime >= plantInfo().deathTicks() && !level().isClientSide() && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60);
            remove(Entity.RemovalReason.KILLED);
        }
    }

    @Override public boolean removeWhenFarAway(double distanceToClosestPlayer) { return false; }
    @Override public void checkDespawn() { }

    @Override public void setHealth(float health) { if (isPlantAlive()) setRawHealth(health); }
    public void setRawHealth(float health) { super.setHealth(health); }

    public void revivePlant(float healAmount) {
        setPlantAlive(true);
        heal(healAmount);
        setSwoonTime(2400);
        setPlantPose(PlantPose.REVIVED, 40);
        broadcastSyncedActionsEvent(64);
    }

    /**
     * [ ENTITY LOGIC ] Returns whether entity should start sleep goal
     * */
    public boolean sleepingConditions() { return !hasPlantPose(PlantPose.SPAWN); }

    @Override public float getScale() { return 1; }

    @Override public boolean hurt(@NotNull DamageSource source, float amount) {
        if (hasPlantPose(PlantPose.SPAWN)) return false;
        boolean flag = super.hurt(source, amount);
        if (flag && !isRooted()) customWalkAnim.setSpeed(1.5F);
        if (!getType().is(FWEntityTypeTags.SOLID_ENTITY) && isOrderedToSit()) {
            sit(!isOrderedToSit());
        }
        return flag;
    }

    @Override protected void updateWalkAnimation(float partialTick) {
        super.updateWalkAnimation(partialTick);
        float f = Math.min(partialTick * 4, 1);
        customWalkAnim.update(f, 0.4F);
    }

    public void updateBodyRotationAnimation(float partialTick) {
        float f = Math.min(partialTick * 4, 1);
        bodyRotation.update(f, 0.4F);
    }

    @Override public void push(double pX, double pY, double pZ) { if (!isRooted()) super.push(pX, pY, pZ); }

//    @Override
//    public void push(@NotNull Entity entity) {
//        if (entity instanceof AbstractPlant || entity.equals(getTarget()) || TargetUtil.isSeenAsEnemyByPlant(this, entity))
//            super.push(entity);
//    }

    @Override
    protected void doPush(@NotNull Entity entity) {
        if (entity instanceof AbstractPlant || entity.equals(getTarget()) || TargetUtil.isSeenAsEnemyByPlant(this, entity) || isRooted() || isOrderedToSit())
            super.doPush(entity);
    }

    public void setRotateHeadTowardsMovement(boolean b) { shouldRotateHeadTowardsMovement = b; }
    public boolean rotateHeadTowardsMovement() { return shouldRotateHeadTowardsMovement; }

    public NonNullList<ItemStack> createCosmeticSlots() { return NonNullList.withSize(1, ItemStack.EMPTY); }
    public NonNullList<ItemStack> getCosmeticItems() { return cosmeticItems; }

    // ------ [ ENTITY LOGIC / AGE ]

    public void ageTick() {
//        if ((getAge() > getAgeLimit(0) || getGrowthStage() == finalGrowthStage())/* && !isAgeLocked()*/) {
        if ((getAge() > getAgeLimit(0) || getGrowthStage() == finalGrowthStage()) || (isInMitosisState() || getAge() < getMitosisAgeLimit(0))) {
            if (canPlantAge()) setAge(getAge() + (getAge() < 0 ? 1 : -1));
            growUp();
        }
        int c = getMitosisCooldown();
        if (c != 0) setMitosisCooldown(c + (c < 0 ? 1 : -1));
        growthParticle();
    }

//    public boolean canPlantAge() { return (isInMitosisState() ? getAge() < getMitosisAgeLimit(0) : isPlantAlive() && !isPlantSleeping()) && getAge() != 0; }
    public boolean canPlantAge() { return isInMitosisState() ? getAge() < getMitosisAgeLimit(0) && isPlantAlive() :
            isPlantAlive() && !isPlantSleeping() && getAge() != 0 && !isAgeLocked(); }

    public void growUp() {
        if (getAge() <= 0 && getGrowthStage() == finalGrowthStage()) {
            setGrowthStage(0);
            setPlantBaby(false);
        }
        if (getAge() >= getMitosisAgeLimit(0) && getMitosisStage() == 4) {
            setMitosisStage(0);
            setMitosisState(false);
            setMitosisCooldown(12000);
            spawnOffspringSprout();
        }
    }

    protected void growthParticle() {
        if (getAge() == getAgeLimit(0)/* && (getGrowthStage() == 0 || getGrowthStage() == 1 || getGrowthStage() == 2)*/) {
            if (tickCount % 30 == 0) {
                double d0 = random.nextGaussian() * 0.02, d1 = random.nextGaussian() * 0.02, d2 = random.nextGaussian() * 0.02;
                particleUtil(level(), getGrowthNotificationParticle(), new Vec3(getRandomX(0.25), getRandomY(), getRandomZ(0.25))).sendParticle(d0, d1, d2);
            }
        }
        if (getAge() == getMitosisAgeLimit(0)) {
            if (tickCount % 30 == 0) {
                double d0 = random.nextGaussian() * 0.02, d1 = random.nextGaussian() * 0.02, d2 = random.nextGaussian() * 0.02;
                particleUtil(level(), getMitosisParticle(), new Vec3(getRandomX(0.25), getRandomY(), getRandomZ(0.25))).sendParticle(d0, d1, d2);
            }
        }
    }

    public int getAgeLimit(int offset) {
        return switch (getGrowthStage() + offset) {
            case 3 -> 1200;
            case 2 -> 2400;
            case 1 -> 3600;
            case 0 -> 4800;
            default -> 0;
        };
    }

    public ParticleOptions getGrowthNotificationParticle() {
        return switch (getGrowthStage()) {
            case 4 -> FWParticles.FERTILIZER.get();
            case 3 -> FWParticles.BONE_MEAL.get();
            default -> FWParticles.WATER_DROPLET.get();
        };
    }

    public boolean getFoodForStage(ItemStack stack) {
        return switch (getGrowthStage()) {
            case 4 -> stack.is(FWItems.FERTILIZER.get());
            case 3 -> stack.is(Items.BONE_MEAL);
            default -> stack.is(Items.BARRIER);
        } && getAge() == getAgeLimit(0);
    }

    public void growthInteraction(ItemStack stack) {
        setGrowthStage(getGrowthStage() + 1);
        playSound(FWSounds.GROWTH.get());
        particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(true, this, UniformInt.of(3, 5));
    }

    public int getMitosisAgeLimit(int offset) {
        return switch (getMitosisStage() + offset) {
            case 2 -> -1200;
            case 1 -> -2400;
            case 0 -> -3600;
            default -> 0;
        };
    }

    public ParticleOptions getMitosisParticle() {
        return switch (getMitosisStage()) {
            case 3 -> FWParticles.FERTILIZER.get();
            case 2 -> FWParticles.BONE_MEAL.get();
            default -> FWParticles.WATER_DROPLET.get();
        };
    }

    public boolean getFoodForMitosis(ItemStack stack) {
        return switch (getMitosisStage()) {
            case 3 -> stack.is(FWItems.FERTILIZER.get());
            case 2 -> stack.is(Items.BONE_MEAL);
            default -> stack.is(Items.BARRIER);
        } && getAge() == getMitosisAgeLimit(0);
    }

    public void mitosisGrowthInteraction(ItemStack stack) {
        setMitosisStage(getMitosisStage() + 1);
        playSound(FWSounds.GROWTH.get());
        particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(true, this, UniformInt.of(3, 5));
    }

//    public boolean isAdult() { return getGrowthStage() < 1; }
    @Override public boolean isBaby() { return getAge() > 0; }
    @Override public void setBaby(boolean b) { setPlantBaby(b); }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        preRemove();
        super.remove(reason);
    }

    protected void preRemove() {
        if (isTamed()) {
            if (!hasSproutDropped()) {
                if (!isShoveledDropPacket()) dropSproutOnDeath();
                setSproutDrop(true);
            }
        }
        if (isShoveled()) {
            if (isShoveledDropPacket()) {
                ItemStack packet = getPickedResult(null);
                if (!packet.isEmpty()) {
                    saveToPacketTag(packet, packet.getOrCreateTag(), isTamed(), isPlantBaby());
                    spawnFWItemAtLocation(packet);
                }
            }
            broadcastPlantingParticles();
        }
    }

    // ----- [ INTERACTION ]

    @Override
    protected @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        InteractionResult mobInteract = super.mobInteract(player, hand);
        InteractionResult itemInteract = itemStack.interactLivingEntity(player, this, hand);
        if (level().isClientSide())
            return InteractionResult.CONSUME;

        boolean instaBuild = playerInstaBuild(player);


        if (itemStack.is(FWItems.MITO_FLORA.get())) {
            int cooldown = getMitosisCooldown();
            boolean performMitosis = !isInMitosisState() && cooldown <= 0 && canPerformMitosis();
            boolean isPotted = isPotted() && getPotPos().isPresent();
            boolean checkMitosisCondition = (instaBuild || isOwnedBy(player) || getTarget() == null) && performMitosis && isPotted && getFeetBlockState().is(FWBlockTags.REPRODUCIBLE_POT);
            if (checkMitosisCondition) {
                setMitosisState(true);
                setAge(-4800);
                if (!instaBuild) itemStack.shrink(1);
                return InteractionResult.SUCCESS;
            } else {
                //TODO: disagree animation.
                player.displayClientMessage(
                        isInMitosisState() ? Component.translatable(InteractionIds.mitosisAlreadyStarted.id(), getName(), StringUtil.formatTickDuration(cooldown)) :
                        cooldown > 0 ? Component.translatable(InteractionIds.mitosisCooldown.id(), getName(), StringUtil.formatTickDuration(cooldown)) :
                        !isPotted ? Component.translatable(InteractionIds.mitosisNotPotted.id(), getName(), StringUtil.formatTickDuration(cooldown)) :
                                Component.translatable(InteractionIds.mitosisNotAllowed.id(), getName()),
                        true);
                playSound(FWSounds.BUZZER.get());
                return InteractionResult.FAIL;
            }
        }
        if (processHealing(player, itemStack)) {
            healResult(player, itemStack);
            return InteractionResult.SUCCESS;
        }
        if (itemStack.is(FWItems.RADIANT_SUN.get()) && !isTamed() && isTamable()) {
            tame(player);
            if (!instaBuild) itemStack.shrink(1);
            return InteractionResult.SUCCESS;
        }
        if ((itemStack.is(ItemTags.SHOVELS) || itemStack.is(FWItems.GARDENING_SHOVEL.get()))) {
            if (canBeShoveled(player)) {
                playSound(getShoveledSound(), 0.5F, 1);
                if (isPotted()) AbstractPotBlock.setOccupied(this, level(), false);
                return shoveled(player);
            } else return shovelError(player, itemStack);
        }
        if (itemStack.is(FWItems.SUN.get()) && getSpeedUpSecondsWhenFeeding(getAge()) > 0 && !isInMitosisState()) {
            ageUp(getSpeedUpSecondsWhenFeeding(getAge()));
            int dA = plantInfo().defaultMaxAge();
            float i = ((float) Math.max(1, (dA * 1.25) - getAge()) / Math.max(1, dA));
            playSound(FWSounds.SPEED_UP_AGE.get(), 0.5F, i);
            if (!instaBuild) itemStack.shrink(1);
            return InteractionResult.sidedSuccess(level().isClientSide());
        }
        if (getFoodForStage(itemStack) || isInMitosisState() && getFoodForMitosis(itemStack)) {
            if (isInMitosisState()) mitosisGrowthInteraction(itemStack);
            else growthInteraction(itemStack);
            if (!instaBuild) itemStack.shrink(1);
            return InteractionResult.sidedSuccess(level().isClientSide());
        }
        if (secondaryInteract(player, itemStack)) return secondaryResult(player, itemStack);

        if (isOwnedBy(player) && isTamed()) {
            if (aggroTriggers(itemStack) && player.isSecondaryUseActive()) {
                return switchAttackState(player);
            } else if (itemStack.getItem() instanceof PlantCosmeticItem cosmeticItem && cosmeticItem.isEquipable(this)) {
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
        return super.mobInteract(player, hand);
    }

    public void ageUp(int amount) {
        int i = getAge();
        i -= amount * 20;
        if (i < 0) i = 0;
        setAge(Math.max(i, getAgeLimit(0)));
    }

    public int getSpeedUpSecondsWhenFeeding(int ticksUntilAdult) {
        int i = (int) ((float) (ticksUntilAdult / 20) * 0.1F);;
        return getAge() - i < getAgeLimit(0) ? 0 : i;
    }

    public void tame(Player player) {
        reassessTameGoals();
        setPersistenceRequired();
        setTame(true);
        setOwnerUUID(player.getUUID());
        tamedAttributes(isTamed());
        setRooted(false);
        FWCriteriaTriggers.TAME_PLANT.trigger(player, this);
    }

    protected boolean aggroTriggers(ItemStack stack) { return stack.is(ItemTags.SWORDS) || stack.is(ItemTags.AXES); }

    public InteractionResult switchAttackState(Player player) {
        setAttackOnSight(!shouldAttackOnSight());
        setTarget(null);
        if (shouldAttackOnSight()) player.displayClientMessage(Component.translatable(InteractionIds.plantAggroTrue.id()), true);
        else player.displayClientMessage(Component.translatable(InteractionIds.plantAggroFalse.id()), true);

        return InteractionResult.SUCCESS;
    }

    public InteractionResult sit(boolean state) { return sit(null, state, false); }
    public InteractionResult sit(Player player, boolean state, boolean sendSystemMsg) {
        if (isTamed() && !isPotted()) {
            if (!isPlantSleeping()) {
                String sit = state ? InteractionIds.plantSit.id() : InteractionIds.plantUnSit.id();
                if (sendSystemMsg && player != null)
                    player.displayClientMessage(Component.translatable(sit), true);
                if (isPlantAlive())
                    setPlantPose(state ? PlantPose.SIT : PlantPose.UN_SIT, sitAnimDuration());
                setOrderedToSit(state);
                setRooted(state);
            } else {
                if (player != null)
                    player.displayClientMessage(Component.translatable(InteractionIds.plantSleepInteract.id(), getName()), true);
            }
            setTarget(null);
        }
        return InteractionResult.SUCCESS;
    }

    public boolean canBeShoveled(Player player) {
        return player instanceof ServerPlayer
                && (playerInstaBuild(player)
                || (isTamed() ? isOwnedBy(player) :
                getTeam() != null && player.isAlliedTo(getTeam()) || getTeam() == null && getTarget() != player)
        ) && isPlantAlive();
    }

    public InteractionResult shoveled(Player player) {
//        ItemStack itemStack = getPickedResult(null);
//        saveToPacketTag(itemStack, itemStack.getOrCreateTag(), isTamed(), isPlantBaby());
//        if (!playerInstaBuild(player) || isTamed())
//            spawnFWItemAtLocation(itemStack);
        setShoveled(true);
        setShoveledDropPacket(!playerInstaBuild(player) || isTamed());
        discard();
        return InteractionResult.SUCCESS;
    }

    public InteractionResult shovelError(Player player, ItemStack stack) {
        if (!isPlantAlive()) {
            player.displayClientMessage(Component.translatable(InteractionIds.shoveledDeadPlant.id()), true);
        } else if (!isOwnedBy(player))
            player.displayClientMessage(Component.translatable(InteractionIds.shoveledNotOwnedPlant.id()), true);
        playSound(FWSounds.BUZZER.get());
        return InteractionResult.FAIL;
    }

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

    @Override public int getSunCost() { return plantInfo().sunCost(); }
    @Override public int getPacketCooldown() { return plantInfo().packetCooldown(); }
    public boolean isAbleToMove() { return plantInfo().isAbleToMove() && !isPotted(); }
    @Override public boolean canSprint() { return plantInfo().isAbleToSprint(); }
    public boolean canVisuallyShake() { return plantInfo().canVisuallyShake(); }
    public int spawnAnimDuration() { return plantInfo().spawnAnimDuration(); }
    public int sitAnimDuration() { return plantInfo().sitAnimDuration(); }
    public int finalGrowthStage() { return plantInfo().finalGrowthStage(); }

    public boolean isReadyToBeWatered() { return true; }
    public void watered() {
        if (isInMitosisState()) {
            if (getAge() == getMitosisAgeLimit(0) && getMitosisStage() < 2) {
                setMitosisStage(getMitosisStage() + 1);
                particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(true, this, UniformInt.of(3, 5));
            }
        } else if (getAge() == getAgeLimit(0) && getGrowthStage() < 3 && !isAgeLocked()) {
            setGrowthStage(getGrowthStage() + 1);
            particleUtil(level(), ParticleTypes.HAPPY_VILLAGER, position()).spread(true, this, UniformInt.of(3, 5));
        }
    }

    public boolean processHealing(Player player, ItemStack stack) {
        boolean isHurt = getHealth() < getMaxHealth();
        boolean sunPouch = stack.getItem() instanceof ISunStorage sp && (sp.hasSun(stack) || playerInstaBuild(player));
        boolean sun = stack.is(FWItems.SUN.get()) || sunPouch;
        if (!isPlantAlive()) {
            if (isTamed()) return sun || stack.is(FWItems.RADIANT_SUN.get());
            else if (isPotted()) return sun;
        }
        return isHurt && (sun || stack.is(FWItems.FERTILIZER.get()));
    }
    public void healResult(Player player, ItemStack stack) {
        boolean shouldDeplete = !playerInstaBuild(player);
        boolean pouch = stack.getItem() instanceof SunPouchItem;
        boolean sunPouch = pouch && (stack.getItem() instanceof ISunStorage sp && sp.hasSun(stack) || playerInstaBuild(player));
        boolean sun = stack.is(FWItems.SUN.get()) || sunPouch;
        boolean radiantSun = stack.is(FWItems.RADIANT_SUN.get());

        if (isPlantAlive()) {
            heal(stack.is(FWItems.FERTILIZER.get()) ? 10 + (getMaxHealth() / 2) : Math.max(getMaxHealth() / Math.max(getSunCost(), 1), 1));
            if (shouldDeplete) {
                if (pouch) ISunStorage.deductSunInItem(stack, 1);
                else stack.shrink(1);
            }
        } else {
            if (sun || radiantSun) {
                revivePlant(getMaxHealth() * (stack.is(FWItems.SUN.get()) || stack.getItem() instanceof ISunStorage ? 0.25F : 1));
                if (shouldDeplete) {
                    if (pouch) ISunStorage.deductSunInItem(stack, 1);
                    else stack.shrink(1);
                }
            }
        }
        playSound(FWSounds.COLLECT_SUN.get());
    }

    public boolean secondaryInteract(Player player, ItemStack stack) { return false; }
    public InteractionResult secondaryResult(Player player, ItemStack stack) { return InteractionResult.PASS; }

    public boolean canPerformMitosis() { return !getType().is(FWEntityTypeTags.MITOSIS_BLACKLIST) && !isBaby(); }

    public List<PlantTileType> getTileTypes() { return PlantTileType.getTileTypeForTag(this); }

    public boolean isPlantableOn(Level level, BlockPos spawnPos, BlockState blockState, VoxelShape shape) {
        return PlantTileType.plantableOn(level, spawnPos, blockState, shape, this);
    }
    public boolean isPottableOn(Map<Item, PotInteraction> map) { return PlantTileType.pottableOn(map, this); }
    public ParticleOptions getPlantingParticle() {
        List<ParticleOptions> list = Lists.newArrayList();
        getTileTypes().forEach(tileType -> {
            if (tileType.getPlantingParticles() != null)
                list.add(tileType.getPlantingParticles().particles(level().getBlockState(blockPosition())));
        });
        return list.stream().findFirst().orElse(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()));
    }
    public SoundEvent getShoveledSound() {
        List<SoundEvent> list = Lists.newArrayList();
        getTileTypes().forEach(tileType -> {
            var pos = blockPosition();
            var state = level().getBlockState(pos);
            var shape = state.getCollisionShape(level(), pos);
            if ((isPlantableOn(level(), pos.below(), state, shape)
                    || state.getBlock() instanceof AbstractPotBlock potBlock && isPottableOn(potBlock.getInteractions()))
            && tileType.getShoveledSound() != null)
                list.add(tileType.getShoveledSound().get());
        });
        return list.stream().findFirst().orElse(FWSounds.SHOVELING.get());
    }
    public boolean canBePlantedOn() { return (!getType().is(FWEntityTypeTags.CANT_PLANT_ON) || !isTamed()); }
    public boolean canBePlantedAround() { return (!getType().is(FWEntityTypeTags.CANT_PLANT_ON) || !isTamed()); }
    public boolean ignorePacket() { return getBbWidth() < 0.8; }
    public boolean floatsInLiquid() { return PlantTileType.floatsInLiquid(this); }
    public SoundEvent getPacketSound() { return getType().is(FWEntityTypeTags.AQUATIC_PLANT) ? FWSounds.PLANTING_AQUATIC.get() : FWSounds.PLANTING.get(); }

    @Override public @Nullable LivingEntity getAllyTarget() { return allyTarget; }

    @Override
    public void setAllyTarget(@Nullable LivingEntity target) {
        LivingChangeAllyTargetEvent changeTargetEvent = FWHooks.onLivingChangeAllyTarget(this, target, MOB_TARGET);
        if(!changeTargetEvent.isCanceled()) {
            allyTarget = changeTargetEvent.getNewTarget();
        }
    }

    // ----- [ CLIENT ]

    public boolean playIdleAnim() { return !hasPlantPose(PlantPose.SPAWN) && isPlantAlive() && !isPlantSleeping(); }
    public boolean playIdleLeafAnim() { return isPlantAlive() && !isPlantSleeping(); }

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

    public void blinkTick() { blinkIntervalO = blinkInterval; }

    public void blink(boolean shouldBlink, int interval) {
        blink = shouldBlink;
        blinkInterval = interval;
    }

    public float getBlinkInterval(float partialTick) { return Mth.lerp(partialTick, blinkIntervalO, blinkInterval); }

    public boolean isBlinking() { return blink; }
    //    public void idleTick() {
//        ageIdleTick++;
//        idleTickO = idleTick;
//        float f1 = walkAnimation.isMoving() || getAnimDelay() > 0 ? 1 : -1;
//        idleTick = Mth.clamp(idleTick + (f1 * 0.1F), 0, 1);
//    }

    public void fallTick() {
        float yDelta = (float) getDeltaMovement().y;
        float fall = isInFluidType() ? (yDelta > 0.1F || yDelta < -0.1F ? yDelta : 0) : !onGround() ? (yDelta > 0.1F || yDelta < -0.1F ? yDelta : 0) : 0;
        fallAnimO = fallAnim;

        if (yDelta > 0.1F || yDelta < -0.1F) fallAnim = Mth.clamp(fallAnim + fall, -1, 1);
        else fallAnim = Mth.clampedLerp(fallAnim, 0, Math.max(0.15F, fallAnimO));
    }

//    public void landTick() {
//        landTickO = landTick;
//        if (onGround()) {
//            if (landTickTime < 2) landTickTime++;
//            landed = landTickTime == 1;
//        }
//        if (landed) landTick = 10;
//        if (landTick > 0) landTick--;
//    }

    public float getIdleAgeTick(float partialTick) { return ageIdleTick + partialTick; }

    public float brightness(float partialTick) { return Mth.lerp(partialTick, brightnessO, getBrightness()); }
    public void brightnessTick() {
        if (level().isClientSide())
            brightnessO = getBrightness();
    }

    public float fall(float partialTick) { return Mth.lerp(partialTick, fallAnimO, fallAnim); }
    public float getIdleTick(float partialTick) { return Mth.lerp(partialTick, idleTickO, idleTick); }

    public void playAttackSound() { playSound(FWSounds.THROW.get(), 1, (float) getActionSpeed()); }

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

    public boolean isShaking() { return isFullyFrozen(); }

    @Override
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this, hasPlantPose(PlantPose.SPAWN) ? 1 : hasPlantPose(PlantPose.TRANSFORMED) ? 2 : 0);
    }

    @Override
    public void recreateFromPacket(@NotNull ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        if (packet.getData() == 1) spawnAnim.start(tickCount);
        else if (packet.getData() == 2) transformed.start(tickCount);
    }

    @Override
    public boolean hasCustomOutlineRendering(Player player) {
        return !isPlantAlive() && (isOwnedBy(player) || isGrownBy(player));
    }

    // -------------------------------- [ PLANT ACTION ] -------------------------------- //

//    @Override public ActionConfig actConfig() { return new ActionConfig(); }

    @Override public void preAction() { broadcastActionAnim(); }
}
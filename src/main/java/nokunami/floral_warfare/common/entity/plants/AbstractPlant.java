package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.Team;
import nokunami.floral_warfare.api.GardenGrown;
import nokunami.floral_warfare.api.Packetable;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import nokunami.floral_warfare.common.registries.FWSounds;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;

import static nokunami.floral_warfare.common.item.SeedPacketItem.*;

public abstract class AbstractPlant extends PathfinderMob implements /*OwnableEntity,*/ GardenGrown, Packetable {
    private static final EntityDataAccessor<Boolean> PERSISTENT_PLANT = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_PLANT_ALIVE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> TAMED = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SITTING = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> ROOT_STATUS = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> SLEEPING = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> AGE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SWOON_TIME = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Optional<UUID>> OWNER = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Optional<UUID>> GARDENER = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Boolean> FROM_PACKET = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> ANIM_EVENT = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> ANIM_OVERRIDE = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SYNCED_ACT_ID = SynchedEntityData.defineId(AbstractPlant.class, EntityDataSerializers.INT);

    public boolean blink = false;
    public int blinkInterval = 30;
    public AnimationState
            spawnAnim = new AnimationState(),
            idleAnim = new AnimationState(),
            leafAnim = new AnimationState(),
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

    protected AbstractPlant(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        reassessTameGoals();
        setPersistenceRequired();
        if (tickCount <= 0) spawnAnim.start(tickCount);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setPersistentPlant(false);
        setPlantAlive(true);
        setRooted(true);
        setSwoonTime(2400);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

    // -------------------------------- [ DATA ] -------------------------------- //

    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PERSISTENT_PLANT, false);
        entityData.define(IS_PLANT_ALIVE, true);
        entityData.define(TAMED, false);
        entityData.define(ROOT_STATUS, true);
        entityData.define(SITTING, false);
        entityData.define(SLEEPING, false);
        entityData.define(AGE, 0);
        entityData.define(SWOON_TIME, 2400);
        entityData.define(OWNER, Optional.empty());
        entityData.define(GARDENER, Optional.empty());
        entityData.define(FROM_PACKET, false);
        entityData.define(ANIM_EVENT, 0);
        entityData.define(ANIM_OVERRIDE, false);
        entityData.define(SYNCED_ACT_ID, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("PersistentPlant", isPersistentPlant());
        tag.putBoolean("Living", isPlantAlive());
        if (getAge() != 0) tag.putInt("PlantAge", getAge());
        tag.putBoolean("Rooted", isRooted());
        tag.putBoolean("Sitting", isOrderedToSit());
        if (getOwnerUUID() != null) tag.putUUID("Owner", getOwnerUUID());
        if (getGardenerUUID() != null) tag.putUUID("Gardener", getGardenerUUID());
        tag.putBoolean("FromPacket", fromPacket());
        tag.putInt("AnimEvent", getAnimEvent());
        tag.putBoolean("AnimOverride", getAnimOverride());
        tag.putInt("SyncedActId", getSyncedActId());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPersistentPlant(tag.getBoolean("PersistentPlant"));
        setPlantAlive(tag.getBoolean("Living"));
        if (tag.contains("PlantAge")) setAge(tag.getInt("Age"));
        setRooted(tag.getBoolean("Rooted"));
        setOrderedToSit(tag.getBoolean("Sitting"));
        UUID uuid;
        if (tag.hasUUID("Owner")) uuid = tag.getUUID("Owner");
        else {
            String s = tag.getString("Owner");
            uuid = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
        }
        if (uuid != null) {
            try {
                setOwnerUUID(uuid);
                setTame(true);
            } catch (Throwable throwable) {
                setTame(false);
            }
        }
        UUID gardenerUUID;
        if (tag.hasUUID("Gardener")) gardenerUUID = tag.getUUID("Gardener");
        else {
            String s = tag.getString("Gardener");
            gardenerUUID = OldUsersConverter.convertMobOwnerIfNecessary(Objects.requireNonNull(getServer()), s);
        }
        if (gardenerUUID != null) setGardenerUUID(gardenerUUID);
        setFromPacket(tag.getBoolean("FromPacket"));
        setAnimEvent(tag.getInt("AnimEvent"));
        setAnimOverride(tag.getBoolean("AnimOverride"));
        setSyncedActId(tag.getInt("SyncedActId"));
    }

    public boolean isOrderedToSit() { return entityData.get(SITTING); }
    public void setOrderedToSit(boolean shouldSit) { entityData.set(SITTING, shouldSit); }

    public boolean isRooted() { return entityData.get(ROOT_STATUS); }
    public void setRooted(boolean root) { entityData.set(ROOT_STATUS, root); }

    public boolean isPlantSleeping() { return entityData.get(SLEEPING); }
    public void setPlantSleeping(boolean sleep) { entityData.set(SLEEPING, sleep); }

    @Override public @Nullable UUID getOwnerUUID() { return entityData.get(OWNER).orElse(null); }
    public void setOwnerUUID(@Nullable UUID pUuid) { entityData.set(OWNER, Optional.ofNullable(pUuid)); }

    @Override public @Nullable UUID getGardenerUUID() { return entityData.get(GARDENER).orElse(null); }
    public void setGardenerUUID(@Nullable UUID uuid) { entityData.set(GARDENER, Optional.ofNullable(uuid)); }

    public int getAge() { return entityData.get(AGE); }
    public void setAge(int age) { entityData.set(AGE, age); }

    @Override public boolean isPacketable(Player player) { return isTamed() ? getOwner() != null && getOwner().is(player) : getTarget() == null; }

    @Override public boolean fromPacket() { return entityData.get(FROM_PACKET); }
    @Override public void setFromPacket(boolean fromPacket) { entityData.set(FROM_PACKET, fromPacket); }

    @Override public void saveToPacketTag(ItemStack stack) { Packetable.saveDefaultDataToPacketTag(this, stack); }
    @Override public void loadFromPacketTag(CompoundTag tag) { Packetable.loadDefaultDataFromBucketTag(this, tag); }

    public boolean isPersistentPlant() { return entityData.get(PERSISTENT_PLANT); }
    public void setPersistentPlant(boolean set) { entityData.set(PERSISTENT_PLANT, set); }

    public boolean isPlantAlive() { return entityData.get(IS_PLANT_ALIVE); }
    public void setPlantAlive(boolean set) { entityData.set(IS_PLANT_ALIVE, set); }

    public void setSwoonTime(int time) { entityData.set(SWOON_TIME, time); }
    public int getSwoonTime() { return entityData.get(SWOON_TIME); }

    public void setAnimEvent(int anim) { entityData.set(ANIM_EVENT, anim); }
    public int getAnimEvent() { return entityData.get(ANIM_EVENT); }

    public void setAnimOverride(boolean override) { entityData.set(ANIM_OVERRIDE, override); }
    public boolean getAnimOverride() { return entityData.get(ANIM_OVERRIDE); }

    public void setSyncedActId(int id) { entityData.set(SYNCED_ACT_ID, id); }
    public int getSyncedActId() { return entityData.get(SYNCED_ACT_ID); }

    public <T extends AbstractPlant> T convertPlant(EntityType<?> type, boolean transferInv) {
        if (isRemoved()) return null;
        else {
            T t = (T) type.create(level());
            if (t == null) return null;
            else {
                t.copyPosition(this);
                t.setBaby(isBaby());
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

    public AbstractPlant extraData(AbstractPlant type) {
        if (isTamed()) type.tame((Player) getOwner());
        if (getGardener() != null) type.setGardenerUUID(getGardenerUUID());
        return type;
    }

    // -------------------------------- [ ENTITY LOGIC ] -------------------------------- //

    public boolean canBeLeashed(@NotNull Player player) { return !isLeashed(); }

    public void handleEntityEvent(byte pId) {
        if (pId == 7) spawnTamingParticles(true);
        else if (pId == 6) spawnTamingParticles(false);
        else if (pId == 5) {
            syncedActions();
        } else if (pId == 4) {
            stopAllActionAnimation();
            actionAnim(getAnimEvent()).start(tickCount);
        } else super.handleEntityEvent(pId);
    }

    public void syncedActions() { }

    public void sendAnimEvent(int type) { sendAnimEvent(type, true); }
    public void sendAnimEvent(int type, boolean stopOtherAnim) {
        setAnimEvent(type);
        setAnimOverride(stopOtherAnim);
        level().broadcastEntityEvent(this, (byte) 4);
    }
    public void sendSyncedActionsEvent() { level().broadcastEntityEvent(this, (byte) 5); }

    public List<AbstractPlant> getNearbyPlants(double dist) { return level().getEntitiesOfClass(AbstractPlant.class, getBoundingBox().inflate(dist)); }

    @Override
    public void aiStep() {
        super.aiStep();
        if (isPlantAlive() && !isPlantSleeping()) {
            int i = getAge();
            if (i < 0) {
                ++i;
                setAge(i);
            } else if (i > 0) {
                --i;
                setAge(i);
            }
        }
    }

    protected void reassessTameGoals() { }

    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, PlantAttributeValues.normalHealth, PlantAttributeValues.normalTamedHealth);
    }

    @Override protected @NotNull MovementEmission getMovementEmission() { return MovementEmission.NONE; }

    @Override public @NotNull Vec3 getDeltaMovement() { return isRooted() || !isAbleToMove() ? Vec3.ZERO : super.getDeltaMovement(); }
    @Override public void setDeltaMovement(@NotNull Vec3 vec3) { if (!isRooted() || !isAbleToMove()) super.setDeltaMovement(vec3); }

    public boolean isTamable() { return !getType().is(FWEntityTypeTags.IS_NOT_TAMABLE); }

    public boolean canPerformActions() { return true; }

    public boolean canAttack(@NotNull LivingEntity target) {
        return !isOwnedBy(target) && super.canAttack(target);
    }

    public boolean isOwnedBy(LivingEntity entity) {
        return isTamed() ? entity == getOwner() : entity == getGardener();
    }

    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (!(target instanceof Creeper) && !(target instanceof Ghast)) {
            if (target instanceof AbstractPlant plant) {
                return !plant.isTamed() || plant.getOwner() != owner;
            } else if (target instanceof Player && owner instanceof Player && !((Player)owner).canHarmPlayer((Player)target)) {
                return false;
            } else {
                return !(target instanceof OwnableEntity o) || o.getOwner() != null;
            }
        } else {
            return false;
        }
//        return true;
    }

    @Override
    public Team getTeam() {
        return isTamed() && getOwner() != null ? getOwner().getTeam() : super.getTeam();
    }

    @Override
    public boolean isAlliedTo(@NotNull Entity entity) {
        return isTamed() ? (getOwner() != null ? (entity == getOwner() || getOwner().isAlliedTo(entity)) : super.isAlliedTo(entity)) : super.isAlliedTo(entity);
    }

    public void die(@NotNull DamageSource cause) {
        // FORGE: Super moved to top so that death message would be cancelled properly
        Component deathMessage = getCombatTracker().getDeathMessage();
        super.die(cause);
//        dyingAnim.start(tickCount);

        if (dead)
            if (!level().isClientSide && level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES) && getOwner() instanceof ServerPlayer) {
                getOwner().sendSystemMessage(deathMessage);
            }
    }

    @Override public boolean removeWhenFarAway(double pDistanceToClosestPlayer) { return false; }

    public boolean isAbleToMove() { return true; }

    public void revivePlant(float healAmount) {
        heal(healAmount);
        setSwoonTime(2400);
        setPlantAlive(true);
        sendAnimEvent(9);
    }

    public boolean sleepingConditions() { return false; }

    // -------------------------------- [ INTERACTION ] -------------------------------- //

    public boolean isTamed() { return entityData.get(TAMED); }
    public void setTame(boolean tame) {
        entityData.set(TAMED, tame);
        reassessTameGoals();
        tamedAttributes(tame);
    }

    public void tame(Player player) {
        setTame(true);
        setOwnerUUID(player.getUUID());
        setPersistentPlant(true);
        setRooted(false);
        if (player instanceof ServerPlayer) {
            FWCriteriaTriggers.TAME_PLANT.trigger((ServerPlayer) player, this);
        }
    }

    public InteractionResult sit(Player player, boolean state, boolean sendSystemMsg) {
        if (isTamed()) {
            if (!isPlantSleeping()) {
                setOrderedToSit(state);
                setRooted(state);
                if (state) {
                    if (sendSystemMsg) player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_sit_desc", "Waiting"), true);
                    setPose(Pose.SITTING);
                } else {
                    if (sendSystemMsg) player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_unsit_desc", "Following"), true);
                    unSitAnim.start(tickCount);
                    setPose(Pose.STANDING);
                }
            } else {
                player.displayClientMessage(Component.translatableWithFallback("entity.floral_warfare.plant_sleep_interact", "%s is asleep.", getName()), true);
            }
            setTarget(null);
        }
        return InteractionResult.SUCCESS;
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

    // -------------------------------- [ CLIENT ] -------------------------------- //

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
    protected void spawnTamingParticles(boolean pTamed) {
        ParticleOptions particleoptions = ParticleTypes.HEART;
        if (!pTamed) {
            particleoptions = ParticleTypes.SMOKE;
        }

        for(int i = 0; i < 7; ++i) {
            double d0 = random.nextGaussian() * 0.02D;
            double d1 = random.nextGaussian() * 0.02D;
            double d2 = random.nextGaussian() * 0.02D;
            level().addParticle(particleoptions, getRandomX(1.0D), getRandomY() + 0.5D, getRandomZ(1.0D), d0, d1, d2);
        }
    }

    public boolean isShaking() { return false; }
}

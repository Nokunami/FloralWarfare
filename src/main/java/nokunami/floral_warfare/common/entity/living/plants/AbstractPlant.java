package nokunami.floral_warfare.common.entity.living.plants;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.OldUsersConverter;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.scores.Team;
import nokunami.floral_warfare.api.GardenGrown;
import nokunami.floral_warfare.api.Packetable;
import nokunami.floral_warfare.common.entity.MobUtil;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.registries.FWCriteriaTriggers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public abstract class AbstractPlant extends PathfinderMob implements OwnableEntity, GardenGrown, Packetable {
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

    protected AbstractPlant(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        reassessTameGoals();
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficulty, @NotNull MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setPersistentPlant(false);
        setPlantAlive(true);
        setRooted(true);
        setSwoonTime(2400);
        return super.finalizeSpawn(level, difficulty, type, data, tag);
    }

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
    }

    public boolean canBeLeashed(@NotNull Player player) { return !isLeashed(); }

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

    /**
     * Handles an entity event received from a {@link net.minecraft.network.protocol.game.ClientboundEntityEventPacket}.
     */
    public void handleEntityEvent(byte pId) {
        if (pId == 7) spawnTamingParticles(true);
        else if (pId == 6) spawnTamingParticles(false);
        else super.handleEntityEvent(pId);
    }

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

    public boolean isTamed() { return entityData.get(TAMED); }
    public void setTame(boolean tame) {
        entityData.set(TAMED, tame);
        reassessTameGoals();
        tamedAttributes(tame);
    }

    protected void reassessTameGoals() {
    }

    public void tamedAttributes(boolean tamed) {
        MobUtil.tamedHealthStat(this, tamed, PlantAttributeValues.normalHealth, PlantAttributeValues.normalTamedHealth);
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

    public boolean canPerformActions() { return true; }

    public boolean canAttack(@NotNull LivingEntity target) {
//        return !isOwnedBy(target) && super.canAttack(target);
        return super.canAttack(target);
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity target) {
        if (getOwnerUUID() != null && target instanceof LivingEntity living) {
            living.setLastHurtByPlayer(level().getPlayerByUUID(getOwnerUUID()));
        }
        return super.doHurtTarget(target);
    }

    public boolean isOwnedBy(LivingEntity entity) {
        return entity == getOwner();
    }

    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (!(target instanceof Creeper) && !(target instanceof Ghast)) {
            if (target instanceof BasePlant plant) {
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
//        return isTamed() && getOwner() != null ? getOwner().getTeam() : super.getTeam();
        if (this.isTamed()) {
            LivingEntity livingentity = this.getOwner();
            if (livingentity != null) {
                return livingentity.getTeam();
            }
        }

        return super.getTeam();
    }

    @Override
    public boolean isAlliedTo(@NotNull Entity entity) {
//        return super.isAlliedTo(entity) || isTamed() && (getOwner() != null || getGardener() != null || getOwner() != entity || getGardener() != entity);
//        if (this.isTamed()) {
//            LivingEntity livingentity = this.getOwner();
//            if (entity == livingentity) {
//                return true;
//            }
//
//            if (livingentity != null) {
//                return livingentity.isAlliedTo(entity);
//            }
//        }
//        return super.isAlliedTo(entity);
        return isTamed() ? (getOwner() != null ? (entity == getOwner() || getOwner().isAlliedTo(entity)) : super.isAlliedTo(entity)) : super.isAlliedTo(entity);
    }

    public void die(@NotNull DamageSource cause) {
        // FORGE: Super moved to top so that death message would be cancelled properly
        Component deathMessage = getCombatTracker().getDeathMessage();
        super.die(cause);

        if (dead)
            if (!level().isClientSide && level().getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES) && getOwner() instanceof ServerPlayer) {
                getOwner().sendSystemMessage(deathMessage);
            }
    }

    public boolean isOrderedToSit() { return entityData.get(SITTING); }
    public void setOrderedToSit(boolean shouldSit) { entityData.set(SITTING, shouldSit); }

    public boolean isRooted() { return entityData.get(ROOT_STATUS); }
    public void setRooted(boolean root) { entityData.set(ROOT_STATUS, root); }

    public boolean isPlantSleeping() { return entityData.get(SLEEPING); }
    public void setPlantSleeping(boolean sleep) { entityData.set(SLEEPING, sleep); }

    @Override
    public @Nullable UUID getOwnerUUID() { return entityData.get(OWNER).orElse(null); }
    public void setOwnerUUID(@Nullable UUID pUuid) { entityData.set(OWNER, Optional.ofNullable(pUuid)); }

    @Override
    public @Nullable UUID getGardenerUUID() { return entityData.get(GARDENER).orElse(null); }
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

    public boolean isAbleToMove() { return true; }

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

    public boolean sleepingConditions() { return false; }

    public boolean isShaking() { return false; }
}

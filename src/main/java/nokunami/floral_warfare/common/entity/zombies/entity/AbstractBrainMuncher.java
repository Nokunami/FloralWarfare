package nokunami.floral_warfare.common.entity.zombies.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.*;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.ForgeEventFactory;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.CombatMovementGoal;
import nokunami.floral_warfare.common.entity.ai.goal.zombies.*;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.zombies.ZombieInfo;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
import nokunami.floral_warfare.common.item.GravePacketItem;
import nokunami.floral_warfare.common.item.ZombieArmorItem;
import nokunami.floral_warfare.common.network.syncher.FWEntityDataSerializers;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWDamageTags;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;

import static nokunami.floral_warfare.api.util.MobUtil.customHurt;
import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultZombie;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public abstract class AbstractBrainMuncher extends Monster implements NeutralMob, IFWAction {
    protected static final EntityDataAccessor<BlockPos> PATROL_BLOCK_POS = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BLOCK_POS);
    protected static final EntityDataAccessor<Boolean> PATROL_LEADER = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> PATROLLING = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> DECAY = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Boolean> IS_CELEBRATING = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Integer> LIMB = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> HEAD = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Integer> ANIM_EVENT = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<Boolean> ANIM_OVERRIDE = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Optional<BlockPos>> BEACON_POS = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.OPTIONAL_BLOCK_POS);
    protected static final EntityDataAccessor<Boolean> ACT = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.BOOLEAN);
    protected static final EntityDataAccessor<Float> ACT_TICK = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.FLOAT);
    protected static final EntityDataAccessor<Integer> REPEATS = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<ActionState> ACTION_STATE = SynchedEntityData.defineId(AbstractBrainMuncher.class, FWEntityDataSerializers.ACTION_STATE);
    protected static final EntityDataAccessor<Integer> ATTACK_STATE = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.INT);

    public GardenRaid raid;
    private int wave;
    private boolean canJoinRaid = true;
    private int ticksOutsideRaid;
    public static final Predicate<ItemEntity> ALLOWED_ITEMS = item -> !item.hasPickUpDelay() &&
            item.isAlive() && ItemStack.matches(item.getItem(), GardenRaid.getLeaderBannerInstance());

    private static final EntityDataAccessor<Integer> REMAINING_ANGER_TIME = SynchedEntityData.defineId(AbstractBrainMuncher.class, EntityDataSerializers.INT);
    private UUID persistentAngerTarget;
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);

    public final WalkAnimationState customWalkAnim = new WalkAnimationState();
    public AnimationState
            spawnAnim = new AnimationState(),
            idleAnim = new AnimationState(),
            dyingAnim = new AnimationState(),
            actionAnim1 = new AnimationState(),
            actionAnim2 = new AnimationState(),
            actionAnim3 = new AnimationState(),
            actionAnim4 = new AnimationState(),
            actionAnim5 = new AnimationState(),
            startBiteAttackAnim = new AnimationState(),
            leftBiteAttackAnim = new AnimationState(),
            rightBiteAttackAnim = new AnimationState(),
            biteAttackAnim = new AnimationState(),
            stopBiteAttackAnim = new AnimationState(),
            mouthAnim = new AnimationState(),
            celebrateAnim = new AnimationState()
            ;
    public int mouthTick = random.nextIntBetweenInclusive(2, 40);

    public AbstractBrainMuncher(EntityType<? extends AbstractBrainMuncher> type, Level level) { super(type, level); }

    @Nullable
    public SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor level, @NotNull DifficultyInstance difficultyInstance, @NotNull MobSpawnType type, @Nullable SpawnGroupData groupData, @Nullable CompoundTag tag) {
        patrolSpawn(level, type);
        return super.finalizeSpawn(level, difficultyInstance, type, groupData, tag);
    }

    // ------ [ DATA ]

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(PATROL_BLOCK_POS, BlockPos.ZERO);
        entityData.define(PATROL_LEADER, false);
        entityData.define(PATROLLING, false);
        entityData.define(IS_CELEBRATING, false);
        entityData.define(DECAY, false);
        entityData.define(LIMB, 0);
        entityData.define(HEAD, 0);
        entityData.define(ANIM_EVENT, 0);
        entityData.define(ANIM_OVERRIDE, false);
        entityData.define(REMAINING_ANGER_TIME, 0);
        entityData.define(BEACON_POS, Optional.empty());
        entityData.define(ACT, true);
        entityData.define(ACT_TICK, getDefaultActTick());
        entityData.define(REPEATS, 0);
        entityData.define(ACTION_STATE, ActionState.NONE);
        entityData.define(ATTACK_STATE, 0);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (getPatrolTarget() != null) {
            tag.put("PatrolTarget", NbtUtils.writeBlockPos(getPatrolTarget()));
        }
        tag.putBoolean("PatrolLeader", isPatrolLeader());
        tag.putBoolean("Patrolling", isPatrolling());
        tag.putBoolean("IsDecaying", isDecaying());
        tag.putInt("DetachedArm", getDetachArm());
        tag.putInt("DetachedHead", getDetachHead());
        getBeaconPos().ifPresent((pos) -> {
            tag.putInt("BeaconX", pos.getX());
            tag.putInt("BeaconY", pos.getY());
            tag.putInt("BeaconZ", pos.getZ());
        });
        saveFWAction(tag);

        addPersistentAngerSaveData(tag);
        tag.putInt("AttackState", getAttackState());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("PatrolTarget")) {
            setPatrolTarget(NbtUtils.readBlockPos(tag.getCompound("PatrolTarget")));
        }
        setPatrolLeader(tag.getBoolean("PatrolLeader"));
        setPatrolling(tag.getBoolean("Patrolling"));
        shouldDecay(tag.getBoolean("IsDecaying"));
        setDetachArm(tag.getInt("DetachedArm"));
        setDetachHead(tag.getInt("DetachedHead"));
        if (tag.contains("BeaconX", 99) && tag.contains("BeaconY", 99) && tag.contains("BeaconZ", 99)) {
            BlockPos blockpos = new BlockPos(tag.getInt("BeaconX"), tag.getInt("BeaconY"), tag.getInt("BeaconZ"));
            setBeaconPos(blockpos);
        }
        loadFWAction(tag);

        readPersistentAngerSaveData(level(), tag);
        setAttackState(tag.getInt("AttackState"));
    }

    @Nullable public BlockPos getPatrolTarget() { return this.entityData.get(PATROL_BLOCK_POS); }
    public void setPatrolTarget(BlockPos pos) { entityData.set(PATROL_BLOCK_POS, pos); setPatrolling(true); }
    public boolean hasPatrolTarget() { return getPatrolTarget() != null; }

    public boolean isPatrolLeader() { return this.entityData.get(PATROL_LEADER); }
    public void setPatrolLeader(boolean leader) { entityData.set(PATROL_LEADER, leader); setPatrolling(true); }

    public boolean isPatrolling() { return this.entityData.get(PATROLLING); }
    public void setPatrolling(boolean patrolling) { this.entityData.set(PATROLLING, patrolling); }

    public boolean isDecaying() { return entityData.get(DECAY); }
    public void shouldDecay(boolean decayHealth) { entityData.set(DECAY, decayHealth); }

    public boolean isArmDetached() { return getDetachArm() == 1; }
    public int getDetachArm() { return entityData.get(LIMB); }
    public void setDetachArm(int state) { entityData.set(LIMB, state); }

    public boolean isHeadDetached() { return getDetachHead() == 1; }
    public int getDetachHead() { return entityData.get(HEAD); }
    public void setDetachHead(int state) { entityData.set(HEAD, state); }

    public void setBeaconPos(BlockPos pos) { entityData.set(BEACON_POS, Optional.of(pos)); }
    public Optional<BlockPos> getBeaconPos() { return entityData.get(BEACON_POS); }
    public void clearBeaconPos() { entityData.set(BEACON_POS, Optional.empty()); }
    public boolean hasBeaconPos() { return getBeaconPos().isPresent(); }

    @Override public boolean isAct() { return entityData.get(ACT); }
    @Override public void setAct(boolean b) { entityData.set(ACT, b); }

    @Override public void setActTick(float tick) { entityData.set(ACT_TICK, tick); }
    @Override public float getActTick() { return entityData.get(ACT_TICK); }
    @Deprecated public float getDefaultActTick() { return 20; }

    @Override public void setRepeats(int amount) { entityData.set(REPEATS, amount); }
    @Override public int getRepeats() { return entityData.get(REPEATS); }

    @Override public ActionState getActionState() { return entityData.get(ACTION_STATE); }
    @Override public void setActionState(ActionState state) { entityData.set(ACTION_STATE, state); }

    public int getAttackState() { return entityData.get(ATTACK_STATE); }
    public void setAttackState(int i) { entityData.set(ATTACK_STATE, i); }

    // ------ [ ENTITY LOGIC ]

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(4, new GardenScoutPetrolGoal<>(this, 0.7D, 0.595D));
        goalSelector.addGoal(8, new RandomStrollGoal(this, 0.6D));
        goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 3.0F, 1.0F));
        goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
        targetGoals();
        attackingGoals();
        raidGoals();
    }

    public void targetGoals() {
        targetSelector.addGoal(1, new SeekOutBeacon<>(this));
        targetSelector.addGoal(1, (new HurtByTargetGoal(this, AbstractBrainMuncher.class)).setAlertOthers());
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, AbstractPlant.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, true));
        targetSelector.addGoal(5, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    public void attackingGoals() {
        goalSelector.addGoal(1, new ZombieAttackActionGoal<>(this));
        goalSelector.addGoal(1, new DamageAndDestroyBeacon<>(this));
        goalSelector.addGoal(1, new CombatMovementGoal<>(this, defaultZombie(0)));
    }

    public void raidGoals() {
//        goalSelector.addGoal(1, new ObtainBrainFlagGoal<>(this));
        goalSelector.addGoal(3, new MoveToGardenRaidGoal<>(this));
        goalSelector.addGoal(4, new MoveThroughGardenGoal(this, 1.05F, 1));
        goalSelector.addGoal(5, new ZombieCelebrateGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 27)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.ATTACK_SPEED, 1)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 32)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                ;
    }

    public double getMyRidingOffset() { return -0.45D; }

    public boolean canBeFlagHolder() { return false; }

    protected void patrolSpawn(ServerLevelAccessor level, MobSpawnType type) {
        if (type != MobSpawnType.PATROL && type != MobSpawnType.EVENT && type != MobSpawnType.STRUCTURE && level.getRandom().nextFloat() < 0.06F && this.canBeFlagHolder()) {
            setPatrolLeader(true);
        }
        if (isPatrolLeader()) {
            setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()));
            setDropChance(EquipmentSlot.MAINHAND, 2.0F);
        }
        if (type == MobSpawnType.PATROL) setPatrolling(true);
    }

    public static boolean checkPatrollingZombieSpawnRules(EntityType<? extends PatrollingMonster> pPatrollingMonster, LevelAccessor pLevel, MobSpawnType pSpawnType, BlockPos pPos, RandomSource pRandom) {
        return pLevel.getBrightness(LightLayer.BLOCK, pPos) <= 8 && checkAnyLightMonsterSpawnRules(pPatrollingMonster, pLevel, pSpawnType, pPos, pRandom);
    }

    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return getCurrentRaid() == null && (!isPatrolling() || distanceToClosestPlayer > 16384.0D);
    }
    public float popArmHealth() { return (getMaxHealth() / 3) * 2; }
    public float popHeadHealth() { return getMaxHealth() / 3; }

    public void setAnimEvent(int anim) { entityData.set(ANIM_EVENT, anim); }
    public int getAnimEvent() { return entityData.get(ANIM_EVENT); }

    public void setAnimOverride(boolean override) { entityData.set(ANIM_OVERRIDE, override); }
    public boolean getAnimOverride() { return entityData.get(ANIM_OVERRIDE); }

    @Override public int getRemainingPersistentAngerTime() { return entityData.get(REMAINING_ANGER_TIME); }
    @Override public void setRemainingPersistentAngerTime(int time) { entityData.set(REMAINING_ANGER_TIME, time); }

    @Override public @Nullable UUID getPersistentAngerTarget() { return persistentAngerTarget; }
    @Override public void setPersistentAngerTarget(@Nullable UUID target) { persistentAngerTarget = target; }

    @Override public void startPersistentAngerTimer() { setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(random)); }

    public double getAttackDamage() { return Mth.clamp(getAttributeValue(Attributes.ATTACK_DAMAGE), 0.5, Double.MAX_VALUE); }
    public double getActionSpeed() { return Mth.clamp(getAttributeValue(Attributes.ATTACK_SPEED), 0.5, Double.MAX_VALUE); }
    public double getFollowRange() { return getAttributeValue(Attributes.FOLLOW_RANGE); }

    @Override
    public void tick() {
        super.tick();
        if (isDecaying() && tickCount % 5 == 0) {
            setHealth(getHealth() - 1);
        }
        if (level().isClientSide) animationTick();
        if (level() instanceof ServerLevel serverLevel && isAlive()) {
            GardenRaid raid = getCurrentRaid();
            if (canJoinRaid()) {
                if (raid == null) {
                    if (level().getGameTime() % 20L == 0L) {
                        GardenRaid currentRaid = GRUtil(serverLevel).getGardenRaidAt(blockPosition());
                        if (currentRaid != null && GardenRaidSavedData.canJoinRaid(this, currentRaid)) {
                            currentRaid.getWaveManager().joinRaid(currentRaid, currentRaid.getWaveManager().getWaveCount(), this, null, true);
                        }
                    }
                } else {
                    LivingEntity livingentity = this.getTarget();
                    if (livingentity != null && (livingentity.getType() == EntityType.PLAYER || livingentity.getType() == EntityType.IRON_GOLEM)) {
                        noActionTime = 0;
                    }
                }
            }
        }
    }

    @Override
    public float getHealth() {
        float hp = super.getHealth();
        setArmPop(hp < popArmHealth());
        setHeadPop(hp < popHeadHealth());
        return super.getHealth();
    }

    public void setArmPop(boolean armPop) {
        if (armPop) {
            if (isArmDetached()) {
                setDetachArm(2);
                playSound(FWSounds.LIMBS_POP.get());
            } else if (getDetachArm() != 2) {
                setDetachArm(1);
            }
        } else {
            setDetachArm(0);
        }
    }

    public void setHeadPop(boolean headPop) {
        if (headPop) {
            if (isHeadDetached()) {
                setDetachHead(2);
                playSound(FWSounds.LIMBS_POP.get());
                shouldDecay(true);
            } else if (getDetachHead() != 2) {
                setDetachHead(1);
            }
        } else {
            setDetachHead(0);
            shouldDecay(false);
        }
    }

    @Override public boolean canAttack(@NotNull LivingEntity target) {
        return !isDecaying() && super.canAttack(target);
    }

    @Override public void heal(float amount) { if (!isDecaying()) super.heal(amount); }

    @Override
    public boolean canBeAffected(@NotNull MobEffectInstance instance) {
        return !isDecaying() && super.canBeAffected(instance);
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        entity.invulnerableTime = 0;
        return super.doHurtTarget(entity);
    }

    public void applyRaidBuffs(int pWave, boolean pUnusedFalse) { }

    public boolean canJoinRaid() { return this.canJoinRaid; }
    public void setCanJoinRaid(boolean canJoinRaid) { this.canJoinRaid = canJoinRaid; }

    public boolean canJoinPatrol() { return !this.hasActiveRaid(); }

    public void findPatrolTarget() {
        setPatrolTarget(blockPosition().offset(-500 + this.random.nextInt(1000), 0, -500 + this.random.nextInt(1000)));
        setPatrolling(true);
    }

    public void setCurrentRaid(@Nullable GardenRaid pRaid) { raid = pRaid; }
    @Nullable public GardenRaid getCurrentRaid() { return raid; }

    public boolean hasActiveRaid() { return this.getCurrentRaid() != null && this.getCurrentRaid().isActive(); }

    public void setWave(int pWave) { wave = pWave; }
    public int getWave() { return this.wave; }

    public boolean isCelebrating() { return this.entityData.get(IS_CELEBRATING); }
    public void setCelebrating(boolean celebrating) { this.entityData.set(IS_CELEBRATING, celebrating); }

    public boolean requiresCustomPersistence() { return super.requiresCustomPersistence() || getCurrentRaid() != null; }

    public int getTicksOutsideRaid() { return ticksOutsideRaid; }
    public void setTicksOutsideRaid(int tick) { ticksOutsideRaid = tick; }

    @Override
    protected void actuallyHurt(DamageSource source, float amount) {
        ItemStack headArmor = getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chestArmor = getItemBySlot(EquipmentSlot.CHEST);
        if (!source.is(FWDamageTags.BYPASS_ZOMBIE_ARMOR)) {
            if (!headArmor.isEmpty()) {
                if (headArmor.getItem() instanceof ZombieArmorItem zArmorItem) playSound(zArmorItem.getArmorDamageSound(headArmor));
                int damage = headArmor.getMaxDamage() - headArmor.getDamageValue();
                headArmor.hurtAndBreak((int) amount, this, i -> i.broadcastBreakEvent(EquipmentSlot.HEAD));
                amount -= damage;
            } else if (!chestArmor.isEmpty()) {
                int damage = chestArmor.getMaxDamage() - chestArmor.getDamageValue();
                chestArmor.hurtAndBreak((int) amount, this, i -> i.broadcastBreakEvent(EquipmentSlot.CHEST));
                amount -= damage;
            }
        }
        super.actuallyHurt(source, amount);
    }

    @Override
    protected void dropExperience() {
        if (level() instanceof ServerLevel && raid != null && raid.getBeacon() != null) {
            if ((this.isAlwaysExperienceDropper() || lastHurtByPlayerTime > 0 && shouldDropExperience() && level().getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT))) {
                int reward = ForgeEventFactory.getExperienceDrop(this, lastHurtByPlayer, getExperienceReward());
//                ExperienceOrb.award((ServerLevel) this.level(), this.position(), reward);
                raid.getBeacon().setStoredExp(reward);
            }
        }
        else super.dropExperience();
    }

    @Override public boolean shouldDropExperience() { return super.shouldDropExperience(); }

    public boolean isFlagZombie() { return false; }

    public void equipItems() { }

    public float getEquipmentChance(EquipmentSlot pSlot) { return 0; }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= zombieInfo().deathTicks() && !level().isClientSide() && !isRemoved()) {
            super.tickDeath();
        }
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (level() instanceof ServerLevel) {
            Entity entity = source.getEntity();
            GardenRaid raid = getCurrentRaid();

            if (raid != null) {
                if (isPatrolLeader()) raid.removeLeader(getWave());

                if (entity != null) {
                    if (entity.getType() == EntityType.PLAYER)
                        raid.addHeroOfNeighbourville(entity);
                    else if (entity instanceof AbstractPlant plant) {
                        if (plant.getOwner() instanceof Player owner)
                            raid.addHeroOfNeighbourville(owner);
                        else if (plant.getGardener() instanceof Player gardener)
                            raid.addHeroOfNeighbourville(gardener);
                    }
                }

                if ((this.isAlwaysExperienceDropper() || lastHurtByPlayerTime > 0 && shouldDropExperience() && level().getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT))) {
                    int reward = ForgeEventFactory.getExperienceDrop(this, lastHurtByPlayer, getExperienceReward());
                    raid.getBeacon().setStoredExp(reward);
                }
                raid.removeFromRaid(this, false);
            }
        }
        super.die(source);
    }

    public SoundEvent getCelebrateSound() { return SoundEvents.FIREWORK_ROCKET_BLAST; }

    public void canPickupItem(ItemEntity item) { pickUpItem(item); }

    @Override protected void pickUpItem(@NotNull ItemEntity item) { super.pickUpItem(item); }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 4) {
            if (getAnimOverride()) stopAllActionAnimation();
            actionAnim(getAnimEvent()).start(tickCount);
        }
        super.handleEntityEvent(pId);
    }

    @Override
    public ItemStack getPickedResult(HitResult target) {
        ItemStack result = self().getPickResult();
        if (result == null) {
            GravePacketItem packet = GravePacketItem.fromEntityType(this);
            if (packet != null)
                result = new ItemStack(packet);
            else
                result = ItemStack.EMPTY;
        }
        return result;
    }

    public ZombieInfo zombieInfo() {
        return new ZombieInfo();
    }

    @Override
    protected void updateWalkAnimation(float partialTick) {
        super.updateWalkAnimation(partialTick);
        float f = Math.min(partialTick * 4, 1);
        customWalkAnim.update(f, 0.4F);
    }

    // -------------------------------- [ CLIENT ] -------------------------------- //

    @Override
    protected void playHurtSound(@NotNull DamageSource source) {
        if (getItemBySlot(EquipmentSlot.HEAD).isEmpty())
            super.playHurtSound(source);
    }

    public void animationTick() {
        int i = getAttackState();
        dyingAnim.animateWhen(isDeadOrDying(), tickCount);
        startBiteAttackAnim.animateWhen(i >= 1 && i <= 3, tickCount);
        leftBiteAttackAnim.animateWhen(i == 2, tickCount);
        rightBiteAttackAnim.animateWhen(i == 3, tickCount);
        stopBiteAttackAnim.animateWhen(i == 4, tickCount);
    }

    public void broadcastAnimEvent(int type) { broadcastAnimEvent(type, true); }
    public void broadcastAnimEvent(int type, boolean stopOtherAnim) {
        setAnimEvent(type);
        setAnimOverride(stopOtherAnim);
        level().broadcastEntityEvent(this, (byte) 4);
    }

    public void playSpawnAnim() {
    }

    public AnimationState actionAnim(int i) {
        return switch (i) {
            case 2 -> actionAnim2;
            case 3 -> actionAnim3;
            case 4 -> actionAnim4;
            case 5 -> actionAnim5;
            case 6 -> mouthAnim;
            case 7 -> celebrateAnim;
            case 8 -> dyingAnim;
            case 9 -> startBiteAttackAnim;
            case 10 -> leftBiteAttackAnim;
            case 11 -> rightBiteAttackAnim;
            case 12 -> biteAttackAnim;
            case 13 -> stopBiteAttackAnim;
            default -> actionAnim1;
        };
    }

    public void stopAllActionAnimation() {
        actionAnim1.stop();
        actionAnim2.stop();
        actionAnim3.stop();
        actionAnim4.stop();
        actionAnim5.stop();
    }

    public void groan(int tick) {
        mouthTick = tick;
        playSound(getGroanSound());
        if (!isAct()) broadcastAnimEvent(6, false);
    }

    public void sayBrains(int tick) {
        mouthTick = tick;
        playSound(getBrainsSound());
        if (!isAct()) broadcastAnimEvent(6, false);
    }

    @Override
    public void playAmbientSound() {
        super.playAmbientSound();
        if (random.nextIntBetweenInclusive(1, 2) == 2) sayBrains(1);
        else groan(1);
    }

    public SoundEvent getGroanSound() { return FWSounds.ZOMBIE_GROAN.get(); }
    public SoundEvent getBrainsSound() { return FWSounds.ZOMBIE_BRAINS.get(); }

    // ------ [ ACTION ]

    @Override public ActionConfig actConfig() {
        return new ActionConfig()
                .actionPredicate(((mob, goal) -> isAlive()))
                ;
    }

    @Override public void preAction() { }

    @Override public void performAction(double damage) {
        if (getTarget() != null) {
            broadcastAnimEvent(1, false);
            customHurt(getTarget(), damageSources().mobAttack(this), (float) damage);
        }
    }

    @Override
    public void playAttackSound() {

    }
}
package nokunami.floral_warfare.common.capability.gardenRaidTest;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaidStatus;
import nokunami.floral_warfare.common.gardenOps.PoiSearcher;
import nokunami.floral_warfare.common.gardenOps.raidGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidStatus.*;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

//public class TestGardenRaid {
//    private static final int SECTION_RADIUS_FOR_FINDING_NEW_VILLAGE_CENTER = 2;
//    private static final int ATTEMPT_RAID_FARTHEST = 0;
//    private static final int ATTEMPT_RAID_CLOSE = 1;
//    private static final int ATTEMPT_RAID_INSIDE = 2;
//    private static final int GARDEN_SEARCH_RADIUS = 32;
//    private static final int RAID_TIMEOUT_TICKS = 48000;
//    private static final int NUM_SPAWN_ATTEMPTS = 3;
//    //    private static final String OMINOUS_BANNER_PATTERN_NAME = "block.minecraft.ominous_banner";
//    private static final String RAIDERS_REMAINING = "event.floral_warfare.garden_raid.zombies_remaining";
//    public static final int VILLAGE_RADIUS_BUFFER = 16;
//    private static final int POST_RAID_TICK_LIMIT = 40;
//    private static final int DEFAULT_COOLDOWN_TICKS = 300;
//    public static final int MAX_NO_ACTION_TIME = 2400;
//    public static final int MAX_CELEBRATION_TICKS = 600;
//    private static final int OUTSIDE_RAID_BOUNDS_TIMEOUT = 30;
//    public static final int TICKS_PER_DAY = 24000;
//    public static final int DEFAULT_MAX_BAD_OMEN_LEVEL = 5;
//    private static final int LOW_MOB_THRESHOLD = 2;
//    private static final Component RAID_NAME_COMPONENT = Component.translatable("event.floral_warfare.garden_raid").copy().append(" - ");
//    private static final Component VICTORY_COMPONENT = Component.translatable("event.floral_warfare.garden_raid.victory");
//    private static final Component DEFEAT_COMPONENT = Component.translatable("event.floral_warfare.garden_raid.defeat");
//    private static final Component RAID_BAR_VICTORY_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(VICTORY_COMPONENT);
//    private static final Component RAID_BAR_DEFEAT_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(DEFEAT_COMPONENT);
//    private static final int HERO_OF_THE_VILLAGE_DURATION = 48000;
//    public static final int VALID_RAID_RADIUS_SQR = Mth.square(96);
//    public static final int RAID_REMOVAL_THRESHOLD_SQR = 12544;
//    private final Map<Integer, AbstractBrainMuncher> groupToLeaderMap = Maps.newHashMap();
//    private final Map<Integer, Set<AbstractBrainMuncher>> groupZombieMap = Maps.newHashMap();
//
//    private ServerLevel level;
//    private int id;
//    private boolean started;
//    private boolean active;
//    private long ticksActive;
//    private int ZSignalLevel;
//
//    private int currentWaveCount;
//    private int totalWaveCount;
//    private int nextFlagWave;
//    private int raidPoints;
//    private int raidCooldownTicks;
//    private int postRaidTicks;
//
//    private float totalHealth;
//    private BlockPos center;
//    private int numGroups;
//    private RaidGroup raidGroup;
//    private GardenRaidStatus raidStatus;
//    private final Set<UUID> heroesOfNeighbourville = Sets.newHashSet();
//
//    private final ServerBossEvent bossBar = new ServerBossEvent(RAID_NAME_COMPONENT, BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.PROGRESS);
//    private final RandomSource random = RandomSource.create();
//    private int celebrationTicks;
//    private Optional<BlockPos> waveSpawnPos = Optional.empty();
//
//    public TestGardenRaid(ServerLevel serverLevel) { level = serverLevel; }
//
//    public ServerLevel getLevel() { return level; }
//    public void setLevel(ServerLevel serverLevel) { level = serverLevel; }
//
//    public static TestGardenRaid instance(ServerLevel level) {
//        var cap = level.getCapability(GardenRaidCap.CAP);
//        var opt = cap.resolve();
//        if (cap.isPresent()) {
//            if (opt.isEmpty()) return new TestGardenRaid(level);
//            var raid = opt.get();
//            raid.setLevel(level);
//            return raid;
//        }
//        return new TestGardenRaid(level);
//    }
//
//    // ------ [ STATUS ]
//
//    public boolean getStatus(GardenRaidStatus status) { return raidStatus.equals(status); }
//    public boolean isOver() { return raidStatus.isOver(); }
//
//    public boolean isActive() {
//        return this.active;
//    }
//    public boolean isStarted() { return started; }
//
//    // ------ [ WAVES ]
//
//    public boolean isBetweenWaves() {
//        return hasFirstWaveSpawned() && getTotalZombiesAlive() == 0 && raidCooldownTicks > 0;
//    }
//
//    public boolean hasFirstWaveSpawned() { return currentWaveCount > 0; }
//
//    public float getTotalHealth() { return totalHealth; }
//
//    public int getCurrentWaveCount() { return currentWaveCount; }
//
//    // ------ [ RAID GROUPS & ZOMBIES ]
//
//    public RaidGroup getRaidGroup() { return raidGroup; }
//
//    public Set<AbstractBrainMuncher> getAllZombies() {
//        Set<AbstractBrainMuncher> set = Sets.newHashSet();
//        for(Set<AbstractBrainMuncher> set1 : groupZombieMap.values()) {
//            set.addAll(set1);
//        }
//        return set;
//    }
//
//    private boolean hasMoreWaves() {
//        if (this.hasBonusWave()) return !hasSpawnedBonusWave();
//        else return !isFinalWave();
//    }
//
//    private boolean isFinalWave() { return this.getCurrentWaveCount() == this.numGroups; }
//
//    private boolean hasBonusWave() { return this.ZSignalLevel > 1; }
//
//    private boolean hasSpawnedBonusWave() { return this.getCurrentWaveCount() > this.numGroups; }
//
//    private boolean shouldSpawnBonusGroup() { return isFinalWave() && getTotalZombiesAlive() == 0 && hasBonusWave(); }
//
//    public float getHealthOfLivingRaiders() {
//        float f = 0;
//        for(Set<AbstractBrainMuncher> set : groupZombieMap.values())
//            for(AbstractBrainMuncher raider : set) f += raider.getHealth();
//        return f;
//    }
//
//    public int getTotalZombiesAlive() { return groupZombieMap.values().stream().mapToInt(Set::size).sum(); }
//
//    @Nullable public AbstractBrainMuncher getLeader(int wave) { return groupToLeaderMap.get(wave); }
//
//    public int getNumGroups(Difficulty pDifficulty) {
//        // TODO: make this connect to the zen beacon system.
//        return switch (pDifficulty) {
//            case EASY -> 10;
//            case NORMAL -> 20;
//            case HARD -> 30;
//            default -> 0;
//        };
//    }
//
//    public float getEnchantOdds() {
//        int i = this.getZSignalLevel();
//        if (i == 2) {
//            return 0.1F;
//        } else if (i == 3) {
//            return 0.25F;
//        } else if (i == 4) {
//            return 0.5F;
//        } else {
//            return i == 5 ? 0.75F : 0.0F;
//        }
//    }
//
//    // ------ [ PLAYERS ]
//
//    private Predicate<ServerPlayer> validPlayer() {
////        return (player) -> player.isAlive() && ((FWServerLevelAccessor) level).FW$isGardenInvaded(player.blockPosition());
//        return (player) -> player.isAlive() && GRUtil(level).isGardenInvaded(player.blockPosition());
//    }
//
//    private void updatePlayers() {
//        List<ServerPlayer> list = level.getPlayers(validPlayer());
//        Set<ServerPlayer> set = Sets.newHashSet(bossBar.getPlayers());
//
//        for(ServerPlayer currentPlayers : list) if (!set.contains(currentPlayers)) bossBar.addPlayer(currentPlayers);
//        for(ServerPlayer cachedPlayers : set) if (!list.contains(cachedPlayers)) bossBar.removePlayer(cachedPlayers);
//    }
//
//    // ------ [ Z-SIGNAL ]
//
//    public int getMaxZSignalLevel() { return 5; }
//
//    public int getZSignalLevel() { return ZSignalLevel; }
//    public void setZSignalLevel(int pBadOmenLevel) { ZSignalLevel = pBadOmenLevel; }
//
//    public void strengthenZSignal(Player player) {
//        if (player.hasEffect(FWEffects.Z_SIGNAL.get())) {
//            ZSignalLevel += player.getEffect(FWEffects.Z_SIGNAL.get()).getAmplifier() + 1;
//            ZSignalLevel = Mth.clamp(ZSignalLevel, 0, getMaxZSignalLevel());
//        }
//        player.removeEffect(FWEffects.Z_SIGNAL.get());
//    }
//
//    // ------ [ FUNCTIONS ]
//
//    public void stop() {
//        active = false;
//        bossBar.removeAllPlayers();
//        raidStatus = STOPPED;
//    }
//
//    private void updateRaiders() {
//        Iterator<Set<AbstractBrainMuncher>> iterator = groupZombieMap.values().iterator();
//        Set<AbstractBrainMuncher> set = Sets.newHashSet();
//
//        while(iterator.hasNext()) {
//            Set<AbstractBrainMuncher> set1 = iterator.next();
//
//            for(AbstractBrainMuncher raider : set1) {
//                BlockPos blockpos = raider.blockPosition();
//                if (!raider.isRemoved() && raider.level().dimension() == level.dimension() && !(this.center.distSqr(blockpos) >= RAID_REMOVAL_THRESHOLD_SQR)) {
//                    if (raider.tickCount > 600) {
//                        if (this.level.getEntity(raider.getUUID()) == null) {
//                            set.add(raider);
//                        }
//
//                        if (!this.level.isVillage(blockpos) && raider.getNoActionTime() > 2400) {
//                            raider.setTicksOutsideRaid(raider.getTicksOutsideRaid() + 1);
//                        }
//
//                        if (raider.getTicksOutsideRaid() >= 30) {
//                            set.add(raider);
//                        }
//                    }
//                } else {
//                    set.add(raider);
//                }
//            }
//        }
//
//        for(AbstractBrainMuncher raider1 : set) {
//            this.removeFromRaid(raider1, true);
//        }
//
//    }
//
//    private void playSound(BlockPos pPos) {
//        float f = 13.0F;
//        int i = 64;
//        Collection<ServerPlayer> collection = this.bossBar.getPlayers();
//        long j = this.random.nextLong();
//
//        for(ServerPlayer serverplayer : this.level.players()) {
//            Vec3 vec3 = serverplayer.position();
//            Vec3 vec31 = Vec3.atCenterOf(pPos);
//            double d0 = Math.sqrt((vec31.x - vec3.x) * (vec31.x - vec3.x) + (vec31.z - vec3.z) * (vec31.z - vec3.z));
//            double d1 = vec3.x + 13.0D / d0 * (vec31.x - vec3.x);
//            double d2 = vec3.z + 13.0D / d0 * (vec31.z - vec3.z);
//            if (d0 <= 64.0D || collection.contains(serverplayer)) {
//                serverplayer.connection.send(new ClientboundSoundPacket(FWSounds.RAID_SIREN.getHolder().get(), SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 80.0F, 1.0F, j));
////                serverplayer.connection.send(new ClientboundSoundPacket(SoundEvents.RAID_HORN, SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 64.0F, 1.0F, j));
//            }
//        }
//
//    }
//
//    private void spawnGroup(BlockPos pos) {
//        boolean flag = false;
//        int i = this.currentWaveCount + 1;
//        this.totalHealth = 0.0F;
//        DifficultyInstance difficultyinstance = level.getCurrentDifficultyAt(pos);
//        boolean flag1 = this.shouldSpawnBonusGroup();
//
////        for(GardenRaid.RaiderType raid$raidertype : GardenRaid.RaiderType.VALUES) {
////            int j = getDefaultNumSpawns(raid$raidertype, i, flag1) + getPotentialBonusSpawns(raid$raidertype, random, i, difficultyinstance, flag1);
////
////            for(int l = 0; l < j; ++l) {
////                AbstractBrainMuncher raider = raid$raidertype.entityType.create(level);
////                if (raider == null) {
////                    break;
////                }
////
////                if (!flag && raider.canBeFlagHolder()) {
////                    raider.setPatrolLeader(true);
////                    setLeader(i, raider);
////                    flag = true;
////                }
////
////                this.joinRaid(i, raider, pos, false);
//////                if (raid$raidertype.entityType == EntityType.RAVAGER) {
//////                    AbstractBrainMuncher raider1 = null;
//////                    if (i == this.getNumGroups(Difficulty.NORMAL)) {
//////                        raider1 = EntityType.PILLAGER.create(this.level);
//////                    } else if (i >= this.getNumGroups(Difficulty.HARD)) {
//////                        if (k == 0) {
//////                            raider1 = EntityType.EVOKER.create(this.level);
//////                        } else {
//////                            raider1 = EntityType.VINDICATOR.create(this.level);
//////                        }
//////                    }
//////
//////                    ++k;
//////                    if (raider1 != null) {
//////                        this.joinRaid(i, raider1, pos, false);
//////                        raider1.moveTo(pos, 0.0F, 0.0F);
//////                        raider1.startRiding(raider);
//////                    }
//////                }
////            }
////        }
//        for (AbstractRaiderInstance group : raidGroup.getEntries()) {
//            int j = 5;
//
//            for(int l = 0; l < j; ++l) {
//                AbstractBrainMuncher raider = group.getEntity().create(level);
//                group.joinRaid(this, i, raider, pos, false);
//            }
//        }
//
//        waveSpawnPos = Optional.empty();
//        ++currentWaveCount;
//        updateEventBar();
//        setDirty();
//    }
//
//    public void joinRaid(int pWave, AbstractBrainMuncher zombie, @Nullable BlockPos pos, boolean isRecruited) {
//        boolean flag = this.addWaveMob(pWave, zombie);
//        if (flag) {
//            zombie.setCurrentTestRaid(this);
//            zombie.setWave(pWave);
//            zombie.setCanJoinRaid(true);
//            zombie.setTicksOutsideRaid(0);
//            if (!isRecruited && pos != null) {
//                zombie.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
//                zombie.finalizeSpawn(level, this.level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
//                zombie.applyRaidBuffs(pWave, false);
//                zombie.setOnGround(true);
//                level.addFreshEntityWithPassengers(zombie);
//            }
//        }
//    }
//
//    public void updateEventBar() {
//        this.bossBar.setProgress(Mth.clamp(this.getHealthOfLivingRaiders() / this.totalHealth, 0.0F, 1.0F));
//    }
//
//    private boolean shouldSpawnGroup() {
//        return this.raidCooldownTicks == 0 && (this.currentWaveCount < this.numGroups || this.shouldSpawnBonusGroup()) && this.getTotalZombiesAlive() == 0;
//    }
//
//    public void removeFromRaid(AbstractBrainMuncher zombie, boolean pWanderedOutOfRaid) {
//        Set<AbstractBrainMuncher> set = groupZombieMap.get(zombie.getWave());
//        if (set != null) {
//            boolean flag = set.remove(zombie);
//            if (flag) {
//                if (pWanderedOutOfRaid) totalHealth -= zombie.getHealth();
//
//                zombie.setCurrentTestRaid(null);
//                updateEventBar();
//                setDirty();
//            }
//        }
//    }
//
////    private void setDirty() { ((FWServerLevelAccessor) level).FW$getGardenRaids().setDirty(); }
//    private void setDirty() { GRUtil(level).get().setDirty(); }
//
//    public static ItemStack getLeaderBannerInstance() { return new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()); }
//
//    @Nullable
//    private BlockPos findRandomSpawnPos(int pOffsetMultiplier, int pMaxTry) {
//        int i = pOffsetMultiplier == 0 ? 2 : 2 - pOffsetMultiplier;
//        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
//
//        for(int i1 = 0; i1 < pMaxTry; ++i1) {
//            float f = level.random.nextFloat() * ((float)Math.PI * 2F);
//            int j = center.getX() + Mth.floor(Mth.cos(f) * GARDEN_SEARCH_RADIUS * (float)i) + level.random.nextInt(5);
//            int l = center.getZ() + Mth.floor(Mth.sin(f) * GARDEN_SEARCH_RADIUS * (float)i) + level.random.nextInt(5);
//            int k = level.getHeight(Heightmap.Types.WORLD_SURFACE, j, l);
//            blockpos$mutableblockpos.set(j, k, l);
//            if (!level.isVillage(blockpos$mutableblockpos) || pOffsetMultiplier >= 2) {
//                int j1 = 10;
//                if (level.hasChunksAt(blockpos$mutableblockpos.getX() - j1,
//                        blockpos$mutableblockpos.getZ() - j1,
//                        blockpos$mutableblockpos.getX() + j1,
//                        blockpos$mutableblockpos.getZ() + j1)
//                        && level.isPositionEntityTicking(blockpos$mutableblockpos)
//                        && (NaturalSpawner.isSpawnPositionOk(SpawnPlacements.Type.ON_GROUND, level, blockpos$mutableblockpos, EntityType.RAVAGER)
//                        || level.getBlockState(blockpos$mutableblockpos.below()).is(Blocks.SNOW)
//                        && level.getBlockState(blockpos$mutableblockpos).isAir())) {
//                    return blockpos$mutableblockpos;
//                }
//            }
//        }
//        return null;
//    }
//
//    public boolean addWaveMob(int wave, AbstractBrainMuncher raider) { return this.addWaveMob(wave, raider, true); }
//
//    public boolean addWaveMob(int pWave, AbstractBrainMuncher pRaider, boolean isRecruited) {
//        groupZombieMap.computeIfAbsent(pWave, i -> Sets.newHashSet());
//        Set<AbstractBrainMuncher> set = groupZombieMap.get(pWave);
//        AbstractBrainMuncher raider = null;
//
//        for(AbstractBrainMuncher zombieInMap : set) {
//            if (zombieInMap.getUUID().equals(pRaider.getUUID())) {
//                raider = zombieInMap;
//                break;
//            }
//        }
//
//        if (raider != null) {
//            set.remove(raider);
//            set.add(pRaider);
//        }
//
//        set.add(pRaider);
//        if (isRecruited) totalHealth += pRaider.getHealth();
//
//        updateEventBar();
//        setDirty();
//        return true;
//    }
//
//    public void setLeader(int wave, AbstractBrainMuncher zombie) {
//        groupToLeaderMap.put(wave, zombie);
////        zombie.setItemSlot(EquipmentSlot.HEAD, getLeaderBannerInstance());
////        zombie.setDropChance(EquipmentSlot.HEAD, 2.0F);
////        zombie.setItemSlot(EquipmentSlot.HEAD, new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()));
//        zombie.setDropChance(EquipmentSlot.MAINHAND, 2.0F);
//    }
//
//    public void removeLeader(int pWave) {
//        groupToLeaderMap.remove(pWave);
//    }
//
//    public void setZombieEquipment(int wave, AbstractBrainMuncher zombie) {
//
//    }
//
//    public void addHeroOfNeighbourville(Entity pPlayer) { heroesOfNeighbourville.add(pPlayer.getUUID()); }
//
//    // ------ [ LOGIC ]
//
//    public void tick() {
//        if (!getStatus(STOPPED)) {
//            if (raidStatus == ONGOING) {
//                boolean flag = active;
//                active = level.hasChunkAt(center);
//                if (level.getDifficulty() == Difficulty.PEACEFUL) {
//                    stop();
//                    return;
//                }
//
//                if (flag != active) bossBar.setVisible(active);
//
//                if (!active) return;
//
////                if (!((FWServerLevelAccessor) level).FW$isGarden(center)) moveRaidCenterToNearbyGardenSection();
//                if (!isGarden(center)) moveRaidCenterToNearbyGardenSection();
//
////                if (!((FWServerLevelAccessor) level).FW$isGarden(center)) {
//                if (!isGarden(center)) {
//                    if (currentWaveCount > 0) raidStatus = LOSS;
//                    else stop();
//                }
//
//                ++ticksActive;
//                if (ticksActive >= RAID_TIMEOUT_TICKS) {
//                    stop();
//                    return;
//                }
//
//                int i = getTotalZombiesAlive();
//                if (i == 0 && hasMoreWaves()) {
//                    if (raidCooldownTicks <= 0) {
//                        if (raidCooldownTicks == 0 && currentWaveCount > 0) {
//                            raidCooldownTicks = DEFAULT_COOLDOWN_TICKS;
//                            bossBar.setName(RAID_NAME_COMPONENT);
//                            return;
//                        }
//                    } else {
//                        boolean flag1 = waveSpawnPos.isPresent();
//                        boolean flag2 = !flag1 && raidCooldownTicks % 5 == 0;
//                        if (flag1 && !level.isPositionEntityTicking(waveSpawnPos.get())) {
//                            flag2 = true;
//                        }
//
//                        if (flag2) {
//                            int j = 0;
//                            if (raidCooldownTicks < 100) {
//                                j = 1;
//                            } else if (raidCooldownTicks < POST_RAID_TICK_LIMIT) {
//                                j = 2;
//                            }
//
//                            waveSpawnPos = getValidSpawnPos(j);
//                        }
//
//                        if (raidCooldownTicks == DEFAULT_COOLDOWN_TICKS || raidCooldownTicks % 20 == 0) {
//                            updatePlayers();
//                        }
//
//                        --raidCooldownTicks;
//                        bossBar.setProgress(Mth.clamp((float)(DEFAULT_COOLDOWN_TICKS - raidCooldownTicks) / DEFAULT_COOLDOWN_TICKS, 0.0F, 1.0F));
//                    }
//                }
//
//                if (ticksActive % 20L == 0L) {
//                    updatePlayers();
//                    updateRaiders();
//                    if (i > 0) {
//                        if (i <= 2) {
//                            bossBar.setName(RAID_NAME_COMPONENT.copy().append(" - ").append(Component.translatable(RAIDERS_REMAINING, i)));
//                        } else {
//                            bossBar.setName(RAID_NAME_COMPONENT);
//                        }
//                    } else {
//                        bossBar.setName(RAID_NAME_COMPONENT);
//                    }
//                }
//
//                boolean flag3 = false;
//                int k = 0;
//
//                while(shouldSpawnGroup()) {
//                    BlockPos blockpos = waveSpawnPos.isPresent() ? waveSpawnPos.get() : findRandomSpawnPos(k, 20);
//                    if (blockpos != null) {
//                        started = true;
//                        spawnGroup(blockpos);
//                        if (!flag3) {
//                            playSound(blockpos);
//                            flag3 = true;
//                        }
//                    } else {
//                        ++k;
//                    }
//
//                    if (k > NUM_SPAWN_ATTEMPTS) {
//                        stop();
//                        break;
//                    }
//                }
//
//                if (isStarted() && !hasMoreWaves() && i == 0) {
//                    if (postRaidTicks < 40) {
//                        ++postRaidTicks;
//                    } else {
//                        raidStatus = VICTORY;
//
//                        for(UUID uuid : heroesOfNeighbourville) {
//                            Entity entity = level.getEntity(uuid);
//                            if (entity instanceof LivingEntity livingentity && !entity.isSpectator()) {
//                                livingentity.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, HERO_OF_THE_VILLAGE_DURATION, ZSignalLevel - 1, false, false, true));
//                                if (livingentity instanceof ServerPlayer serverplayer) {
//                                    serverplayer.awardStat(Stats.RAID_WIN);
//                                    CriteriaTriggers.RAID_WIN.trigger(serverplayer);
//                                }
//                            }
//                        }
//                    }
//                }
//
//                setDirty();
//            } else if (isOver()) {
//                ++celebrationTicks;
//                if (celebrationTicks >= 600) {
//                    stop();
//                    return;
//                }
//
//                if (celebrationTicks % 20 == 0) {
//                    updatePlayers();
//                    bossBar.setVisible(true);
//                    if (getStatus(VICTORY)) {
//                        bossBar.setProgress(0.0F);
//                        bossBar.setName(RAID_BAR_VICTORY_COMPONENT);
//                    } else {
//                        bossBar.setName(RAID_BAR_DEFEAT_COMPONENT);
//                    }
//                }
//            }
//
//        }
//    }
//
//    private void moveRaidCenterToNearbyGardenSection() {
//        Stream<SectionPos> stream = SectionPos.cube(SectionPos.of(center), 2);
////        stream.filter(((FWServerLevelAccessor) level)::FW$isGarden).map(SectionPos::center).min(Comparator.comparingDouble(
////                (pos) -> pos.distSqr(this.center))).ifPresent(this::setCenter);
//        stream.filter(this::isGarden).map(SectionPos::center).min(Comparator.comparingDouble(
//                (pos) -> pos.distSqr(center))).ifPresent(this::setCenter);
//    }
//
//    private Optional<BlockPos> getValidSpawnPos(int pOffsetMultiplier) {
//        for(int i = 0; i < 3; ++i) {
//            BlockPos blockpos = this.findRandomSpawnPos(pOffsetMultiplier, 1);
//            if (blockpos != null) {
//                return Optional.of(blockpos);
//            }
//        }
//
//        return Optional.empty();
//    }
//
//    public BlockPos getCenter() { return this.center; }
//    private void setCenter(BlockPos pos) { center = pos; }
//
//    public int getId() { return this.id; }
//
//    // ------ [ GARDEN FINDER ]
//
//    public boolean isGarden(BlockPos pos) { return isCloseToGarden(pos, 1); }
//    public boolean isGarden(SectionPos pos) { return isGarden(pos.center()); }
//
//    public boolean isCloseToGarden(BlockPos pos, int sections) {
//        if (sections > 6) {
//            return false;
//        } else {
//            return sectionsToGarden(SectionPos.of(pos)) <= sections;
//        }
//    }
//
//    public int sectionsToGarden(SectionPos pos) {
//        return PoiSearcher.getSectionDistance(getLevel(), p -> p.is(FWPoiTags.GARDEN_POI), pos);
//    }
//
//    @Nullable
//    public TestGardenRaid getNearbyRaid(BlockPos pPos, int pDistance) {
//        TestGardenRaid raid = null;
//        double d0 = pDistance;
//
////        for(TestGardenRaid raid1 : gardenRaidMap.values()) {
////            double d1 = raid1.getCenter().distSqr(pPos);
////            if (raid1.isActive() && d1 < d0) {
////                raid = raid1;
////                d0 = d1;
////            }
////        }
//
//        return raid;
//    }
//
//    // ------ [ SAVE & LOAD ]
//
//    public void save(CompoundTag tag) {
//        tag.putInt("Id", id);
//        tag.putBoolean("Started", started);
//        tag.putBoolean("Active", active);
//        tag.putLong("TicksActive", ticksActive);
//        tag.putInt("ZSignalLevel", ZSignalLevel);
//        tag.putInt("CurrentWaveCount", currentWaveCount);
//        tag.putInt("PreRaidTicks", raidCooldownTicks);
//        tag.putInt("PostRaidTicks", postRaidTicks);
//        tag.putFloat("TotalHealth", totalHealth);
//        tag.putInt("NumGroups", numGroups);
//        tag.putString("RaidGroupId", raidGroup.getOrCreateDescriptionId());
//        tag.putString("Status", raidStatus.getName());
//        tag.putInt("CX", center.getX());
//        tag.putInt("CY", center.getY());
//        tag.putInt("CZ", center.getZ());
//        ListTag listtag = new ListTag();
//        for(UUID uuid : heroesOfNeighbourville) listtag.add(NbtUtils.createUUID(uuid));
//        tag.put("HeroesOfNeighbourville", listtag);
//    }
//
//    public void load(CompoundTag tag) {
//        id = tag.getInt("Id");
//        started = tag.getBoolean("Started");
//        active = tag.getBoolean("Active");
//        ticksActive = tag.getLong("TicksActive");
//        ZSignalLevel = tag.getInt("ZSignalLevel");
//        currentWaveCount = tag.getInt("CurrentWaveCount");
//        totalWaveCount = tag.getInt("TotalWaveCount");
//        nextFlagWave = tag.getInt("FlagWave");
//        raidCooldownTicks = tag.getInt("PreRaidTicks");
//        postRaidTicks = tag.getInt("PostRaidTicks");
//        totalHealth = tag.getFloat("TotalHealth");
//        center = new BlockPos(tag.getInt("CX"), tag.getInt("CY"), tag.getInt("CZ"));
//        numGroups = tag.getInt("NumGroups");
//        raidGroup = RaidGroup.getGroupById(tag.getString("RaidGroupId"));
//        raidStatus = GardenRaidStatus.getByName(tag.getString("Status"));
//        if (tag.contains("HeroesOfNeighbourville", 9)) {
//            ListTag listtag = tag.getList("HeroesOfNeighbourville", 11);
//            for (Tag value : listtag) heroesOfNeighbourville.add(NbtUtils.loadUUID(value));
//        }
//    }
//}

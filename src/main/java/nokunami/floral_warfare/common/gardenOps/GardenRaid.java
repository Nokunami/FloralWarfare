package nokunami.floral_warfare.common.gardenOps;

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
import net.minecraft.world.entity.monster.PatrollingMonster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.IExtensibleEnum;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.raidGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidStatus.*;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

public class GardenRaid {
    private static final int SECTION_RADIUS_FOR_FINDING_NEW_VILLAGE_CENTER = 2;
    private static final int ATTEMPT_RAID_FARTHEST = 0;
    private static final int ATTEMPT_RAID_CLOSE = 1;
    private static final int ATTEMPT_RAID_INSIDE = 2;
    private static final int GARDEN_SEARCH_RADIUS = 32;
    private static final int RAID_TIMEOUT_TICKS = 48000;
    private static final int NUM_SPAWN_ATTEMPTS = 3;
//    private static final String OMINOUS_BANNER_PATTERN_NAME = "block.minecraft.ominous_banner";
    private static final String RAIDERS_REMAINING = "event.floral_warfare.garden_raid.zombies_remaining";
    public static final int VILLAGE_RADIUS_BUFFER = 16;
    private static final int POST_RAID_TICK_LIMIT = 40;
    private static final int DEFAULT_COOLDOWN_TICKS = 300;
    public static final int MAX_NO_ACTION_TIME = 2400;
    public static final int MAX_CELEBRATION_TICKS = 600;
    private static final int OUTSIDE_RAID_BOUNDS_TIMEOUT = 30;
    public static final int TICKS_PER_DAY = 24000;
    public static final int DEFAULT_MAX_BAD_OMEN_LEVEL = 5;
    private static final int LOW_MOB_THRESHOLD = 2;
    private static final Component RAID_NAME_COMPONENT = Component.translatable("event.floral_warfare.garden_raid").copy().append(" - ");
    private static final Component VICTORY_COMPONENT = Component.translatable("event.floral_warfare.garden_raid.victory");
    private static final Component DEFEAT_COMPONENT = Component.translatable("event.floral_warfare.garden_raid.defeat");
    private static final Component RAID_BAR_VICTORY_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(VICTORY_COMPONENT);
    private static final Component RAID_BAR_DEFEAT_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(DEFEAT_COMPONENT);
    private static final int HERO_OF_THE_VILLAGE_DURATION = 48000;
    public static final int VALID_RAID_RADIUS_SQR = Mth.square(96);
    public static final int RAID_REMOVAL_THRESHOLD_SQR = 12544;
    private final Map<Integer, AbstractBrainMuncher> groupToLeaderMap = Maps.newHashMap();
    private final Map<Integer, Set<AbstractBrainMuncher>> groupZombieMap = Maps.newHashMap();

    private final ServerLevel level;
    private final int id;
    private boolean started;
    private boolean active;
    private long ticksActive;
    private int ZSignalLevel;

    private RaidWaveManagement waveManagement = new RaidWaveManagement(DEFAULT_COOLDOWN_TICKS);

    private float totalHealth;
    private BlockPos center;
    private final int numGroups;
    private RaidGroup raidGroup;
    private GardenRaidStatus raidStatus;
    private final Set<UUID> heroes = Sets.newHashSet();

    private final ServerBossEvent bossBar = new ServerBossEvent(RAID_NAME_COMPONENT, BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.PROGRESS);
    private final RandomSource random = RandomSource.create();
    private int celebrationTicks;
    private Optional<BlockPos> waveSpawnPos = Optional.empty();

    public GardenRaid(int raidId, ServerLevel serverLevel, BlockPos pos, RaidGroup group) {
        id = raidId;
        level = serverLevel;
        active = true;
//        raidCooldownTicks = DEFAULT_COOLDOWN_TICKS;

        bossBar.setProgress(0.0F);
        center = pos;
        numGroups = getNumGroups(serverLevel.getDifficulty());
        raidGroup = group;
        raidStatus = ONGOING;
    }

    public GardenRaid(ServerLevel serverLevel, CompoundTag tag) {
        level = serverLevel;
        id = tag.getInt("Id");
        started = tag.getBoolean("Started");
        active = tag.getBoolean("Active");
        ticksActive = tag.getLong("TicksActive");
        ZSignalLevel = tag.getInt("ZSignalLevel");

//        currentWaveCount = tag.getInt("CurrentWaveCount");
//        totalWaveCount = tag.getInt("TotalWaveCount");
//        nextFlagWave = tag.getInt("FlagWave");
//        raidCooldownTicks = tag.getInt("PreRaidTicks");
//        postRaidTicks = tag.getInt("PostRaidTicks");

//        waveManagement = new RaidWaveManagement(tag);
        waveManagement.set(tag);

        totalHealth = tag.getFloat("TotalHealth");
        center = new BlockPos(tag.getInt("CX"), tag.getInt("CY"), tag.getInt("CZ"));
        numGroups = tag.getInt("NumGroups");
        raidGroup = RaidGroup.getGroupById(tag.getString("RaidGroupId"));
        raidStatus = GardenRaidStatus.getByName(tag.getString("Status"));
        if (tag.contains("HeroesOfNeighbourville", 9)) {
            ListTag listtag = tag.getList("HeroesOfNeighbourville", 11);
            for (Tag value : listtag) heroes.add(NbtUtils.loadUUID(value));
        }
    }

    public CompoundTag save(CompoundTag tag) {
        tag.putInt("Id", id);
        tag.putBoolean("Started", started);
        tag.putBoolean("Active", active);
        tag.putLong("TicksActive", ticksActive);
        tag.putInt("ZSignalLevel", ZSignalLevel);

//        tag.putInt("CurrentWaveCount", currentWaveCount);
//        tag.putInt("TotalWaveCount", totalWaveCount);
//        tag.putInt("FlagWave", nextFlagWave);
//        tag.putInt("PreRaidTicks", raidCooldownTicks);
//        tag.putInt("PostRaidTicks", postRaidTicks);

        waveManagement.save(tag);

        tag.putFloat("TotalHealth", totalHealth);
        tag.putInt("NumGroups", numGroups);
        tag.putString("RaidGroupId", raidGroup.getOrCreateDescriptionId());
        tag.putString("Status", raidStatus.getName());
        tag.putInt("CX", center.getX());
        tag.putInt("CY", center.getY());
        tag.putInt("CZ", center.getZ());
        ListTag listtag = new ListTag();
        for(UUID uuid : heroes) listtag.add(NbtUtils.createUUID(uuid));

        tag.put("HeroesOfNeighbourville", listtag);
        return tag;
    }

    // ------ [ GETTERS ]

    public RaidWaveManagement getWaveManagement() { return waveManagement; }

    // ------ [ STATUS ]

    public boolean isOver() { return getStatus(VICTORY) || getStatus(LOSS); }

    public boolean getStatus(GardenRaidStatus status) { return raidStatus.equals(status); }

    public float getTotalHealth() {
        return totalHealth;
    }

    public Set<AbstractBrainMuncher> getAllZombies() {
        Set<AbstractBrainMuncher> set = Sets.newHashSet();
        for(Set<AbstractBrainMuncher> set1 : groupZombieMap.values()) {
            set.addAll(set1);
        }
        return set;
    }

    public Level getLevel() { return level; }
    public RaidGroup getRaidGroup() { return raidGroup; }
    public boolean isStarted() { return started; }

    private Predicate<ServerPlayer> validPlayer() {
        return player -> {
            BlockPos blockpos = player.blockPosition();
//            return player.isAlive() && ((FWServerLevelAccessor) level).FW$isGardenInvaded(blockpos);
//            return player.isAlive() && ((FWServerLevelAccessor) level).FW$getGardenRaidAt(blockpos) == this;
            return player.isAlive() && GRUtil(level).getGardenRaidAt(blockpos) == this;
        };
    }

    private void updatePlayers() {
        Set<ServerPlayer> set = Sets.newHashSet(bossBar.getPlayers());
        List<ServerPlayer> list = level.getPlayers(validPlayer());

        for(ServerPlayer serverplayer : list) if (!set.contains(serverplayer)) bossBar.addPlayer(serverplayer);
        for(ServerPlayer serverplayer1 : set) if (!list.contains(serverplayer1)) bossBar.removePlayer(serverplayer1);
    }

    //---------- [ Z-Signal ]

    public int getMaxZSignalLevel() { return 5; }
    public int getZSignalLevel() { return ZSignalLevel; }
    public void setZSignalLevel(int pBadOmenLevel) { ZSignalLevel = pBadOmenLevel; }

    public void strengthenZSignal(Player player) {
        if (player.hasEffect(FWEffects.Z_SIGNAL.get())) {
            ZSignalLevel += player.getEffect(FWEffects.Z_SIGNAL.get()).getAmplifier() + 1;
            ZSignalLevel = Mth.clamp(ZSignalLevel, 0, getMaxZSignalLevel());
        }
        player.removeEffect(FWEffects.Z_SIGNAL.get());
    }

    public void stop() {
        active = false;
        bossBar.removeAllPlayers();
        raidStatus = STOPPED;
    }

    public void tick() {
        var raid = GRUtil(level);
        if (!getStatus(STOPPED)) {
            if (raidStatus == ONGOING) {
                boolean flag = active;
                active = level.hasChunkAt(center);
                if (level.getDifficulty() == Difficulty.PEACEFUL) {
                    stop();
                    return;
                }

                if (flag != active) bossBar.setVisible(active);

                if (!active) return;

//                if (!((FWServerLevelAccessor) level).FW$isGarden(center)) moveRaidCenterToNearbyGardenSection();
                if (!raid.isGarden(center)) moveRaidCenterToNearbyGardenSection();

//                if (!((FWServerLevelAccessor) level).FW$isGarden(center)) {
                if (!raid.isGarden(center)) {
//                    if (currentWaveCount > 0) raidStatus = LOSS;
                    if (waveManagement.getCurrentWaveCount() > 0) raidStatus = LOSS;
                    else stop();
                }

                ++ticksActive;
                if (ticksActive >= RAID_TIMEOUT_TICKS) {
                    stop();
                    return;
                }

                int i = getTotalZombiesAlive();
//                if (i == 0 && hasMoreWaves()) {
                if (i == 0 && waveManagement.hasMoreWaves(numGroups, getZSignalLevel())) {
//                    if (raidCooldownTicks <= 0) {
                    if (waveManagement.getRaidCooldown() <= 0) {
//                        if (raidCooldownTicks == 0 && currentWaveCount > 0) {
                        if (waveManagement.getRaidCooldown() == 0 && waveManagement.getCurrentWaveCount() > 0) {
//                            raidCooldownTicks = DEFAULT_COOLDOWN_TICKS;
                            waveManagement.setRaidCooldown(DEFAULT_COOLDOWN_TICKS);
                            bossBar.setName(RAID_NAME_COMPONENT);
                            return;
                        }
                    } else {
                        boolean flag1 = waveSpawnPos.isPresent();
//                        boolean flag2 = !flag1 && raidCooldownTicks % 5 == 0;
                        boolean flag2 = !flag1 && waveManagement.getRaidCooldown() % 5 == 0;
                        if (flag1 && !level.isPositionEntityTicking(waveSpawnPos.get())) {
                            flag2 = true;
                        }

                        if (flag2) {
                            int j = 0;
//                            if (raidCooldownTicks < 100) {
                            if (waveManagement.getRaidCooldown() < 100) {
                                j = 1;
//                            } else if (raidCooldownTicks < POST_RAID_TICK_LIMIT) {
                            } else if (waveManagement.getRaidCooldown() < POST_RAID_TICK_LIMIT) {
                                j = 2;
                            }

                            waveSpawnPos = getValidSpawnPos(j);
                        }

//                        if (raidCooldownTicks == DEFAULT_COOLDOWN_TICKS || raidCooldownTicks % 20 == 0) {
                        if (waveManagement.getRaidCooldown() == DEFAULT_COOLDOWN_TICKS || waveManagement.getRaidCooldown() % 20 == 0) {
                            updatePlayers();
                        }

//                        --raidCooldownTicks;
                        waveManagement.incrementRaidCooldown(-1);
//                        bossBar.setProgress(Mth.clamp((float)(DEFAULT_COOLDOWN_TICKS - raidCooldownTicks) / DEFAULT_COOLDOWN_TICKS, 0.0F, 1.0F));
                        bossBar.setProgress(Mth.clamp((float)(DEFAULT_COOLDOWN_TICKS - waveManagement.getRaidCooldown()) / DEFAULT_COOLDOWN_TICKS, 0.0F, 1.0F));
                    }
                }

                if (ticksActive % 20L == 0L) {
                    updatePlayers();
                    updateRaiders();
                    if (i > 0) {
                        if (i <= 2) {
                            bossBar.setName(RAID_NAME_COMPONENT.copy().append(" - ").append(Component.translatable(RAIDERS_REMAINING, i)));
                        } else {
                            bossBar.setName(RAID_NAME_COMPONENT);
                        }
                    } else {
                        bossBar.setName(RAID_NAME_COMPONENT);
                    }
                }

                boolean flag3 = false;
                int k = 0;

                while(shouldSpawnGroup()) {
                    BlockPos blockpos = waveSpawnPos.isPresent() ? waveSpawnPos.get() : findRandomSpawnPos(k, 20);
                    if (blockpos != null) {
                        started = true;
                        spawnGroup(blockpos);
                        if (!flag3) {
                            playSound(blockpos);
                            flag3 = true;
                        }
                    } else {
                        ++k;
                    }

                    if (k > NUM_SPAWN_ATTEMPTS) {
                        stop();
                        break;
                    }
                }

//                if (isStarted() && !hasMoreWaves() && i == 0) {
                if (isStarted() && !waveManagement.hasMoreWaves(numGroups, getZSignalLevel()) && i == 0) {
                    if (waveManagement.getPostRaidTicks() < 40) {
//                        ++postRaidTicks;
                        waveManagement.incrementPostRaidTicks(1);
                    } else {
                        raidStatus = VICTORY;

                        for(UUID uuid : heroes) {
                            Entity entity = level.getEntity(uuid);
                            if (entity instanceof LivingEntity livingentity && !entity.isSpectator()) {
                                livingentity.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, HERO_OF_THE_VILLAGE_DURATION, ZSignalLevel - 1, false, false, true));
                                if (livingentity instanceof ServerPlayer serverplayer) {
                                    serverplayer.awardStat(Stats.RAID_WIN);
                                    CriteriaTriggers.RAID_WIN.trigger(serverplayer);
                                }
                            }
                        }
                    }
                }

                setDirty();
            } else if (isOver()) {
                ++celebrationTicks;
                if (celebrationTicks >= 600) {
                    stop();
                    return;
                }

                if (celebrationTicks % 20 == 0) {
                    updatePlayers();
                    bossBar.setVisible(true);
                    if (getStatus(VICTORY)) {
                        bossBar.setProgress(0.0F);
                        bossBar.setName(RAID_BAR_VICTORY_COMPONENT);
                    } else {
                        bossBar.setName(RAID_BAR_DEFEAT_COMPONENT);
                    }
                }
            }

        }
    }

    private void moveRaidCenterToNearbyGardenSection() {
        Stream<SectionPos> stream = SectionPos.cube(SectionPos.of(this.center), 2);
//        stream.filter(((FWServerLevelAccessor) level)::FW$isGarden).map(SectionPos::center).min(Comparator.comparingDouble(
        stream.filter(p -> GRUtil(level).isGarden(p)).map(SectionPos::center).min(Comparator.comparingDouble(
                (pos) -> pos.distSqr(this.center))).ifPresent(this::setCenter);
    }

    private Optional<BlockPos> getValidSpawnPos(int pOffsetMultiplier) {
        for(int i = 0; i < 3; ++i) {
            BlockPos blockpos = this.findRandomSpawnPos(pOffsetMultiplier, 1);
            if (blockpos != null) {
                return Optional.of(blockpos);
            }
        }

        return Optional.empty();
    }

    //---------- [ Wave Management ]

    private void updateRaiders() {
        Iterator<Set<AbstractBrainMuncher>> iterator = groupZombieMap.values().iterator();
        Set<AbstractBrainMuncher> set = Sets.newHashSet();

        while(iterator.hasNext()) {
            Set<AbstractBrainMuncher> set1 = iterator.next();

            for(AbstractBrainMuncher raider : set1) {
                BlockPos blockpos = raider.blockPosition();
                if (!raider.isRemoved() && raider.level().dimension() == level.dimension() && !(this.center.distSqr(blockpos) >= RAID_REMOVAL_THRESHOLD_SQR)) {
                    if (raider.tickCount > 600) {
                        if (this.level.getEntity(raider.getUUID()) == null) {
                            set.add(raider);
                        }

                        if (!this.level.isVillage(blockpos) && raider.getNoActionTime() > 2400) {
                            raider.setTicksOutsideRaid(raider.getTicksOutsideRaid() + 1);
                        }

                        if (raider.getTicksOutsideRaid() >= 30) {
                            set.add(raider);
                        }
                    }
                } else {
                    set.add(raider);
                }
            }
        }

        for(AbstractBrainMuncher raider1 : set) {
            removeFromRaid(raider1, true);
        }

    }

    private void playSound(BlockPos pPos) {
        float f = 13.0F;
        int i = 64;
        Collection<ServerPlayer> collection = this.bossBar.getPlayers();
        long j = this.random.nextLong();

        for(ServerPlayer serverplayer : this.level.players()) {
            Vec3 vec3 = serverplayer.position();
            Vec3 vec31 = Vec3.atCenterOf(pPos);
            double d0 = Math.sqrt((vec31.x - vec3.x) * (vec31.x - vec3.x) + (vec31.z - vec3.z) * (vec31.z - vec3.z));
            double d1 = vec3.x + 13.0D / d0 * (vec31.x - vec3.x);
            double d2 = vec3.z + 13.0D / d0 * (vec31.z - vec3.z);
            if (d0 <= 64.0D || collection.contains(serverplayer)) {
                serverplayer.connection.send(new ClientboundSoundPacket(FWSounds.RAID_SIREN.getHolder().get(), SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 80.0F, 1.0F, j));
//                serverplayer.connection.send(new ClientboundSoundPacket(SoundEvents.RAID_HORN, SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 64.0F, 1.0F, j));
            }
        }

    }

    private void spawnGroup(BlockPos pos) {
        boolean flag = false;
//        int i = this.currentWaveCount + 1;
        int i = waveManagement.getCurrentWaveCount() + 1;
        this.totalHealth = 0.0F;
        DifficultyInstance difficultyinstance = this.level.getCurrentDifficultyAt(pos);
//        boolean flag1 = this.shouldSpawnBonusGroup();
        boolean flag1 = waveManagement.shouldSpawnBonusGroup(getTotalZombiesAlive(), numGroups, getZSignalLevel());

//        for(GardenRaid.RaiderType raid$raidertype : GardenRaid.RaiderType.VALUES) {
//            int j = getDefaultNumSpawns(raid$raidertype, i, flag1) + getPotentialBonusSpawns(raid$raidertype, random, i, difficultyinstance, flag1);
//
//            for(int l = 0; l < j; ++l) {
//                AbstractBrainMuncher raider = raid$raidertype.entityType.create(level);
//                if (raider == null) {
//                    break;
//                }
//
//                if (!flag && raider.canBeFlagHolder()) {
//                    raider.setPatrolLeader(true);
//                    setLeader(i, raider);
//                    flag = true;
//                }
//
//                this.joinRaid(i, raider, pos, false);
////                if (raid$raidertype.entityType == EntityType.RAVAGER) {
////                    AbstractBrainMuncher raider1 = null;
////                    if (i == this.getNumGroups(Difficulty.NORMAL)) {
////                        raider1 = EntityType.PILLAGER.create(this.level);
////                    } else if (i >= this.getNumGroups(Difficulty.HARD)) {
////                        if (k == 0) {
////                            raider1 = EntityType.EVOKER.create(this.level);
////                        } else {
////                            raider1 = EntityType.VINDICATOR.create(this.level);
////                        }
////                    }
////
////                    ++k;
////                    if (raider1 != null) {
////                        this.joinRaid(i, raider1, pos, false);
////                        raider1.moveTo(pos, 0.0F, 0.0F);
////                        raider1.startRiding(raider);
////                    }
////                }
//            }
//        }
        for (AbstractRaiderInstance group : raidGroup.getEntries()) {
            int j = 5;

            for(int l = 0; l < j; ++l) {
                AbstractBrainMuncher raider = group.getEntity().create(level);
                group.joinRaid(this, i, raider, pos, false);
            }
        }

        waveSpawnPos = Optional.empty();
//        ++currentWaveCount;
        waveManagement.incrementCurrentWaveCount(1);
        updateEventBar();
        setDirty();
    }

    private int getDefaultNumSpawns(int wave, boolean shouldSpawnBonusGroup) {
//        return shouldSpawnBonusGroup ? raiderType.spawnsPerWaveBeforeBonus[this.numGroups] : raiderType.spawnsPerWaveBeforeBonus[wave];
        return 0;
    }

    public void joinRaid(int pWave, AbstractBrainMuncher zombie, @Nullable BlockPos pos, boolean isRecruited) {
        boolean flag = this.addWaveMob(pWave, zombie);
        if (flag) {
            zombie.setCurrentRaid(this);
            zombie.setWave(pWave);
            zombie.setCanJoinRaid(true);
            zombie.setTicksOutsideRaid(0);
            if (!isRecruited && pos != null) {
                zombie.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
                zombie.finalizeSpawn(level, this.level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
                zombie.applyRaidBuffs(pWave, false);
                zombie.setOnGround(true);
                level.addFreshEntityWithPassengers(zombie);
            }
        }
    }

    public void updateEventBar() {
        this.bossBar.setProgress(Mth.clamp(this.getHealthOfLivingRaiders() / this.totalHealth, 0.0F, 1.0F));
    }

    public float getHealthOfLivingRaiders() {
        float f = 0.0F;

        for(Set<AbstractBrainMuncher> set : this.groupZombieMap.values()) {
            for(AbstractBrainMuncher raider : set) {
                f += raider.getHealth();
            }
        }

        return f;
    }

    private boolean shouldSpawnGroup() {
//        return this.raidCooldownTicks == 0 && (this.currentWaveCount < this.numGroups || this.shouldSpawnBonusGroup()) && this.getTotalZombiesAlive() == 0;
        return waveManagement.getRaidCooldown() == 0 && (waveManagement.getCurrentWaveCount() < numGroups || waveManagement.shouldSpawnBonusGroup(getTotalZombiesAlive(), numGroups, getZSignalLevel())) && this.getTotalZombiesAlive() == 0;
    }

    public int getTotalZombiesAlive() {
        return this.groupZombieMap.values().stream().mapToInt(Set::size).sum();
    }

    public void removeFromRaid(AbstractBrainMuncher zombie, boolean pWanderedOutOfRaid) {
        Set<AbstractBrainMuncher> set = this.groupZombieMap.get(zombie.getWave());
        if (set != null) {
            boolean flag = set.remove(zombie);
            if (flag) {
                if (pWanderedOutOfRaid) {
                    this.totalHealth -= zombie.getHealth();
                }

                zombie.setCurrentRaid(null);
                this.updateEventBar();
                this.setDirty();
            }
        }

    }

//    private void setDirty() { ((FWServerLevelAccessor) level).FW$getGardenRaids().setDirty(); }
    private void setDirty() { GRUtil(level).get().setDirty(); }

    public static ItemStack getLeaderBannerInstance() {
//        ItemStack itemstack = new ItemStack(Items.WHITE_BANNER);
//        CompoundTag compoundtag = new CompoundTag();
//        ListTag listtag = (new BannerPattern.Builder()).addPattern(BannerPatterns.RHOMBUS_MIDDLE, DyeColor.CYAN).addPattern(BannerPatterns.STRIPE_BOTTOM, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.STRIPE_CENTER, DyeColor.GRAY).addPattern(BannerPatterns.BORDER, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.STRIPE_MIDDLE, DyeColor.BLACK).addPattern(BannerPatterns.HALF_HORIZONTAL, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.CIRCLE_MIDDLE, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.BORDER, DyeColor.BLACK).toListTag();
//        compoundtag.put("Patterns", listtag);
//        BlockItem.setBlockEntityData(itemstack, BlockEntityType.BANNER, compoundtag);
//        itemstack.hideTooltipPart(ItemStack.TooltipPart.ADDITIONAL);
//        itemstack.setHoverName(Component.translatable(OMINOUS_BANNER_PATTERN_NAME).withStyle(ChatFormatting.GOLD));

        return new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get());
//        return
    }

    @Nullable
    public AbstractBrainMuncher getLeader(int pWave) {
        return this.groupToLeaderMap.get(pWave);
    }

    @Nullable
    private BlockPos findRandomSpawnPos(int pOffsetMultiplier, int pMaxTry) {
        int i = pOffsetMultiplier == 0 ? 2 : 2 - pOffsetMultiplier;
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        for(int i1 = 0; i1 < pMaxTry; ++i1) {
            float f = this.level.random.nextFloat() * ((float)Math.PI * 2F);
            int j = this.center.getX() + Mth.floor(Mth.cos(f) * GARDEN_SEARCH_RADIUS * (float)i) + this.level.random.nextInt(5);
            int l = this.center.getZ() + Mth.floor(Mth.sin(f) * GARDEN_SEARCH_RADIUS * (float)i) + this.level.random.nextInt(5);
            int k = this.level.getHeight(Heightmap.Types.WORLD_SURFACE, j, l);
            blockpos$mutableblockpos.set(j, k, l);
            if (!this.level.isVillage(blockpos$mutableblockpos) || pOffsetMultiplier >= 2) {
                int j1 = 10;
                if (this.level.hasChunksAt(blockpos$mutableblockpos.getX() - 10, blockpos$mutableblockpos.getZ() - 10, blockpos$mutableblockpos.getX() + 10, blockpos$mutableblockpos.getZ() + 10) && this.level.isPositionEntityTicking(blockpos$mutableblockpos) && (NaturalSpawner.isSpawnPositionOk(SpawnPlacements.Type.ON_GROUND, this.level, blockpos$mutableblockpos, EntityType.RAVAGER) || this.level.getBlockState(blockpos$mutableblockpos.below()).is(Blocks.SNOW) && this.level.getBlockState(blockpos$mutableblockpos).isAir())) {
                    return blockpos$mutableblockpos;
                }
            }
        }

        return null;
    }

    public boolean addWaveMob(int wave, AbstractBrainMuncher raider) {
        return this.addWaveMob(wave, raider, true);
    }

    public boolean addWaveMob(int pWave, AbstractBrainMuncher pRaider, boolean pIsRecruited) {
        this.groupZombieMap.computeIfAbsent(pWave, (p_37746_) -> {
            return Sets.newHashSet();
        });
        Set<AbstractBrainMuncher> set = this.groupZombieMap.get(pWave);
        AbstractBrainMuncher raider = null;

        for(AbstractBrainMuncher raider1 : set) {
            if (raider1.getUUID().equals(pRaider.getUUID())) {
                raider = raider1;
                break;
            }
        }

        if (raider != null) {
            set.remove(raider);
            set.add(pRaider);
        }

        set.add(pRaider);
        if (pIsRecruited) {
            this.totalHealth += pRaider.getHealth();
        }

        this.updateEventBar();
        this.setDirty();
        return true;
    }

    public void setLeader(int wave, AbstractBrainMuncher zombie) {
        groupToLeaderMap.put(wave, zombie);
//        zombie.setItemSlot(EquipmentSlot.HEAD, getLeaderBannerInstance());
//        zombie.setDropChance(EquipmentSlot.HEAD, 2.0F);
//        zombie.setItemSlot(EquipmentSlot.HEAD, new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()));
        zombie.setDropChance(EquipmentSlot.MAINHAND, 2.0F);
    }

    public void removeLeader(int pWave) {
        groupToLeaderMap.remove(pWave);
    }

    public void setZombieEquipment(int wave, AbstractBrainMuncher zombie) {

    }

    public BlockPos getCenter() { return this.center; }
    private void setCenter(BlockPos pos) { center = pos; }

    public int getId() { return this.id; }

//    private int getDefaultNumSpawns(GardenRaid.RaiderType raiderType, int wave, boolean shouldSpawnBonusGroup) {
//        return shouldSpawnBonusGroup ? raiderType.spawnsPerWaveBeforeBonus[this.numGroups] : raiderType.spawnsPerWaveBeforeBonus[wave];
//    }

    private int getPotentialBonusSpawns(GardenRaid.RaiderType pRaiderType, RandomSource pRandom, int pWave, DifficultyInstance pDifficulty, boolean pShouldSpawnBonusGroup) {
        Difficulty difficulty = pDifficulty.getDifficulty();
        boolean flag = difficulty == Difficulty.EASY;
        boolean flag1 = difficulty == Difficulty.NORMAL;
        int i = 0;
//        switch (pRaiderType) {
//            case BROWNCOAT3:
//                if (flag || pWave <= 2 || pWave == 4) {
//                    return 0;
//                }
//
//                i = 1;
//                break;
//            case BROWNCOAT2:
//            case BROWNCOAT:
//                if (flag) {
//                    i = pRandom.nextInt(2);
//                } else if (flag1) {
//                    i = 1;
//                } else {
//                    i = 2;
//                }
//                break;
//            case BROWNCOAT4:
//                i = !flag && pShouldSpawnBonusGroup ? 1 : 0;
//                break;
//            default:
//                return 0;
//        }

        return i > 0 ? pRandom.nextInt(i + 1) : 0;
    }

    public boolean isActive() {
        return this.active;
    }

    public int getNumGroups(Difficulty pDifficulty) {
        // TODO: make this connect to the zen beacon system.
//        return switch (pDifficulty) {
//            case EASY -> 10;
//            case NORMAL -> 20;
//            case HARD -> 30;
//            default -> 0;
//        };
        return 4;
    }

    public float getEnchantOdds() {
        int i = this.getZSignalLevel();
        if (i == 2) {
            return 0.1F;
        } else if (i == 3) {
            return 0.25F;
        } else if (i == 4) {
            return 0.5F;
        } else {
            return i == 5 ? 0.75F : 0.0F;
        }
    }

    public void addHeroOfNeighbourville(Entity pPlayer) { heroes.add(pPlayer.getUUID()); }

    public enum RaiderType implements IExtensibleEnum {
//        BROWNCOAT(FWEntityTypes.BROWN_COAT.get(), new int[]{0, 0, 2, 0, 1, 4, 2, 5}),
//        BROWNCOAT1(FWEntityTypes.BROWN_COAT.get(), new int[]{0, 0, 0, 0, 0, 1, 1, 2}),
//        BROWNCOAT2(FWEntityTypes.BROWN_COAT.get(), new int[]{0, 4, 3, 3, 4, 4, 4, 2}),
//        BROWNCOAT3(FWEntityTypes.BROWN_COAT.get(), new int[]{0, 0, 0, 0, 3, 0, 0, 1}),
//        BROWNCOAT4(FWEntityTypes.BROWN_COAT.get(), new int[]{0, 0, 0, 1, 0, 1, 0, 2}),
        ;

        static GardenRaid.RaiderType[] VALUES = values();
        final EntityType<? extends AbstractBrainMuncher> entityType;
        final int[] spawnsPerWaveBeforeBonus;

        RaiderType(EntityType<? extends AbstractBrainMuncher> pEntityType, int[] pSpawnsPerWaveBeforeBonus) {
            this.entityType = pEntityType;
            this.spawnsPerWaveBeforeBonus = pSpawnsPerWaveBeforeBonus;
        }

        /**
         * The waveCountsIn integer decides how many entities of the EntityType defined in typeIn will spawn in each wave.
         * For example, one ravager will always spawn in wave 3.
         */
        public static RaiderType create(String name, EntityType<? extends PatrollingMonster> typeIn, int[] waveCountsIn) {
            throw new IllegalStateException("Enum not extended");
        }

        @Override
        @Deprecated
        public void init() {
            VALUES = values();
        }
    }
}

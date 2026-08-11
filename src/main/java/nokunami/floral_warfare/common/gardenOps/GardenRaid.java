package nokunami.floral_warfare.common.gardenOps;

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
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.raidGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.item.BrainFlagItem;
import nokunami.floral_warfare.common.registries.FWEffects;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.common.registries.FWSounds;
import nokunami.floral_warfare.common.tag.FWPoiTags;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static nokunami.floral_warfare.api.util.MobUtil.playerInstaBuild;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidStatus.*;
import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;
import static nokunami.floral_warfare.common.gardenOps.PoiSearcher.getAllNearby;

public class GardenRaid {
    public static final int SECTION_RADIUS_FOR_FINDING_NEW_VILLAGE_CENTER = 2;
    public static final int ATTEMPT_RAID_FARTHEST = 0;
    public static final int ATTEMPT_RAID_CLOSE = 1;
    public static final int ATTEMPT_RAID_INSIDE = 2;
    public static final int GARDEN_SEARCH_RADIUS = 32;
    public static final int RAID_TIMEOUT_TICKS = 48000;
    public static final int NUM_SPAWN_ATTEMPTS = 3;
//    public static final String OMINOUS_BANNER_PATTERN_NAME = "block.minecraft.ominous_banner";
    public static final String RAIDERS_REMAINING = "event.floral_warfare.garden_raid.zombies_remaining";
    public static final int VILLAGE_RADIUS_BUFFER = 16;
    public static final int POST_RAID_TICK_LIMIT = 40;
    public static final int DEFAULT_COOLDOWN_TICKS = 300;
    public static final int MAX_NO_ACTION_TIME = 2400;
    public static final int MAX_CELEBRATION_TICKS = 600;
    public static final int OUTSIDE_RAID_BOUNDS_TIMEOUT = 30;
    public static final int TICKS_PER_DAY = 24000;
    public static final int DEFAULT_MAX_BAD_OMEN_LEVEL = 5;
    public static final int LOW_MOB_THRESHOLD = 2;
    public static final Component RAID_NAME_COMPONENT = Component.translatable("event.floral_warfare.garden_raid");
    public static final Component VICTORY_COMPONENT = Component.translatable("event.floral_warfare.garden_raid.victory");
    public static final Component DEFEAT_COMPONENT = Component.translatable("event.floral_warfare.garden_raid.defeat");
    public static final Component RAID_BAR_VICTORY_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(VICTORY_COMPONENT);
    public static final Component RAID_BAR_DEFEAT_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(DEFEAT_COMPONENT);
    public static final int HERO_OF_THE_VILLAGE_DURATION = 48000;
    public static final int VALID_RAID_RADIUS_SQR = Mth.square(96);
    public static final int RAID_REMOVAL_THRESHOLD_SQR = 12544;

    private final ServerLevel level;
    private final int id;
    private boolean started;
    private boolean active;
    private long ticksActive;
    private int ZSignalLevel;

    private RaidWaveManager waveManager = new RaidWaveManager(DEFAULT_COOLDOWN_TICKS, 0, RaidGroup.FALLBACK);

    private float totalHealth;
    private BlockPos center;
    private GardenRaidStatus raidStatus;
    private final Set<UUID> heroes = Sets.newHashSet();

//    private final ServerBossEvent bossBar = new ServerBossEvent(RAID_NAME_COMPONENT, BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.PROGRESS);
    public final RaidBossBarEvent bossBar = new RaidBossBarEvent(RAID_NAME_COMPONENT);
    private final RandomSource random = RandomSource.create();
    private int celebrationTicks;
    private Optional<BlockPos> waveSpawnPos = Optional.empty();
    private ZenBeaconBlockEntity zenBeacon;

    public GardenRaid(int raidId, ServerLevel serverLevel, BlockPos pos, RaidGroup group) {
        id = raidId;
        level = serverLevel;
        active = true;
        bossBar.setProgress(0);
        center = pos;
        raidStatus = ONGOING;
        waveManager = new RaidWaveManager(DEFAULT_COOLDOWN_TICKS, getTotalWaveCountOnDifficulty(serverLevel.getDifficulty()), group);
    }

    public GardenRaid(ServerLevel serverLevel, CompoundTag tag) {
        level = serverLevel;
        id = tag.getInt("Id");
        started = tag.getBoolean("Started");
        active = tag.getBoolean("Active");
        ticksActive = tag.getLong("TicksActive");
        setZSignalLevel(tag.getInt("ZSignalLevel"));

        waveManager.load(tag);

        totalHealth = tag.getFloat("TotalHealth");
        center = new BlockPos(tag.getInt("CX"), tag.getInt("CY"), tag.getInt("CZ"));
        raidStatus = GardenRaidStatus.getByName(tag.getString("Status"));
        if (tag.contains("HeroesOfTheGarden", 9)) {
            ListTag listtag = tag.getList("HeroesOfTheGarden", 11);
            for (Tag value : listtag) heroes.add(NbtUtils.loadUUID(value));
        }
    }

    public CompoundTag save(CompoundTag tag) {
        tag.putInt("Id", id);
        tag.putBoolean("Started", started);
        tag.putBoolean("Active", active);
        tag.putLong("TicksActive", ticksActive);
        tag.putInt("ZSignalLevel", getZSignalLevel());

        waveManager.save(tag);

        tag.putFloat("TotalHealth", totalHealth);
        tag.putString("Status", raidStatus.getName());
        tag.putInt("CX", center.getX());
        tag.putInt("CY", center.getY());
        tag.putInt("CZ", center.getZ());
        ListTag listtag = new ListTag();
        for(UUID uuid : heroes) listtag.add(NbtUtils.createUUID(uuid));

        tag.put("HeroesOfTheGarden", listtag);
        return tag;
    }

    // ------ [ GETTERS & SETTERS ]

    public RaidWaveManager getWaveManager() { return waveManager; }
    public RaidGroup getRaidGroup() { return waveManager.getRaidGroup(); }

    public ServerLevel level() { return level; }
    public boolean isStarted() { return started; }

    public Map<Integer, Set<AbstractBrainMuncher>> getGroupZombieMap() { return getWaveManager().getGroupZombieMap(); }
    public Map<Integer, AbstractBrainMuncher> getGroupToLeaderMap() { return getWaveManager().getGroupToLeaderMap(); }

    public float getTotalHealth() { return totalHealth; }
    public void setTotalHealth(float health) { totalHealth = health; }

    public BlockPos getCenter() { return center; }
    private void setCenter(BlockPos pos) { center = pos; }

    public ZenBeaconBlockEntity getBeacon() { return zenBeacon; }
    private void setBeacon(ZenBeaconBlockEntity beacon) { zenBeacon = beacon; }

    public int getRaidCooldown() { return getWaveManager().getRaidCooldown(); }
    public void setRaidCooldown(int i) { getWaveManager().setRaidCooldown(i); }

    public int getWaveCount() { return getWaveManager().getWaveCount(); }
    public void setWaveCount(int i) { getWaveManager().setWaveCount(i); }

    public int getTotalWaves() { return getWaveManager().getTotalWaves(); }

    public Optional<BlockPos> getWaveSpawnPos() { return waveSpawnPos; }
    public void setWaveSpawnPos(BlockPos pos) { waveSpawnPos = Optional.of(pos); }
    public void setWaveSpawnPos(Optional<BlockPos> pos) { waveSpawnPos = pos; }
    public void clearWaveSpawnPos() { waveSpawnPos = Optional.empty(); }

    public int getId() { return id; }

    // ------ [ STATUS ]

    public boolean isActive() { return active; }

    public boolean isOver() { return getStatus(VICTORY) || getStatus(LOSS); }

    public boolean getStatus(GardenRaidStatus status) { return raidStatus.equals(status); }

    public Set<AbstractBrainMuncher> getAllZombies() {
        Set<AbstractBrainMuncher> set = Sets.newHashSet();
        for(Set<AbstractBrainMuncher> set1 : getGroupZombieMap().values()) {
            set.addAll(set1);
        }
        return set;
    }

    private Predicate<ServerPlayer> validPlayer() {
        return player -> player.isAlive() && GRUtil(level).isGardenInvaded(player.blockPosition());
    }

    private void updatePlayers() {
        Set<ServerPlayer> set = Sets.newHashSet(bossBar.getPlayers());
        List<ServerPlayer> list = level.getPlayers(validPlayer());

        for(ServerPlayer serverplayer : list) if (!set.contains(serverplayer)) bossBar.addPlayer(serverplayer);
        for(ServerPlayer serverplayer1 : set) if (!list.contains(serverplayer1)) bossBar.removePlayer(serverplayer1);
    }

    //---------- [ Z-Signal ]

    public int getMaxZSignalLevel() { return 10; }
    public int getZSignalLevel() { return ZSignalLevel; }
    public void setZSignalLevel(int pBadOmenLevel) { ZSignalLevel = pBadOmenLevel; }

    public void strengthenZSignal(Player player, ItemStack stack) {
        int i = getZSignalLevel();
        int m = getMaxZSignalLevel();
        var effect = player.getEffect(FWEffects.Z_SIGNAL.get());
        if (effect != null) {
            setZSignalLevel(Mth.clamp(i + effect.getAmplifier(), 0, m));
            player.removeEffect(effect.getEffect());
        }
        if (stack != null && stack.getItem() instanceof BrainFlagItem) {
            stack.shrink(/*player.getAbilities().instabuild*/playerInstaBuild(player) ? 0 : 1);
            setZSignalLevel(Mth.clamp(i + 1, 0, m));
        }
    }

    public void stop() {
        active = false;
        bossBar.removeAllPlayers();
        raidStatus = STOPPED;
    }

    public void tick() {
        if (!getStatus(STOPPED)) {
            if (getStatus(ONGOING)) {
                raidValidation();

                ++ticksActive;
                if (ticksActive >= RAID_TIMEOUT_TICKS) {
                    stop();
                    return;
                }

                if (getBeacon() != null)
                    bossBar.setBeaconHealth(getBeacon().getHealth() / getBeacon().getMaxHealth());
                bossBar.update();

                //TODO rework spawn logic
                if (getWaveManager().shouldProgressWave(this)) {
                    if (getRaidCooldown() <= 0) {
                        if (getRaidCooldown() == 0 && getWaveCount() > 0) {
                            setRaidCooldown(DEFAULT_COOLDOWN_TICKS);
                            getWaveManager().setWaveTime(Mth.clamp(getWaveManager().getWaveTime(), 0, DEFAULT_COOLDOWN_TICKS));
                            bossBar.setName(RAID_NAME_COMPONENT);
                            return;
                        }
                    }
                    else validateSpawnPosition();
                }
                else {
                    getWaveManager().incrementWaveTime(-1);
                    getWaveManager().setWaveHealth(getWaveManager().getHealthOfLivingRaiders());
                }

                updateRaidProgress();

                boolean flag3 = false;
                int k = 0;
                while(getWaveManager().shouldSpawnGroup(this)) {
                    BlockPos spawnPos = waveSpawnPos.isPresent() ? waveSpawnPos.get() : findRandomSpawnPos(k, 20);
                    if (spawnPos != null) {
                        started = true;
                        getWaveManager().spawnZombie(this, spawnPos);
                        if (!flag3) {
                            playRaidSirenSound(spawnPos);
                            flag3 = true;
                        }
                    }
                    else ++k;

                    if (k > NUM_SPAWN_ATTEMPTS) {
                        stop();
                        break;
                    }
                }

                raidVictory();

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
                        bossBar.setProgress(0);
                        bossBar.setName(RAID_BAR_VICTORY_COMPONENT);
                    } else {
                        bossBar.setName(RAID_BAR_DEFEAT_COMPONENT);
                    }
                }
                if (getBeacon() != null && getBeacon().getRaidInstance() == this) getBeacon().setRaidInstance(null);
                if (getStatus(LOSS)) {
                    if (getBeacon() != null)
                        getBeacon().setActive(false);
                }
            }
        }
    }

    public void raidValidation() {
        var raid = GRUtil(level);
//        boolean flag = active;
//        active = level.hasChunkAt(center);

//        if (level.getDifficulty() == Difficulty.PEACEFUL) {
//            stop();
//            return;
//        }
//        setBeaconRaidInstance();
//        if (flag != active) bossBar.setVisible(active);
//        if (!active) return;
//        if (!raidUtil.isGarden(center))
//            moveRaidCenterToNearbyGardenSection();
//        if (!raidUtil.isGarden(center)) {
//            if (getWaveManager().getCurrentWaveCount() > 0)
//                raidStatus = LOSS;
//            else stop();
//        }
        boolean flag = active;
        active = level.hasChunkAt(center);
        if (level.getDifficulty() == Difficulty.PEACEFUL) {
            stop();
            return;
        }
        setBeaconRaidInstance();
        if (flag != active) bossBar.setVisible(active);
        if (!active) return;
        if (!raid.isGarden(center)) {
            moveRaidCenterToGardenSection();
            if (getWaveManager().getWaveCount() > 0) raidStatus = LOSS;
            else stop();
        }
    }

    public void validateSpawnPosition() {
        boolean spawnPosPresent = getWaveSpawnPos().isPresent();
        boolean flag2 = !spawnPosPresent && getRaidCooldown() % 5 == 0;
        if (spawnPosPresent && !level.isPositionEntityTicking(getWaveSpawnPos().get())) {
            flag2 = true;
        }

        if (flag2) {
            int spawnOffset = 0;
            if (getRaidCooldown() < 100)
                spawnOffset = 1;
            else if (getRaidCooldown() < POST_RAID_TICK_LIMIT)
                spawnOffset = 2;
            setWaveSpawnPos(getValidSpawnPos(spawnOffset));
//            waveSpawnPos = getValidSpawnPos(spawnOffset);
        }

        if (getWaveManager().shouldUpdatePlayers())
            updatePlayers();

        getWaveManager().incrementRaidCooldown(-1);
        getWaveManager().incrementWaveTime(-1);
        bossBar.setProgress(Mth.clamp((float)(DEFAULT_COOLDOWN_TICKS - waveManager.getRaidCooldown()) / DEFAULT_COOLDOWN_TICKS, 0, 1));
    }

    public void updateRaidProgress() {
        if (ticksActive % 20L == 0L) {
            int i = getTotalZombiesAlive();
            updatePlayers();
            updateRaiders();
//            bossBar.setName(i > 0 ? RAID_NAME_COMPONENT.copy()
//                    .append(" - ").append(Component.literal(String.valueOf(getWaveManager().getWaveTime())))
//                    .append(" - ").append(Component.literal(String.valueOf(getWaveManager().getWaveHealth() / getWaveManager().getTotalWaveHealth())))
//                    .append(" - ").append(Component.translatable(RAIDERS_REMAINING, i)) : RAID_NAME_COMPONENT);
            bossBar.setName(RAID_NAME_COMPONENT);
            bossBar.setZombies(getTotalZombiesAlive());
            bossBar.setTotalZombies(getTotalZombiesAlive());
            bossBar.setTimerPercent((float) getWaveManager().getWaveTime() / getWaveManager().getTotalWaveTime());
            bossBar.setTime(getWaveManager().getWaveTime());
            bossBar.setTotalTime(getWaveManager().getTotalWaveTime());
        }
    }

    private void setBeaconRaidInstance() {
        if (getBeacon() == null) {
            getAllNearby(level, typeHolder -> typeHolder.is(FWPoiTags.GARDEN_POI), SectionPos.of(center)).forEach(pos -> {
                if (level.getBlockEntity(pos) instanceof ZenBeaconBlockEntity beacon && beacon.isActive()) {
                    setBeacon(beacon);
                    beacon.setRaidInstance(this);
                }
            });
        }
    }

    private void moveRaidCenterToGardenSection() {
        Stream<SectionPos> stream = SectionPos.cube(SectionPos.of(center), 2);
        stream.filter(section -> GRUtil(level).isGarden(section))
                .map(SectionPos::center)
                .min(Comparator.comparingDouble((pos) -> pos.distSqr(center)))
                .ifPresent(this::setCenter);
    }

    private Optional<BlockPos> getValidSpawnPos(int offsetMultiplier) {
        for(int i = 0; i < 3; ++i) {
            BlockPos blockpos = findRandomSpawnPos(offsetMultiplier, 4);
            if (blockpos != null)
                return Optional.of(blockpos);
        }
        return Optional.empty();
    }

    private void raidVictory() {
        if (waveManager.noMoreWaves(this)) {
            if (waveManager.getPostRaidTicks() < 40) {
                waveManager.incrementPostRaidTicks(1);
            } else {
                raidStatus = VICTORY;

                for(UUID uuid : heroes) {
                    Entity entity = level.getEntity(uuid);
                    if (entity instanceof LivingEntity livingentity && !entity.isSpectator()) {
//                        livingentity.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, HERO_OF_THE_VILLAGE_DURATION, ZSignalLevel - 1, false, false, true));
                        if (livingentity instanceof ServerPlayer serverplayer) {
                            serverplayer.awardStat(Stats.RAID_WIN);
                            CriteriaTriggers.RAID_WIN.trigger(serverplayer);
                        }
                    }
                }
            }
        }
    }

    //---------- [ Wave Management ]

    private void updateRaiders() {
        Iterator<Set<AbstractBrainMuncher>> iterator = getGroupZombieMap().values().iterator();
        Set<AbstractBrainMuncher> set = Sets.newHashSet();

        while(iterator.hasNext()) {
            Set<AbstractBrainMuncher> set1 = iterator.next();

            for(AbstractBrainMuncher raider : set1) {
                BlockPos blockpos = raider.blockPosition();
                if (!raider.isRemoved() && raider.level().dimension() == level.dimension() && !(center.distSqr(blockpos) >= RAID_REMOVAL_THRESHOLD_SQR)) {
                    if (raider.tickCount > 600) {
                        if (level.getEntity(raider.getUUID()) == null)
                            set.add(raider);

                        if (!level.isVillage(blockpos) && raider.getNoActionTime() > 2400)
                            raider.setTicksOutsideRaid(raider.getTicksOutsideRaid() + 1);

                        if (raider.getTicksOutsideRaid() >= 30)
                            set.add(raider);
                    }
                } else {
                    set.add(raider);
                }
            }
        }

        for(AbstractBrainMuncher farAwayZombie : set)
            removeFromRaid(farAwayZombie, true);

    }

    private void playRaidSirenSound(BlockPos pPos) {
        float f = 13.0F;
        int i = 64;
        Collection<ServerPlayer> collection = bossBar.getPlayers();
        long j = random.nextLong();

        for(ServerPlayer serverplayer : level.players()) {
            Vec3 vec3 = serverplayer.position();
            Vec3 vec31 = Vec3.atCenterOf(pPos);
            double d0 = Math.sqrt((vec31.x - vec3.x) * (vec31.x - vec3.x) + (vec31.z - vec3.z) * (vec31.z - vec3.z));
            double d1 = vec3.x + f / d0 * (vec31.x - vec3.x);
            double d2 = vec3.z + f / d0 * (vec31.z - vec3.z);
            if (d0 <= i || collection.contains(serverplayer)) {
                serverplayer.connection.send(new ClientboundSoundPacket(FWSounds.RAID_SIREN.getHolder().get(), SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 80.0F, 1.0F, j));
//                serverplayer.connection.send(new ClientboundSoundPacket(SoundEvents.RAID_HORN, SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 64.0F, 1.0F, j));
            }
        }

    }

    private void spawnGroup(BlockPos pos) {
        boolean flag = false;
//        int i = this.currentWaveCount + 1;
        int i = getWaveManager().getWaveCount() + 1;
        this.totalHealth = 0.0F;
        DifficultyInstance difficultyinstance = this.level.getCurrentDifficultyAt(pos);
//        boolean flag1 = this.shouldSpawnBonusGroup();
        boolean flag1 = getWaveManager().shouldSpawnBonusGroup(getTotalZombiesAlive(), getZSignalLevel());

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
        for (AbstractRaiderInstance group : getRaidGroup().getEntries()) {
            int j = 5;

            for(int l = 0; l < j; ++l) {
                AbstractBrainMuncher raider = group.getEntity().create(level);
                group.joinRaid(this, i, raider, pos, false);
            }
        }

//        waveSpawnPos = Optional.empty();
        clearWaveSpawnPos();
        getWaveManager().incrementWaveCount(1);
        updateEventBar();
        setDirty();
    }

    public void joinRaid(int wave, AbstractBrainMuncher zombie, @Nullable BlockPos pos, boolean isRecruited) {
        getWaveManager().joinRaid(this, wave, zombie, pos, isRecruited);
    }

    public void updateEventBar() {
//        bossBar.setProgress(Mth.clamp(getWaveManager().getHealthOfLivingRaiders() / totalHealth, 0, 1));
        bossBar.setProgress(Mth.clamp(getWaveCount() / getTotalWaves(), 0, 1));
    }

    public int getTotalZombiesAlive() {
        return getWaveManager().getTotalZombiesAlive();
    }

    public void removeFromRaid(AbstractBrainMuncher zombie, boolean wanderedOutOfRaid) {
        getWaveManager().removeFromRaid(this, zombie, wanderedOutOfRaid);
    }

    void setDirty() { GRUtil(level).get().setDirty(); }

    public static ItemStack getLeaderBannerInstance() {
//        ItemStack itemstack = new ItemStack(Items.WHITE_BANNER);
//        CompoundTag compoundtag = new CompoundTag();
//        ListTag listtag = (new BannerPattern.Builder()).addPattern(BannerPatterns.RHOMBUS_MIDDLE, DyeColor.CYAN).addPattern(BannerPatterns.STRIPE_BOTTOM, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.STRIPE_CENTER, DyeColor.GRAY).addPattern(BannerPatterns.BORDER, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.STRIPE_MIDDLE, DyeColor.BLACK).addPattern(BannerPatterns.HALF_HORIZONTAL, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.CIRCLE_MIDDLE, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.BORDER, DyeColor.BLACK).toListTag();
//        compoundtag.put("Patterns", listtag);
//        BlockItem.setBlockEntityData(itemstack, BlockEntityType.BANNER, compoundtag);
//        itemstack.hideTooltipPart(ItemStack.TooltipPart.ADDITIONAL);
//        itemstack.setHoverName(Component.translatable(OMINOUS_BANNER_PATTERN_NAME).withStyle(ChatFormatting.GOLD));

        return new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get());
    }

    @Nullable public AbstractBrainMuncher getLeader(int pWave) { return getGroupToLeaderMap().get(pWave); }

    @Nullable
    private BlockPos findRandomSpawnPos(int pOffsetMultiplier, int pMaxTry) {
        int i = pOffsetMultiplier == 0 ? 2 : 2 - pOffsetMultiplier;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();

        for(int i1 = 0; i1 < pMaxTry; ++i1) {
            float f = level.random.nextFloat() * ((float)Math.PI * 2F);
            int j = center.getX() + Mth.floor(Mth.cos(f) * GARDEN_SEARCH_RADIUS * (float)i) + level.random.nextInt(5);
            int l = center.getZ() + Mth.floor(Mth.sin(f) * GARDEN_SEARCH_RADIUS * (float)i) + level.random.nextInt(5);
            int k = level.getHeight(Heightmap.Types.WORLD_SURFACE, j, l);
            mutableBlockPos.set(j, k, l);
            if (!level.isVillage(mutableBlockPos) || pOffsetMultiplier >= 2) {
                int j1 = 10;
                if (level.hasChunksAt(mutableBlockPos.getX() - j1, mutableBlockPos.getZ() - j1, mutableBlockPos.getX() + j1, mutableBlockPos.getZ() + j1)
                        && level.isPositionEntityTicking(mutableBlockPos)
                        && (NaturalSpawner.isSpawnPositionOk(SpawnPlacements.Type.ON_GROUND, level, mutableBlockPos, EntityType.RAVAGER)
                        || level.getBlockState(mutableBlockPos.below()).is(Blocks.SNOW)
                        && level.getBlockState(mutableBlockPos).isAir())) {
                    return mutableBlockPos;
                }
            }
        }
        return null;
    }

    public boolean addWaveMob(int wave, AbstractBrainMuncher raider) {
        return addWaveMob(wave, raider, true);
    }

    public boolean addWaveMob(int wave, AbstractBrainMuncher zombie, boolean isRecruited) {
        return getWaveManager().addWaveMob(this, wave, zombie, isRecruited);
    }

    public void removeLeader(int wave) { getWaveManager().removeLeader(wave); }

    public int getTotalWaveCountOnDifficulty(Difficulty difficulty) {
//         TODO: make this connect to the zen beacon system.
//        return switch (difficulty) {
//            case EASY -> 10;
//            case NORMAL -> 20;
//            case HARD -> 30;
//            default -> 0;
//        };
        return switch (difficulty) {
            case EASY -> 5;
            case NORMAL -> 10;
            case HARD -> 15;
            default -> 0;
        };
//        return 4;
    }

    public void addHeroOfNeighbourville(Entity pPlayer) { heroes.add(pPlayer.getUUID()); }
}
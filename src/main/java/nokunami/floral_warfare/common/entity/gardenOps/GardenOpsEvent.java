package nokunami.floral_warfare.common.entity.gardenOps;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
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
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatterns;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.living.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.registries.FWItems;
import nokunami.floral_warfare.mixin.accessor.ServerLevelAccessor;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class GardenOpsEvent {
    private static final int SECTION_RADIUS_FOR_FINDING_NEW_VILLAGE_CENTER = 2;
    private static final int ATTEMPT_RAID_FARTHEST = 0;
    private static final int ATTEMPT_RAID_CLOSE = 1;
    private static final int ATTEMPT_RAID_INSIDE = 2;
    private static final int VILLAGE_SEARCH_RADIUS = 32;
    private static final int RAID_TIMEOUT_TICKS = 48000;
    private static final int NUM_SPAWN_ATTEMPTS = 3;
    private static final String OMINOUS_BANNER_PATTERN_NAME = "block.minecraft.ominous_banner";
    private static final String RAIDERS_REMAINING = "event.floral_warfare.garden_invasion.zombies_remaining";
    public static final int VILLAGE_RADIUS_BUFFER = 16;
    private static final int POST_RAID_TICK_LIMIT = 40;
    private static final int DEFAULT_PRE_RAID_TICKS = 300;
    public static final int MAX_NO_ACTION_TIME = 2400;
    public static final int MAX_CELEBRATION_TICKS = 600;
    private static final int OUTSIDE_RAID_BOUNDS_TIMEOUT = 30;
    public static final int TICKS_PER_DAY = 24000;
    public static final int DEFAULT_MAX_BAD_OMEN_LEVEL = 5;
    private static final int LOW_MOB_THRESHOLD = 2;
    private static final Component RAID_NAME_COMPONENT = Component.translatable("event.minecraft.raid");
    private static final Component VICTORY = Component.translatable("event.minecraft.raid.victory");
    private static final Component DEFEAT = Component.translatable("event.minecraft.raid.defeat");
    private static final Component RAID_BAR_VICTORY_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(VICTORY);
    private static final Component RAID_BAR_DEFEAT_COMPONENT = RAID_NAME_COMPONENT.copy().append(" - ").append(DEFEAT);
    private static final int HERO_OF_THE_VILLAGE_DURATION = 48000;
    public static final int VALID_RAID_RADIUS_SQR = 9216;
    public static final int RAID_REMOVAL_THRESHOLD_SQR = 12544;
    private final Map<Integer, AbstractBrainMuncher> groupToLeaderMap = Maps.newHashMap();
    private final Map<Integer, Set<AbstractBrainMuncher>> groupZombieMap = Maps.newHashMap();
    private final Set<UUID> heroesOfTheVillage = Sets.newHashSet();
    private long ticksActive;
    private BlockPos center;
    private final ServerLevel level;
    private boolean started;
    private final int id;
    private float totalHealth;
    private int badOmenLevel;
    private boolean active;
    private int groupsSpawned;
    private final ServerBossEvent raidEvent = new ServerBossEvent(RAID_NAME_COMPONENT, BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);
    private int postInvasionTicks;
    private int invasionCooldownTicks;
    private final RandomSource random = RandomSource.create();
    private final int numGroups;
    private Status status;
    private int celebrationTicks;
    private Optional<BlockPos> waveSpawnPos = Optional.empty();

    public GardenOpsEvent(int id, ServerLevel level, BlockPos pos) {
        this.id = id;
        this.level = level;
        active = true;
        invasionCooldownTicks = 300;
        raidEvent.setProgress(0.0F);
        center = pos;
        numGroups = this.getNumGroups(level.getDifficulty());
        status = Status.ONGOING;
    }

    public GardenOpsEvent(ServerLevel level, CompoundTag tag) {
        this.level = level;
        id = tag.getInt("Id");
        started = tag.getBoolean("Started");
        active = tag.getBoolean("Active");
        ticksActive = tag.getLong("TicksActive");
        badOmenLevel = tag.getInt("BadOmenLevel");
        groupsSpawned = tag.getInt("GroupsSpawned");
        invasionCooldownTicks = tag.getInt("PreInvasionTicks");
        postInvasionTicks = tag.getInt("PostInvasionTicks");
        totalHealth = tag.getFloat("TotalHealth");
        center = new BlockPos(tag.getInt("CX"), tag.getInt("CY"), tag.getInt("CZ"));
        numGroups = tag.getInt("NumGroups");
        status = Status.getByName(tag.getString("Status"));
        heroesOfTheVillage.clear();
        if (tag.contains("HeroesOfTheVillage", 9)) {
            ListTag listtag = tag.getList("HeroesOfTheVillage", 11);

            for(int i = 0; i < listtag.size(); ++i) {
                heroesOfTheVillage.add(NbtUtils.loadUUID(listtag.get(i)));
            }
        }

    }

    public boolean isOver() {
        return isVictory() || isLoss();
    }

    public boolean isBetweenWaves() {
        return hasFirstWaveSpawned() && getTotalZombiesAlive() == 0 && invasionCooldownTicks > 0;
    }

    public boolean hasFirstWaveSpawned() {
        return groupsSpawned > 0;
    }

    public boolean isStopped() {
        return status == Status.STOPPED;
    }

    public boolean isVictory() {
        return status == Status.VICTORY;
    }

    public boolean isLoss() {
        return status == Status.LOSS;
    }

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

    public Level getLevel() {
        return level;
    }

    public boolean isStarted() {
        return started;
    }

    public int getGroupsSpawned() {
        return groupsSpawned;
    }

    private Predicate<ServerPlayer> validPlayer() {
        return (p_289493_) -> {
            BlockPos blockpos = p_289493_.blockPosition();
//            return p_289493_.isAlive() && level.getRaidAt(blockpos) == this;
            return p_289493_.isAlive() && ((ServerLevelAccessor) level).floralWarfare$isGardenInvaded(blockpos);
        };
    }

    private void updatePlayers() {
        Set<ServerPlayer> set = Sets.newHashSet(raidEvent.getPlayers());
        List<ServerPlayer> list = level.getPlayers(validPlayer());

        for(ServerPlayer serverplayer : list) {
            if (!set.contains(serverplayer)) {
                raidEvent.addPlayer(serverplayer);
            }
        }

        for(ServerPlayer serverplayer1 : set) {
            if (!list.contains(serverplayer1)) {
                raidEvent.removePlayer(serverplayer1);
            }
        }

    }

    public int getMaxBadOmenLevel() {
        return 5;
    }

    public int getBadOmenLevel() {
        return badOmenLevel;
    }

    public void setBadOmenLevel(int pBadOmenLevel) {
        badOmenLevel = pBadOmenLevel;
    }

    public void absorbBadOmen(Player pPlayer) {
        if (pPlayer.hasEffect(MobEffects.BAD_OMEN)) {
            badOmenLevel += pPlayer.getEffect(MobEffects.BAD_OMEN).getAmplifier() + 1;
            badOmenLevel = Mth.clamp(badOmenLevel, 0, getMaxBadOmenLevel());
        }

        pPlayer.removeEffect(MobEffects.BAD_OMEN);
    }

    public void stop() {
        this.active = false;
        this.raidEvent.removeAllPlayers();
        this.status = Status.STOPPED;
    }

    public void tick() {
        if (!this.isStopped()) {
            if (this.status == Status.ONGOING) {
                boolean flag = this.active;
                this.active = this.level.hasChunkAt(this.center);
                if (this.level.getDifficulty() == Difficulty.PEACEFUL) {
                    this.stop();
                    return;
                }

                if (flag != this.active) {
                    this.raidEvent.setVisible(this.active);
                }

                if (!this.active) {
                    return;
                }

                if (!this.level.isVillage(this.center)) {
                    this.moveRaidCenterToNearbyVillageSection();
                }

                if (!this.level.isVillage(this.center)) {
                    if (this.groupsSpawned > 0) {
                        this.status = Status.LOSS;
                    } else {
                        this.stop();
                    }
                }

                ++this.ticksActive;
                if (this.ticksActive >= RAID_TIMEOUT_TICKS) {
                    this.stop();
                    return;
                }

                int i = this.getTotalZombiesAlive();
                if (i == 0 && this.hasMoreWaves()) {
                    if (this.invasionCooldownTicks <= 0) {
                        if (this.invasionCooldownTicks == 0 && this.groupsSpawned > 0) {
                            this.invasionCooldownTicks = 300;
                            this.raidEvent.setName(RAID_NAME_COMPONENT);
                            return;
                        }
                    } else {
                        boolean flag1 = this.waveSpawnPos.isPresent();
                        boolean flag2 = !flag1 && this.invasionCooldownTicks % 5 == 0;
                        if (flag1 && !this.level.isPositionEntityTicking(this.waveSpawnPos.get())) {
                            flag2 = true;
                        }

                        if (flag2) {
                            int j = 0;
                            if (this.invasionCooldownTicks < 100) {
                                j = 1;
                            } else if (this.invasionCooldownTicks < POST_RAID_TICK_LIMIT) {
                                j = 2;
                            }

                            this.waveSpawnPos = this.getValidSpawnPos(j);
                        }

                        if (this.invasionCooldownTicks == 300 || this.invasionCooldownTicks % 20 == 0) {
                            this.updatePlayers();
                        }

                        --this.invasionCooldownTicks;
                        this.raidEvent.setProgress(Mth.clamp((float)(300 - this.invasionCooldownTicks) / 300.0F, 0.0F, 1.0F));
                    }
                }

                if (this.ticksActive % 20L == 0L) {
                    this.updatePlayers();
                    this.updateRaiders();
                    if (i > 0) {
                        if (i <= 2) {
                            this.raidEvent.setName(RAID_NAME_COMPONENT.copy().append(" - ").append(Component.translatable(RAIDERS_REMAINING, i)));
                        } else {
                            this.raidEvent.setName(RAID_NAME_COMPONENT);
                        }
                    } else {
                        this.raidEvent.setName(RAID_NAME_COMPONENT);
                    }
                }

                boolean flag3 = false;
                int k = 0;

                while(this.shouldSpawnGroup()) {
                    BlockPos blockpos = this.waveSpawnPos.isPresent() ? this.waveSpawnPos.get() : this.findRandomSpawnPos(k, 20);
                    if (blockpos != null) {
                        this.started = true;
                        this.spawnGroup(blockpos);
                        if (!flag3) {
                            this.playSound(blockpos);
                            flag3 = true;
                        }
                    } else {
                        ++k;
                    }

                    if (k > NUM_SPAWN_ATTEMPTS) {
                        this.stop();
                        break;
                    }
                }

                if (this.isStarted() && !this.hasMoreWaves() && i == 0) {
                    if (this.postInvasionTicks < 40) {
                        ++this.postInvasionTicks;
                    } else {
                        this.status = Status.VICTORY;

                        for(UUID uuid : this.heroesOfTheVillage) {
                            Entity entity = this.level.getEntity(uuid);
                            if (entity instanceof LivingEntity livingentity && !entity.isSpectator()) {
                                livingentity.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, HERO_OF_THE_VILLAGE_DURATION, this.badOmenLevel - 1, false, false, true));
                                if (livingentity instanceof ServerPlayer serverplayer) {
                                    serverplayer.awardStat(Stats.RAID_WIN);
                                    CriteriaTriggers.RAID_WIN.trigger(serverplayer);
                                }
                            }
                        }
                    }
                }

                this.setDirty();
            } else if (this.isOver()) {
                ++this.celebrationTicks;
                if (this.celebrationTicks >= 600) {
                    this.stop();
                    return;
                }

                if (this.celebrationTicks % 20 == 0) {
                    this.updatePlayers();
                    this.raidEvent.setVisible(true);
                    if (this.isVictory()) {
                        this.raidEvent.setProgress(0.0F);
                        this.raidEvent.setName(RAID_BAR_VICTORY_COMPONENT);
                    } else {
                        this.raidEvent.setName(RAID_BAR_DEFEAT_COMPONENT);
                    }
                }
            }

        }
    }

    private void moveRaidCenterToNearbyVillageSection() {
        Stream<SectionPos> stream = SectionPos.cube(SectionPos.of(this.center), 2);
        stream.filter(this.level::isVillage).map(SectionPos::center).min(Comparator.comparingDouble((p_37766_) -> {
            return p_37766_.distSqr(this.center);
        })).ifPresent(this::setCenter);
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

    private boolean hasMoreWaves() {
        if (this.hasBonusWave()) {
            return !this.hasSpawnedBonusWave();
        } else {
            return !this.isFinalWave();
        }
    }

    private boolean isFinalWave() {
        return this.getGroupsSpawned() == this.numGroups;
    }

    private boolean hasBonusWave() {
        return this.badOmenLevel > 1;
    }

    private boolean hasSpawnedBonusWave() {
        return this.getGroupsSpawned() > this.numGroups;
    }

    private boolean shouldSpawnBonusGroup() {
        return this.isFinalWave() && this.getTotalZombiesAlive() == 0 && this.hasBonusWave();
    }

    private void updateRaiders() {
        Iterator<Set<AbstractBrainMuncher>> iterator = this.groupZombieMap.values().iterator();
        Set<AbstractBrainMuncher> set = Sets.newHashSet();

        while(iterator.hasNext()) {
            Set<AbstractBrainMuncher> set1 = iterator.next();

            for(AbstractBrainMuncher raider : set1) {
                BlockPos blockpos = raider.blockPosition();
                if (!raider.isRemoved() && raider.level().dimension() == this.level.dimension() && !(this.center.distSqr(blockpos) >= RAID_REMOVAL_THRESHOLD_SQR)) {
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
            this.removeFromRaid(raider1, true);
        }

    }

    private void playSound(BlockPos pPos) {
        float f = 13.0F;
        int i = 64;
        Collection<ServerPlayer> collection = this.raidEvent.getPlayers();
        long j = this.random.nextLong();

        for(ServerPlayer serverplayer : this.level.players()) {
            Vec3 vec3 = serverplayer.position();
            Vec3 vec31 = Vec3.atCenterOf(pPos);
            double d0 = Math.sqrt((vec31.x - vec3.x) * (vec31.x - vec3.x) + (vec31.z - vec3.z) * (vec31.z - vec3.z));
            double d1 = vec3.x + 13.0D / d0 * (vec31.x - vec3.x);
            double d2 = vec3.z + 13.0D / d0 * (vec31.z - vec3.z);
            if (d0 <= 64.0D || collection.contains(serverplayer)) {
                serverplayer.connection.send(new ClientboundSoundPacket(SoundEvents.RAID_HORN, SoundSource.NEUTRAL, d1, serverplayer.getY(), d2, 64.0F, 1.0F, j));
            }
        }

    }

    private void spawnGroup(BlockPos pPos) {
        boolean flag = false;
        int i = this.groupsSpawned + 1;
        this.totalHealth = 0.0F;
        DifficultyInstance difficultyinstance = this.level.getCurrentDifficultyAt(pPos);
        boolean flag1 = this.shouldSpawnBonusGroup();

        for(GardenOpsEvent.RaiderType raid$raidertype : GardenOpsEvent.RaiderType.VALUES) {
            int j = this.getDefaultNumSpawns(raid$raidertype, i, flag1) + this.getPotentialBonusSpawns(raid$raidertype, this.random, i, difficultyinstance, flag1);
            int k = 0;

            for(int l = 0; l < j; ++l) {
//                AbstractBrainMuncher raider = raid$raidertype.entityType.create(this.level);
//                if (raider == null) {
//                    break;
//                }

//                if (!flag && raider.canBeLeader()) {
//                    raider.setPatrolLeader(true);
//                    this.setLeader(i, raider);
//                    flag = true;
//                }

//                this.joinRaid(i, raider, pPos, false);
//                if (raid$raidertype.entityType == EntityType.RAVAGER) {
//                    AbstractBrainMuncher raider1 = null;
//                    if (i == this.getNumGroups(Difficulty.NORMAL)) {
//                        raider1 = EntityType.PILLAGER.create(this.level);
//                    } else if (i >= this.getNumGroups(Difficulty.HARD)) {
//                        if (k == 0) {
//                            raider1 = EntityType.EVOKER.create(this.level);
//                        } else {
//                            raider1 = EntityType.VINDICATOR.create(this.level);
//                        }
//                    }
//
//                    ++k;
//                    if (raider1 != null) {
//                        this.joinRaid(i, raider1, pPos, false);
//                        raider1.moveTo(pPos, 0.0F, 0.0F);
//                        raider1.startRiding(raider);
//                    }
//                }
            }
        }

        this.waveSpawnPos = Optional.empty();
        ++this.groupsSpawned;
        this.updateBossbar();
        this.setDirty();
    }

    public void joinRaid(int pWave, AbstractBrainMuncher pRaider, @Nullable BlockPos pPos, boolean pIsRecruited) {
        boolean flag = this.addWaveMob(pWave, pRaider);
        if (flag) {
//            pRaider.setCurrentRaid(this);
            pRaider.setWave(pWave);
            pRaider.setCanJoinRaid(true);
            pRaider.setTicksOutsideRaid(0);
            if (!pIsRecruited && pPos != null) {
                pRaider.setPos((double)pPos.getX() + 0.5D, (double)pPos.getY() + 1.0D, (double)pPos.getZ() + 0.5D);
                pRaider.finalizeSpawn(this.level, this.level.getCurrentDifficultyAt(pPos), MobSpawnType.EVENT, (SpawnGroupData)null, (CompoundTag)null);
                pRaider.applyRaidBuffs(pWave, false);
                pRaider.setOnGround(true);
                this.level.addFreshEntityWithPassengers(pRaider);
            }
        }

    }

    public void updateBossbar() {
        this.raidEvent.setProgress(Mth.clamp(this.getHealthOfLivingRaiders() / this.totalHealth, 0.0F, 1.0F));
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
        return this.invasionCooldownTicks == 0 && (this.groupsSpawned < this.numGroups || this.shouldSpawnBonusGroup()) && this.getTotalZombiesAlive() == 0;
    }

    public int getTotalZombiesAlive() {
        return this.groupZombieMap.values().stream().mapToInt(Set::size).sum();
    }

    public void removeFromRaid(AbstractBrainMuncher pRaider, boolean pWanderedOutOfRaid) {
        Set<AbstractBrainMuncher> set = this.groupZombieMap.get(pRaider.getWave());
        if (set != null) {
            boolean flag = set.remove(pRaider);
            if (flag) {
                if (pWanderedOutOfRaid) {
                    this.totalHealth -= pRaider.getHealth();
                }

                pRaider.setCurrentRaid(null);
                this.updateBossbar();
                this.setDirty();
            }
        }

    }

    private void setDirty() {
        this.level.getRaids().setDirty();
    }

    public static ItemStack getLeaderBannerInstance() {
        ItemStack itemstack = new ItemStack(Items.WHITE_BANNER);
        CompoundTag compoundtag = new CompoundTag();
        ListTag listtag = (new BannerPattern.Builder()).addPattern(BannerPatterns.RHOMBUS_MIDDLE, DyeColor.CYAN).addPattern(BannerPatterns.STRIPE_BOTTOM, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.STRIPE_CENTER, DyeColor.GRAY).addPattern(BannerPatterns.BORDER, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.STRIPE_MIDDLE, DyeColor.BLACK).addPattern(BannerPatterns.HALF_HORIZONTAL, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.CIRCLE_MIDDLE, DyeColor.LIGHT_GRAY).addPattern(BannerPatterns.BORDER, DyeColor.BLACK).toListTag();
        compoundtag.put("Patterns", listtag);
        BlockItem.setBlockEntityData(itemstack, BlockEntityType.BANNER, compoundtag);
        itemstack.hideTooltipPart(ItemStack.TooltipPart.ADDITIONAL);
        itemstack.setHoverName(Component.translatable(OMINOUS_BANNER_PATTERN_NAME).withStyle(ChatFormatting.GOLD));
        return itemstack;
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
            int j = this.center.getX() + Mth.floor(Mth.cos(f) * VILLAGE_SEARCH_RADIUS * (float)i) + this.level.random.nextInt(5);
            int l = this.center.getZ() + Mth.floor(Mth.sin(f) * VILLAGE_SEARCH_RADIUS * (float)i) + this.level.random.nextInt(5);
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

    private boolean addWaveMob(int pWave, AbstractBrainMuncher pRaider) {
        return this.addWaveMob(pWave, pRaider, true);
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

        this.updateBossbar();
        this.setDirty();
        return true;
    }

    public void setLeader(int wave, AbstractBrainMuncher zombie) {
        this.groupToLeaderMap.put(wave, zombie);
//        zombie.setItemSlot(EquipmentSlot.HEAD, getLeaderBannerInstance());
//        zombie.setDropChance(EquipmentSlot.HEAD, 2.0F);
        zombie.setItemSlot(EquipmentSlot.HEAD, new ItemStack(FWItems.ZombieItems.BRAIN_FLAG.get()));
        zombie.setDropChance(EquipmentSlot.HEAD, 2.0F);
    }

    public void removeLeader(int pWave) {
        this.groupToLeaderMap.remove(pWave);
    }

    public BlockPos getCenter() {
        return this.center;
    }

    private void setCenter(BlockPos p_37761_) {
        this.center = p_37761_;
    }

    public int getId() {
        return this.id;
    }

    private int getDefaultNumSpawns(GardenOpsEvent.RaiderType pRaiderType, int pWave, boolean pShouldSpawnBonusGroup) {
        return pShouldSpawnBonusGroup ? pRaiderType.spawnsPerWaveBeforeBonus[this.numGroups] : pRaiderType.spawnsPerWaveBeforeBonus[pWave];
    }

    private int getPotentialBonusSpawns(GardenOpsEvent.RaiderType pRaiderType, RandomSource pRandom, int pWave, DifficultyInstance pDifficulty, boolean pShouldSpawnBonusGroup) {
        Difficulty difficulty = pDifficulty.getDifficulty();
        boolean flag = difficulty == Difficulty.EASY;
        boolean flag1 = difficulty == Difficulty.NORMAL;
        int i;
        switch (pRaiderType) {
            case WITCH:
                if (flag || pWave <= 2 || pWave == 4) {
                    return 0;
                }

                i = 1;
                break;
            case PILLAGER:
            case VINDICATOR:
                if (flag) {
                    i = pRandom.nextInt(2);
                } else if (flag1) {
                    i = 1;
                } else {
                    i = 2;
                }
                break;
            case RAVAGER:
                i = !flag && pShouldSpawnBonusGroup ? 1 : 0;
                break;
            default:
                return 0;
        }

        return i > 0 ? pRandom.nextInt(i + 1) : 0;
    }

    public boolean isActive() {
        return this.active;
    }

    public CompoundTag save(CompoundTag pCompound) {
        pCompound.putInt("Id", this.id);
        pCompound.putBoolean("Started", this.started);
        pCompound.putBoolean("Active", this.active);
        pCompound.putLong("TicksActive", this.ticksActive);
        pCompound.putInt("BadOmenLevel", this.badOmenLevel);
        pCompound.putInt("GroupsSpawned", this.groupsSpawned);
        pCompound.putInt("PreRaidTicks", this.invasionCooldownTicks);
        pCompound.putInt("PostRaidTicks", this.postInvasionTicks);
        pCompound.putFloat("TotalHealth", this.totalHealth);
        pCompound.putInt("NumGroups", this.numGroups);
        pCompound.putString("Status", this.status.getName());
        pCompound.putInt("CX", this.center.getX());
        pCompound.putInt("CY", this.center.getY());
        pCompound.putInt("CZ", this.center.getZ());
        ListTag listtag = new ListTag();

        for(UUID uuid : this.heroesOfTheVillage) {
            listtag.add(NbtUtils.createUUID(uuid));
        }

        pCompound.put("HeroesOfTheVillage", listtag);
        return pCompound;
    }

    public int getNumGroups(Difficulty pDifficulty) {
        return switch (pDifficulty) {
            case EASY -> 3;
            case NORMAL -> 5;
            case HARD -> 7;
            default -> 0;
        };
    }

    public float getEnchantOdds() {
        int i = this.getBadOmenLevel();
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

    public void addHeroOfTheVillage(Entity pPlayer) {
        this.heroesOfTheVillage.add(pPlayer.getUUID());
    }

    static enum Status {
        ONGOING,
        VICTORY,
        LOSS,
        STOPPED;

        private static final Status[] VALUES = values();

        static Status getByName(String pName) {
            for(Status raid$raidstatus : VALUES) {
                if (pName.equalsIgnoreCase(raid$raidstatus.name())) {
                    return raid$raidstatus;
                }
            }

            return ONGOING;
        }

        public String getName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
    }

    public static enum RaiderType implements net.minecraftforge.common.IExtensibleEnum {
        VINDICATOR(EntityType.VINDICATOR, new int[]{0, 0, 2, 0, 1, 4, 2, 5}),
        EVOKER(EntityType.EVOKER, new int[]{0, 0, 0, 0, 0, 1, 1, 2}),
        PILLAGER(EntityType.PILLAGER, new int[]{0, 4, 3, 3, 4, 4, 4, 2}),
        WITCH(EntityType.WITCH, new int[]{0, 0, 0, 0, 3, 0, 0, 1}),
        RAVAGER(EntityType.RAVAGER, new int[]{0, 0, 0, 1, 0, 1, 0, 2});

        static GardenOpsEvent.RaiderType[] VALUES = values();
        final EntityType<? extends PatrollingMonster> entityType;
        final int[] spawnsPerWaveBeforeBonus;

        private RaiderType(EntityType<? extends PatrollingMonster> pEntityType, int[] pSpawnsPerWaveBeforeBonus) {
            this.entityType = pEntityType;
            this.spawnsPerWaveBeforeBonus = pSpawnsPerWaveBeforeBonus;
        }

        /**
         * The waveCountsIn integer decides how many entities of the EntityType defined in typeIn will spawn in each wave.
         * For example, one ravager will always spawn in wave 3.
         */
        public static Raid.RaiderType create(String name, EntityType<? extends PatrollingMonster> typeIn, int[] waveCountsIn) {
            throw new IllegalStateException("Enum not extended");
        }

        @Override
        @Deprecated
        public void init() {
            VALUES = values();
        }
    }
}

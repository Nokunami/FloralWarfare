package nokunami.floral_warfare.common.gardenOps;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.raidGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;

import static nokunami.floral_warfare.common.gardenOps.GardenRaid.DEFAULT_COOLDOWN_TICKS;

public class RaidWaveManager {

    private int currentWaveCount;
    private int totalWaveCount;
    private int nextFlagWave;
//    private int raidPoints;
    private int raidCooldownTicks;
    private int postRaidTicks;
    private float totalWaveHealth;
    private float waveHealth;
    private int waveTime;
    private int totalWaveTime;


//    private int waveCount;
    private RaidGroup raidGroup;
    private int zombieBudget = 10;

    private final Map<Integer, AbstractBrainMuncher> groupToLeaderMap = Maps.newHashMap();
    private final Map<Integer, Set<AbstractBrainMuncher>> groupZombieMap = Maps.newHashMap();
    private final NavigableMap<Integer, AbstractRaiderInstance> queuedZombies = new TreeMap<>();

    public RaidWaveManager(int defaultCooldown, int waves, RaidGroup group) {
        raidCooldownTicks = defaultCooldown;
//        waveCount = waves;
        setTotalWaves(waves);
        setRaidGroup(group);
    }

    public RaidWaveManager(CompoundTag tag) {
        load(tag);
    }

    public void save(CompoundTag tag) {
        tag.putInt("CurrentWaveCount", getWaveCount());
        tag.putInt("TotalWaveCount", getTotalWaves());
        tag.putInt("FlagWave", getNextFlagWave());
        tag.putInt("PreRaidTicks", getRaidCooldown());
        tag.putInt("PostRaidTicks", getPostRaidTicks());
        tag.putFloat("TotalWaveHealth", getTotalWaveHealth());
        tag.putFloat("WaveHealth", getWaveHealth());
        tag.putInt("WaveTime", getWaveTime());
        tag.putInt("TotalWaveTime", getTotalWaveTime());

//        tag.putInt("NumGroups", getWaveCount());
        tag.putString("RaidGroupId", raidGroup.getOrCreateDescriptionId());
    }

    public void load(CompoundTag tag) {
        setWaveCount(tag.getInt("CurrentWaveCount"));
        setTotalWaves(tag.getInt("TotalWaveCount"));
        setNextFlagWave(tag.getInt("FlagWave"));
        setRaidCooldown(tag.getInt("PreRaidTicks"));
        setPostRaidTicks(tag.getInt("PostRaidTicks"));
        setTotalWaveHealth(tag.getFloat("TotalWaveHealth"));
        setWaveHealth(tag.getFloat("WaveHealth"));
        setWaveTime(tag.getInt("WaveTime"));
        setTotalWaveTime(tag.getInt("TotalWaveTime"));

//        waveCount = tag.getInt("NumGroups");
        setRaidGroup(RaidGroup.getGroupById(tag.getString("RaidGroupId")));
    }

    // ------ [ GETTER SETTER ]

    public int getWaveCount() { return currentWaveCount; }
    public void setWaveCount(int count) { currentWaveCount = count; }
    public void incrementWaveCount(int count) { currentWaveCount += count; }

    public int getTotalWaves() { return totalWaveCount; }
    public void setTotalWaves(int count) { totalWaveCount = count; }

    public int getNextFlagWave() { return nextFlagWave; }
    public void setNextFlagWave(int wave) { nextFlagWave = wave; }

    public int getRaidCooldown() { return raidCooldownTicks; }
    public void setRaidCooldown(int tick) { raidCooldownTicks = tick; }
    public void incrementRaidCooldown(int tick) { raidCooldownTicks += tick; }

    public int getPostRaidTicks() { return postRaidTicks; }
    public void setPostRaidTicks(int tick) { postRaidTicks = tick; }
    public void incrementPostRaidTicks(int tick) { postRaidTicks += tick; }

    public int getWaveTime() { return waveTime; }
    public void setWaveTime(int time) { waveTime = time; }
    public void incrementWaveTime(int tick) { waveTime += tick; }

    public int getTotalWaveTime() { return totalWaveTime; }
    public void setTotalWaveTime(int time) { totalWaveTime = time; }

    /**
     * @return the total health of the zombies that spawned during wave.
     */
    public float getTotalWaveHealth() { return totalWaveHealth; }
    public void setTotalWaveHealth(float health) { totalWaveHealth = health; }

    /**
     * @return the health of the zombies that spawned during wave.
     */
    public float getWaveHealth() { return waveHealth; }
    public void setWaveHealth(float health) { waveHealth = health; }

    // ------ [ WAVES ]

    public boolean isBetweenWaves(int totalZombiesAlive) {
        return hasFirstWaveSpawned() && totalZombiesAlive == 0 && getRaidCooldown() > 0;
    }

    public boolean hasFirstWaveSpawned() { return currentWaveCount > 0; }

    public boolean hasMoreWaves(int zSignalLevel) {
        if (hasBonusWave(zSignalLevel)) {
            return !hasSpawnedBonusWave();
        } else return !isFinalWave();
    }

    public boolean isFinalWave() { return getWaveCount() == getTotalWaves(); }

    public boolean hasBonusWave(int zSignalLevel) { return zSignalLevel > 1; }

    public boolean hasSpawnedBonusWave() { return getWaveCount() > getTotalWaves(); }

    public boolean noMoreWaves(GardenRaid raid) {
        return raid.isStarted() && !hasMoreWaves(raid.getZSignalLevel()) && getTotalZombiesAlive() == 0;
    }

    public boolean shouldSpawnBonusGroup(int totalZombiesAlive, int zSignalLevel) {
        return isFinalWave() && totalZombiesAlive == 0 && this.hasBonusWave(zSignalLevel);
    }

    public boolean shouldProgressWave(GardenRaid raid) {
        return (hasWaveHealthReachedHalf() || hasTimerBeenReached()) && hasMoreWaves(raid.getZSignalLevel());
    }

    public boolean hasWaveHealthReachedHalf() { return getWaveHealth() <= (getTotalWaveHealth() / 2); }

    public boolean hasTimerBeenReached() { return getWaveTime() <= 0; }

    public boolean shouldUpdatePlayers() {
        return getRaidCooldown() == DEFAULT_COOLDOWN_TICKS || getRaidCooldown() % 20 == 0;
    }

    public boolean shouldSpawnGroup(GardenRaid raid) {
        return getRaidCooldown() == 0 && (
                getWaveCount() < getTotalWaves() || shouldSpawnBonusGroup(getTotalZombiesAlive(), raid.getZSignalLevel())
        )
                && hasTimerBeenReached();
    }


    // ------ [ SPAWN MANAGER ]

//    public int getWaveCount() { return waveCount; }
//    public void setWaveCount(int i) { waveCount = i; }

    public RaidGroup getRaidGroup() { return raidGroup; }
    public void setRaidGroup(RaidGroup group) { raidGroup = group; }

    public Map<Integer, AbstractBrainMuncher> getGroupToLeaderMap() { return groupToLeaderMap; }
    public Map<Integer, Set<AbstractBrainMuncher>> getGroupZombieMap() { return groupZombieMap; }
    public NavigableMap<Integer, AbstractRaiderInstance> getQueuedZombies() { return queuedZombies; }

    public int getZombieBudget() { return zombieBudget; }
    public void setZombieBudget(int budget) { zombieBudget = budget; }

    public void spawnZombie(GardenRaid raid, BlockPos spawnPos) {
        boolean flag = false;
        int i = getWaveCount() + 1;
        setWaveTime(1200);
        setTotalWaveTime(1200);
        raid.setTotalHealth(0);
        DifficultyInstance difficultyinstance = raid.level().getCurrentDifficultyAt(spawnPos);
        boolean shouldSpawnBonus = shouldSpawnBonusGroup(getTotalZombiesAlive(), raid.getZSignalLevel());

        WeightedRandomSelector<AbstractRaiderInstance> raiderInstance = new WeightedRandomSelector<>();
        for (AbstractRaiderInstance instance : getRaidGroup().getEntries()) {
            raiderInstance.add(instance, instance.getPointCost());
        }
        int baseBudget = getRaidGroup().getBaseBudget();
        int bonusBudget = shouldSpawnBonus ? (int) (baseBudget * getRaidGroup().getBonusRaidBudget()) : 0;
        int budget = getBudget(raid, baseBudget);
        setZombieBudget(Math.max(budget + bonusBudget, baseBudget));

        int extraBudget = 0;
        while (getZombieBudget() > 0) {
            var instance = raiderInstance.next(raid.level().getRandom());
            AbstractBrainMuncher raider = instance.getEntity().create(raid.level());
            if (instance.getPointCost() <= getZombieBudget() + extraBudget) {
                if (getWaveCount() >= instance.getMinWave()) {
                    instance.joinRaid(raid, getWaveCount(), raider, spawnPos, false);
                    setZombieBudget(Mth.clamp(getZombieBudget() - instance.getPointCost(), 0, Integer.MAX_VALUE));
                }
            } else {
                extraBudget++;
            }
        }

        raid.clearWaveSpawnPos();
        incrementWaveCount(1);
        raid.bossBar.setTotalWaves(getTotalWaves());
        raid.bossBar.setWave(getWaveCount());
        setTotalWaveHealth(getHealthOfLivingRaiders());
        setWaveHealth(getHealthOfLivingRaiders());
//        raid.updateEventBar();
        raid.setDirty();
    }

    private int getBudget(GardenRaid raid, int baseBudget) {
        double raidBudgetMultiplier = getRaidGroup().getRaidBudgetMultiplier();
        int raidWaveMultiplier = (int) (raidBudgetMultiplier + ((double) getWaveCount() / getTotalWaves()) * (raidBudgetMultiplier * raid.getZSignalLevel()));
//        double difficulty = raid.getZSignalLevel() * getRaidGroup().getBudgetRaidLevelMultiplier();
//        int budget = (int) (getRaidGroup().getStartingBudget() + (((double) getWaveCount() / getTotalWaves()) * (getRaidGroup().getBudgetRaidLevelMultiplier() * raid.getZSignalLevel())));
        return (baseBudget * raidWaveMultiplier);
    }

    public float getHealthOfLivingRaiders() {
        float health = 0;
        for(Set<AbstractBrainMuncher> set : getGroupZombieMap().values())
            for(AbstractBrainMuncher raider : set)
                health += raider.getHealth();
        return health;
    }

    public int getTotalZombiesAlive() {
        return getGroupZombieMap().values().stream().mapToInt(Set::size).sum();
    }

    public void removeFromRaid(GardenRaid raid, AbstractBrainMuncher zombie, boolean pWanderedOutOfRaid) {
        Set<AbstractBrainMuncher> set = getGroupZombieMap().get(zombie.getWave());
        float i = raid.getTotalHealth();
        if (set != null) {
            boolean flag = set.remove(zombie);
            if (flag) {
                if (pWanderedOutOfRaid)
                    raid.setTotalHealth(i - zombie.getHealth());

                zombie.setCurrentRaid(null);
                raid.updateEventBar();
                raid.setDirty();
            }
        }
    }

    public void joinRaid(GardenRaid raid, int wave, AbstractBrainMuncher zombie, @Nullable BlockPos pos, boolean isRecruited) {
        boolean added = addWaveMob(raid, wave, zombie, true);
        var level = raid.level();
        if (added) {
            zombie.setCurrentRaid(raid);
            zombie.setWave(wave);
            zombie.setCanJoinRaid(true);
            zombie.setTicksOutsideRaid(0);
            if (!isRecruited && pos != null) {
                zombie.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
                zombie.finalizeSpawn((ServerLevelAccessor) level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
                zombie.applyRaidBuffs(wave, false);
                zombie.setOnGround(true);
                ((ServerLevelAccessor) level).addFreshEntityWithPassengers(zombie);
            }
        }
    }

    public boolean addWaveMob(GardenRaid raid, int pWave, AbstractBrainMuncher pRaider, boolean isRecruited) {
        groupZombieMap.computeIfAbsent(pWave, (p_37746_) -> Sets.newHashSet());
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
        if (isRecruited) {
            raid.setTotalHealth(raid.getTotalHealth() + pRaider.getHealth());
        }

        raid.updateEventBar();
        raid.setDirty();
        return true;
    }

    public void setLeader(int wave, AbstractBrainMuncher zombie) {
        getGroupToLeaderMap().put(wave, zombie);
        zombie.setDropChance(EquipmentSlot.MAINHAND, 2.0F);
    }

    public void removeLeader(int pWave) { groupToLeaderMap.remove(pWave); }

    public void setZombieEquipment(int wave, AbstractBrainMuncher zombie) {

    }

    public float getEnchantOdds(GardenRaid raid) {
        int i = raid.getZSignalLevel();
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
}
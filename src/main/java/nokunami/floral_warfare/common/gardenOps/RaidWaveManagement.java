package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.nbt.CompoundTag;

public class RaidWaveManagement {

    private int currentWaveCount;
    private int totalWaveCount;
    private int nextFlagWave;
    private int raidPoints;
    private int raidCooldownTicks;
    private int postRaidTicks;

    public RaidWaveManagement(int defaultCooldown) { raidCooldownTicks = defaultCooldown; }

    public RaidWaveManagement(CompoundTag tag) {
        setCurrentWaveCount(tag.getInt("CurrentWaveCount"));
        setTotalWaveCount(tag.getInt("TotalWaveCount"));
        setNextFlagWave(tag.getInt("FlagWave"));
        setRaidPoints(tag.getInt("RaidPoints"));
        setRaidCooldown(tag.getInt("PreRaidTicks"));
        setPostRaidTicks(tag.getInt("PostRaidTicks"));
    }

    public void set(CompoundTag tag) {
        setCurrentWaveCount(tag.getInt("CurrentWaveCount"));
        setTotalWaveCount(tag.getInt("TotalWaveCount"));
        setNextFlagWave(tag.getInt("FlagWave"));
        setRaidPoints(tag.getInt("RaidPoints"));
        setRaidCooldown(tag.getInt("PreRaidTicks"));
        setPostRaidTicks(tag.getInt("PostRaidTicks"));
    }

    public void save(CompoundTag tag) {
        tag.putInt("CurrentWaveCount", getCurrentWaveCount());
        tag.putInt("TotalWaveCount", getTotalWaveCount());
        tag.putInt("FlagWave", getNextFlagWave());
        tag.putInt("RaidPoints", getRaidPoints());
        tag.putInt("PreRaidTicks", getRaidCooldown());
        tag.putInt("PostRaidTicks", getPostRaidTicks());
    }

    // ------ [ GETTER SETTER ]

    public int getCurrentWaveCount() { return currentWaveCount; }
    public void setCurrentWaveCount(int count) { currentWaveCount = count; }
    public void incrementCurrentWaveCount(int count) { currentWaveCount += count; }

    public int getTotalWaveCount() { return totalWaveCount; }
    public void setTotalWaveCount(int count) { totalWaveCount = count; }
    public void incrementTotalWaveCount(int count) { totalWaveCount += count; }

    public int getNextFlagWave() { return nextFlagWave; }
    public void setNextFlagWave(int wave) { nextFlagWave = wave; }
    public void incrementNextFlagWave(int wave) { nextFlagWave += wave; }

    public int getRaidPoints() { return raidPoints; }
    public void setRaidPoints(int points) { raidPoints = points; }
    public void incrementRaidPoints(int points) { raidPoints += points; }

    public int getRaidCooldown() { return raidCooldownTicks; }
    public void setRaidCooldown(int tick) { raidCooldownTicks = tick; }
    public void incrementRaidCooldown(int tick) { raidCooldownTicks += tick; }

    public int getPostRaidTicks() { return postRaidTicks; }
    public void setPostRaidTicks(int tick) { postRaidTicks = tick; }
    public void incrementPostRaidTicks(int tick) { postRaidTicks += tick; }

    // ------ [ WAVES ]

    public boolean isBetweenWaves(int totalZombiesAlive) {
        return hasFirstWaveSpawned() && totalZombiesAlive == 0 && getRaidCooldown() > 0;
    }

    public boolean hasFirstWaveSpawned() { return currentWaveCount > 0; }

    public boolean hasMoreWaves(int numGroups, int zSignalLevel) {
        if (this.hasBonusWave(zSignalLevel)) {
            return !hasSpawnedBonusWave(numGroups);
        } else return !isFinalWave(numGroups);
    }

    public boolean isFinalWave(int numGroups) { return getCurrentWaveCount() == numGroups; }

    public boolean hasBonusWave(int zSignalLevel) { return zSignalLevel > 1; }

    public boolean hasSpawnedBonusWave(int numGroups) { return getCurrentWaveCount() > numGroups; }

    public boolean shouldSpawnBonusGroup(int totalZombiesAlive, int numGroups, int zSignalLevel) {
        return isFinalWave(numGroups) && totalZombiesAlive == 0 && this.hasBonusWave(zSignalLevel);
    }
}

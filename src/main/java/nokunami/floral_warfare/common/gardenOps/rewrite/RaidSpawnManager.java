package nokunami.floral_warfare.common.gardenOps.rewrite;

import com.google.common.collect.Maps;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import nokunami.floral_warfare.api.common.raid.IFWRaider;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.WeightedRandomSelector;
import nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup.RaidGroup;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.Set;

public class RaidSpawnManager {
    FWRaid raid;

    int cooldown;
    boolean shouldSpawn;
    private final Map<Integer, AbstractBrainMuncher> groupToLeaderMap = Maps.newHashMap();
    private final Map<Integer, Set<AbstractBrainMuncher>> groupZombieMap = Maps.newHashMap();

    public RaidSpawnManager(FWRaid raidEvent) { raid = raidEvent; }

    public void save(CompoundTag tag) { tag.putBoolean("ShouldSpawn", shouldSpawn); }
    public void load(CompoundTag tag) { shouldSpawn = tag.getBoolean("ShouldSpawn"); }

    public void tick() {
        shouldSpawn = raid.totalMobsInRaid() < raid.mobLimit();

        if (shouldSpawn) {
            if (cooldown-- == 0) {
                spawnEntity();
                cooldown = 40;
            }
        }
    }

    public <T extends Mob & IFWRaider> void spawnEntity() {
        var group = raid.attackGroup();
        if (group != null) {
            int zSignal = 0;
            int waves = raid.waves();
            int wavesTotal = raid.wavesTotal();
            var spawnPos = raid.centralSpawnPos().getRandomPos(raid.level().random, 5);
//            setWaveTime(1200);
//            setTotalWaveTime(1200);
//            raid.setTotalHealth(0);
//            DifficultyInstance difficultyinstance = raid.level().getCurrentDifficultyAt(raid.centralSpawnPos().getBlockPos());
            boolean shouldSpawnBonus = shouldSpawnBonusGroup(/*getTotalZombiesAlive()*/0, zSignal);

            WeightedRandomSelector<AbstractRaiderInstance> raiderInstance = new WeightedRandomSelector<>();
            for (AbstractRaiderInstance instance : group.getEntries()) {
                raiderInstance.add(instance, instance.getPointCost());
            }
            int baseBudget = group.getBaseBudget();
            int bonusBudget = shouldSpawnBonus ? (int) (baseBudget * group.getBonusRaidBudget()) : 0;
            int budget = getBudget(group, waves, wavesTotal, zSignal, baseBudget);
            raid.setZombieBudget(Math.max(budget + bonusBudget, baseBudget));

            int extraBudget = 0;
            while (raid.getZombieBudget() > 0) {
                var instance = raiderInstance.next(raid.level().getRandom());
                T raider = (T) instance.getEntity().create(raid.level());
                if (instance.getPointCost() <= raid.getZombieBudget() + extraBudget) {
                    if (waves >= instance.getMinWave()) {
                        instance.joinRaid(raid, wavesTotal, raider, spawnPos, false);
                        raid.setZombieBudget(Mth.clamp(raid.getZombieBudget() - instance.getPointCost(), 0, Integer.MAX_VALUE));
                    }
                } else {
                    extraBudget++;
                }
            }

//            raid.clearWaveSpawnPos();
//            incrementWaveCount(1);
//            raid.bossBar.setTotalWaves(getTotalWaves());
//            raid.bossBar.setWave(getWaveCount());
//            setTotalWaveHealth(getHealthOfLivingRaiders());
//            setWaveHealth(getHealthOfLivingRaiders());
        }
        raid.setDirty();
    }

    public boolean shouldSpawnBonusGroup(int totalZombiesAlive, int zSignalLevel) {
        return raid.isFinalWave() && totalZombiesAlive == 0 /*&& hasBonusWave(zSignalLevel)*/;
    }

    private int getBudget(RaidGroup group, int waves, int waveTotal, int zSignal, int baseBudget) {
        double raidBudgetMultiplier = group.getRaidBudgetMultiplier();
        int raidWaveMultiplier = (int) (raidBudgetMultiplier + ((double) waves / waveTotal) * (raidBudgetMultiplier * zSignal));
        return (baseBudget * raidWaveMultiplier);
    }

    public <T extends Mob & IFWRaider> void joinRaid(FWRaid raid, int wave, T raider, @Nullable BlockPos pos, boolean isRecruited) {
        boolean added = addWaveMob(raid, wave, raider, true);
        var level = raid.serverLevel();
        if (added) {
            raider.setCurrentRaid(raid);
            raider.setWave(wave);
            raider.setCanJoinRaid(true);
            raider.setTicksOutsideRaid(0);
            if (!isRecruited && pos != null) {
                raider.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
                raider.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
                raider.applyRaidBuffs(wave, false);
                raider.setOnGround(true);
                level.addFreshEntityWithPassengers(raider);
            }
        }
    }

    public <T extends Mob & IFWRaider> boolean addWaveMob(FWRaid raid, int pWave, T pRaider, boolean isRecruited) {
//        groupZombieMap.computeIfAbsent(pWave, (p_37746_) -> Sets.newHashSet());
//        Set<AbstractBrainMuncher> set = this.groupZombieMap.get(pWave);
//        AbstractBrainMuncher raider = null;
//
//        for(AbstractBrainMuncher raider1 : set) {
//            if (raider1.getUUID().equals(pRaider.getUUID())) {
//                raider = raider1;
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
//        if (isRecruited) {
//            raid.setTotalHealth(raid.getTotalHealth() + pRaider.getHealth());
//        }
//
//        raid.updateEventBar();
//        raid.setDirty();
        return true;
    }
}
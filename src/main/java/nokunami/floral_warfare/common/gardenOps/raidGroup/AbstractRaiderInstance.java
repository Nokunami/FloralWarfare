package nokunami.floral_warfare.common.gardenOps.raidGroup;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ServerLevelAccessor;
import nokunami.floral_warfare.common.entity.zombies.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;

import javax.annotation.Nullable;
import java.util.NavigableMap;
import java.util.Random;
import java.util.TreeMap;
import java.util.function.Supplier;

public class AbstractRaiderInstance {
//    public Map<AbstractBrainMuncher, Integer>
    private final EntityType<? extends AbstractBrainMuncher> entity;
    private final int pointCost;
    private final int minWave;

    public AbstractRaiderInstance(Supplier<EntityType<? extends AbstractBrainMuncher>> raider, int cost, int minWaveToAppear) {
        entity = raider.get();
        pointCost = cost;
        minWave = minWaveToAppear;
    }

    public EntityType<? extends AbstractBrainMuncher> getEntity() { return entity; }
    public int getPointCost() { return pointCost; }
    public int getMinWave() { return minWave; }

    public void joinRaid(GardenRaid raid, int wave, AbstractBrainMuncher zombie, @Nullable BlockPos pos, boolean isRecruited) {
        boolean flag = raid.addWaveMob(wave, zombie);
        if (flag) {
            zombie.setCurrentRaid(raid);
            zombie.setWave(wave);
            zombie.setCanJoinRaid(true);
            zombie.setTicksOutsideRaid(0);
            addEquipmentToZombie(zombie);
            if (!isRecruited && pos != null) {
                zombie.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
                zombie.finalizeSpawn(raid.level(), raid.level().getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
                zombie.applyRaidBuffs(wave, false);
                zombie.setOnGround(true);
                raid.level().addFreshEntityWithPassengers(zombie);
            }
        }
    }

//    public void joinRaid(TestGardenRaid raid, int wave, AbstractBrainMuncher zombie, @Nullable BlockPos pos, boolean isRecruited) {
//        boolean flag = raid.addWaveMob(wave, zombie);
//        if (flag) {
//            zombie.setCurrentTestRaid(raid);
//            zombie.setWave(wave);
//            zombie.setCanJoinRaid(true);
//            zombie.setTicksOutsideRaid(0);
//            addEquipmentToZombie(zombie);
//            if (!isRecruited && pos != null) {
//                zombie.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
//                zombie.finalizeSpawn(raid.getLevel(), raid.getLevel().getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
//                zombie.applyRaidBuffs(wave, false);
//                zombie.setOnGround(true);
//                raid.getLevel().addFreshEntityWithPassengers(zombie);
//            }
//        }
//    }

    protected void addEquipmentToZombie(AbstractBrainMuncher zombie) { }

    // Source - https://stackoverflow.com/a/6409791
// Posted by Peter Lawrey, modified by community. See post 'Timeline' for change history
// Retrieved 2026-06-17, License - CC BY-SA 3.0
    public static class RandomCollection<E> {
        private final NavigableMap<Double, E> map = new TreeMap<>();
        private final Random random;
        private double total = 0;

        public RandomCollection() {
            this(new Random());
        }

        public RandomCollection(Random random) {
            this.random = random;
        }

        public RandomCollection<E> add(double weight, E result) {
            if (weight <= 0) return this;
            total += weight;
            map.put(total, result);
            return this;
        }

        public E next() {
            double value = random.nextDouble() * total;
            return map.higherEntry(value).getValue();
        }
    }
}

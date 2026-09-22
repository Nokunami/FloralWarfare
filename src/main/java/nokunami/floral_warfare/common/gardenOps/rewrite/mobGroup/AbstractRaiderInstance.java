package nokunami.floral_warfare.common.gardenOps.rewrite.mobGroup;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import nokunami.floral_warfare.api.common.raid.IFWRaider;
import nokunami.floral_warfare.common.entity.zombies.entity.AbstractBrainMuncher;
import nokunami.floral_warfare.common.gardenOps.GardenRaid;
import nokunami.floral_warfare.common.gardenOps.rewrite.FWRaid;

import javax.annotation.Nullable;
import java.util.NavigableMap;
import java.util.Random;
import java.util.TreeMap;
import java.util.function.Supplier;

public abstract class AbstractRaiderInstance {
    private final Supplier<? extends EntityType<? extends AbstractBrainMuncher>> entity;
    private final int pointCost;
    private final int minWave;

    public AbstractRaiderInstance(Supplier<? extends EntityType<? extends AbstractBrainMuncher>> raider, int cost, int minWaveToAppear) {
        entity = raider;
        pointCost = cost;
        minWave = minWaveToAppear;
    }

    public EntityType<?> getEntity() { return entity.get(); }
    public int getPointCost() { return pointCost; }
    public int getMinWave() { return minWave; }

    public <T extends Mob & IFWRaider> void joinRaid(FWRaid raid, int wave, T raider, @Nullable BlockPos pos, boolean isRecruited) {
        boolean flag = raid.addWaveMob(wave, raider);
        if (flag) {
            raider.setCurrentRaid(raid);
            raider.setWave(wave);
            raider.setCanJoinRaid(true);
            raider.setTicksOutsideRaid(0);
            addEquipmentToZombie(raider);
            if (!isRecruited && pos != null) {
                raider.setPos((double)pos.getX() + 0.5D, (double)pos.getY() + 1.0D, (double)pos.getZ() + 0.5D);
                raider.finalizeSpawn(raid.serverLevel(), raid.level().getCurrentDifficultyAt(pos), MobSpawnType.EVENT, null, null);
                raider.applyRaidBuffs(wave, false);
                raider.setOnGround(true);
                raid.serverLevel().addFreshEntityWithPassengers(raider);
            }
        }
    }

    protected abstract <T extends Mob & IFWRaider> void addEquipmentToZombie(T zombie);
}
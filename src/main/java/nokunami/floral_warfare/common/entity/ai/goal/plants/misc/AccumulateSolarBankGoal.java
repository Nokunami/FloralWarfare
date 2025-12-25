package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISolarPower;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class AccumulateSolarBankGoal<T extends BasePlant & ISolarPower> extends Goal {
    private final T plant;
    private final int defaultTick;

    public AccumulateSolarBankGoal(T plant) {
        this(plant, 1200);
    }

    public AccumulateSolarBankGoal(T plant, int tick) {
        this.plant = plant;
        defaultTick = tick;
    }

    @Override
    public boolean canUse() {
        boolean use = plant.level().isDay() && plant.isPlantAlive() && plant.getSolarBank() < plant.getMaxSolarBank();
//        if (plant instanceof ISunProducer sun) return use && sun.isProducingSun();
//        return use && (!(plant instanceof ISunProducer sun) || (sun.isProducingSun() || sun.pauseSunProduction()));
        return use && !plant.pauseSolarGeneration();
    }

    @Override
    public void tick() {
        Level level = plant.level();
        if (level.isDay() && !level.isRaining() && !level.isThundering()) {
            if (plant.getAccumulateTick() <= 0) {
                plant.setSolarBank(plant.getSolarBank() + 1);
                plant.sendParticlesEvent();
            }
            plant.setAccumulateTick(plant.getAccumulateTick() < 0 ? defaultTick : plant.getAccumulateTick() - 1);
        }
    }
}

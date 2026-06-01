package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ISolarPower;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class AccumulateSolarBankGoal<T extends BasePlant & ISolarPower> extends Goal {
    private final T plant;

    public AccumulateSolarBankGoal(T solarAccumulator) { plant = solarAccumulator; }

    @Override
    public boolean canUse() {
        boolean use = plant.level().isDay() && plant.isPlantAlive() && plant.getBank().shouldAccumulate();
        return use && !plant.pauseSolarGeneration();
    }

    @Override
    public void tick() {
        Level level = plant.level();
        if (level.isDay() && !level.isRaining() && !level.isThundering()) {
            if (plant.getBank().getAccumulateTick() == 0) {
                plant.getBank().addSolarBank(1);
                plant.broadcastSyncedActionsEvent(10);
            }
            plant.getBank().tickAccumulation(1);
        }
    }
}
package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.ISolarBank;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class AccumulateSolarBankGoal<T extends AbstractPlant & ISolarBank> extends Goal {
    private final T plant;
    private final Level level;

    public AccumulateSolarBankGoal(T plant) {
        this.plant = plant;
        this.level = plant.level();
    }

    @Override
    public boolean canUse() {
        return plant.level().isDay() && plant.isPlantAlive();
    }

    @Override
    public void tick() {
        if (level.isDay() && !level.isRaining() && !level.isThundering() && plant.tickCount % 1200 == 0) {
            plant.setSolarBank(plant.getSolarBank() + 1);
            plant.sendParticlesEvent();
        }
//            plant.canSleep(solarBank.getSolarBank() <= 0);
    }
}

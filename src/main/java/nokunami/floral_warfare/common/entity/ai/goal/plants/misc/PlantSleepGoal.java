package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class PlantSleepGoal extends Goal {
    private final BasePlant plant;
    private final boolean isInterruptable;

    public PlantSleepGoal(BasePlant plant, boolean isInterruptable) {
        this.plant = plant;
        this.isInterruptable = isInterruptable;
    }

    @Override
    public boolean isInterruptable() { return isInterruptable; }

    @Override
    public boolean canUse() { return plant.sleepingConditions(); }

    @Override
    public void start() { plant.setPlantSleeping(true); }

    @Override
    public void stop() { plant.setPlantSleeping(false); }

//    @Override
//    public void tick() {
////        plant.shouldPlantSleep(sleepsAtDay() || sleepsAtNight());
//        plant.setSleepingPos(plant.getOnPos());
//        plant.shouldPlantSleep(plant.sleepingConditions());
//    }
}
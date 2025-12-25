package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import static nokunami.floral_warfare.common.entity.ai.PlantSleepingState.UNABLE_TO_SLEEP;

public class PlantSleepGoal extends Goal {
    private final BasePlant plant;
//    private final Level level;
    private final boolean isInterruptable;

    public PlantSleepGoal(BasePlant plant, boolean isInterruptable) {
        this.plant = plant;
//        this.level = plant.level();
        this.isInterruptable = isInterruptable;
    }

    @Override
    public boolean isInterruptable() {
        return isInterruptable;
    }

    @Override
    public boolean canUse() {
        return !plant.isCaffeinated() && plant.isPlantAlive() && !plant.isSleepState(UNABLE_TO_SLEEP);
    }

    @Override
    public void tick() {
//        plant.shouldPlantSleep(sleepsAtDay() || sleepsAtNight());
        plant.shouldPlantSleep(plant.sleepingConditions());
    }

//    public boolean sleepsAtDay() {
//        return plant.getType().is(FWTags.SLEEPS_AT_DAY) && level.isDay() && !plant.isSleepState(UNABLE_TO_SLEEP);
//    }
//
//    public boolean sleepsAtNight() {
//        return (plant.getType().is(FWTags.SLEEPS_AT_NIGHT) && (level.isNight() || level.isRaining() || level.isThundering()) && !plant.isSleepState(UNABLE_TO_SLEEP));
//    }
}
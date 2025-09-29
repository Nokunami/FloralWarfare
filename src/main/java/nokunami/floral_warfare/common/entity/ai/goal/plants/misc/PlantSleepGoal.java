package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.ai.PlantSleepingTime;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;

public class PlantSleepGoal extends Goal {
    private final AbstractPlant plant;
    private final Level level;
    private final boolean isInterruptable;

    public PlantSleepGoal(AbstractPlant plant, boolean isInterruptable) {
        this.plant = plant;
        this.level = plant.level();
        this.isInterruptable = isInterruptable;
    }

    @Override
    public boolean isInterruptable() {
        return isInterruptable;
    }

    @Override
    public boolean canUse() {
        return !plant.isCaffeinated() && plant.isPlantAlive();
    }

    @Override
    public void tick() {
        plant.shouldPlantSleep(sleepsAtDay() || sleepsAtNight());
    }

    public boolean sleepsAtDay() {
        return plant.getSleepingTime().equals(PlantSleepingTime.DAY) || plant.getType().is(FWTags.SLEEPS_AT_DAY) && level.isDay() && plant.canSleep;
    }

    public boolean sleepsAtNight() {
        return plant.getSleepingTime().equals(PlantSleepingTime.NIGHT) || plant.getType().is(FWTags.SLEEPS_AT_NIGHT) && (level.isNight() || level.isRaining() || level.isThundering()) && plant.canSleep;
    }
}
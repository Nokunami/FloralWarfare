package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.plantTypes.ISleepingPlant;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public class PlantSleepGoal<T extends LivingEntity & ISleepingPlant> extends Goal {
    private final T mob;
    private final boolean interruptable;

    public PlantSleepGoal(T eeper, boolean isInterruptable) {
        mob = eeper;
        interruptable = isInterruptable;
    }

    @Override public boolean isInterruptable() { return interruptable; }
    @Override public boolean canUse() {
        boolean mitosis = mob instanceof AbstractPlant plant && plant.isInMitosisState() && plant.getAge() != plant.getMitosisAgeLimit(0);
        return mob.sleepingConditions() || mitosis;
    }

    @Override public void start() { mob.onSleepStart(); }
    @Override public void stop() { mob.onSleepStop(); }
}
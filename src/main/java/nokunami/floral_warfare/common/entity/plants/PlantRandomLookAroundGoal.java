package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;

public class PlantRandomLookAroundGoal extends RandomLookAroundGoal {
    private final BasePlant plant;

    public PlantRandomLookAroundGoal(BasePlant pMob) {
        super(pMob);
        plant = pMob;
    }

    @Override
    public boolean canUse() {
        return !plant.hasPlantPose(PlantPose.SPAWN) && !plant.isPlantSleeping() && !plant.isAct() && !plant.getMood(IS_DEPRESSED) && super.canUse();
    }
}

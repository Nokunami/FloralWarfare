package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.client.render.EmotionUtils;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

public class CheerUpNearbyPlantsGoal extends Goal {
    private final BasePlant plant;

    public CheerUpNearbyPlantsGoal(BasePlant plant) {
        this.plant = plant;
    }

    @Override
    public boolean canUse() {
        return plant.canPerformActions()
//                && EmotionUtils.getPlantPersonality(plant).equals(PlantPersonality.CHEERFUL)
                && plant.getRawPersonality().isCheerful()
                && EmotionUtils.isFeelingHappy(plant)
                && plant.getType().is(FWTags.CHEER_UP_OTHERS)
                && !plant.getNearbyPlants(8).isEmpty();
    }

    @Override
    public void start() {
        plant.sendAnimEvent(4);
        for (BasePlant otherPlants : plant.getNearbyPlants(8)) {
            otherPlants.addMorale(2 + plant.getMorale()/100, MoraleEventType.EXTRINSIC);
            if (plant.level().random.nextIntBetweenInclusive(0, 50) == 25)
                plant.heal(1);
        }
    }
}

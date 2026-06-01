package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.EmotionUtils;
import nokunami.floral_warfare.common.entity.MoraleEventType;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.tag.FWEntityTypeTags;

public class CheerUpNearbyPlantsGoal extends Goal {
    private final BasePlant plant;

    public CheerUpNearbyPlantsGoal(BasePlant plant) {
        this.plant = plant;
    }

    @Override
    public boolean canUse() {
        return plant.canPerformActions()
                && plant.getRawPersonality().isCheerful()
                && EmotionUtils.isFeelingHappy(plant)
                && plant.getType().is(FWEntityTypeTags.CHEER_UP_OTHERS)
                && !plant.getNearbyPlants(8).isEmpty();
    }

    @Override
    public void start() {
        plant.broadcastAnimEvent(4);
        for (AbstractPlant otherPlants : plant.getNearbyPlants(8)) {
            if (otherPlants instanceof BasePlant basePlant) {
                basePlant.addMorale(2 + plant.getMorale()/100, MoraleEventType.EXTRINSIC);
                if (plant.level().random.nextIntBetweenInclusive(0, 50) == 25)
                    plant.heal(1);
            }
        }
    }
}

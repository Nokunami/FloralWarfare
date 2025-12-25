package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import static nokunami.floral_warfare.common.entity.ai.PlantMood.IS_DEPRESSED;

public class PlantLookAtPlayerGoal extends LookAtPlayerGoal {
    private final BasePlant plant;

    public PlantLookAtPlayerGoal(BasePlant pMob, float pLookDistance) {
        super(pMob, Player.class, pLookDistance);
        plant = pMob;
    }

    @Override
    public boolean canUse() {
        boolean act = plant.canPerformActions();
        return act && !plant.getMood(IS_DEPRESSED) && super.canUse();
    }
}

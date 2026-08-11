package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.newPlantNearestTargetGoal;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig.newdefaultAttackPlant;

public abstract class AbstractLobbingPlant extends AbstractRangedPlant {

    public AbstractLobbingPlant(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

    @Override
    public void targetingGoals() {
//        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
//                .setHorizontalRange(getFollowRange() / 2)));
        targetSelector.addGoal(5, new newPlantNearestTargetGoal<>(this, newdefaultAttackPlant(this)
                .setVerticalRange(getFollowRange() / 2)));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override public void syncedActions(int id) {
        blink(10);
        super.syncedActions(id);
    }
}
package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.RangeAttackActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.DefendGardenerGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantCombatMovementGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtByGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.PlantOwnerHurtGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.CustomNearestTargetGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.targeting.TargetGoalConfig;

public abstract class AbstractLobbingPlant extends AbstractRangedPlant {

    public AbstractLobbingPlant(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(1, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
//        targetSelector.addGoal(5, new PlantNearestTargetGoal(this, getFollowRange() / 2));
//        targetSelector.addGoal(5, new PlantNearestTargetGoal<>(this, targetGoalProperties()
//                .setHorizontalRange(getFollowRange() / 2)));
        targetSelector.addGoal(5, new CustomNearestTargetGoal<>(this, TargetGoalConfig.defaultAttackPlant(this)
                .setHorizontalRange(getFollowRange() / 2)));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new RangeAttackActionGoal<>(this));
        goalSelector.addGoal(1, new PlantCombatMovementGoal(this, 16));
    }

    @Override public void syncedActions(int id) {
        blink(10);
        super.syncedActions(id);
    }
}
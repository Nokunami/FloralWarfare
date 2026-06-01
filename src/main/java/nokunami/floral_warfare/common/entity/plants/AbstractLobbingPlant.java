package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.*;

public abstract class AbstractLobbingPlant extends AbstractRangedPlant {

    public AbstractLobbingPlant(EntityType<? extends AbstractLobbingPlant> type, Level level) { super(type, level); }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(1, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
        targetSelector.addGoal(5, new PlantNearestTargetGoal(this, getFollowRange() / 2));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantAttackGoal<>(this));
        goalSelector.addGoal(1, new PlantCombatMovementGoal(this, 8));
    }

    @Override public void syncedActions(int id) {
        blink(10);
        super.syncedActions(id);
    }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig(this)
                .actStatus(true)
                ;
    }
}
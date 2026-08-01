package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantActionGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.CombatMovementGoal;

import static nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties.defaultPlant;

public abstract class AbstractRangedPlant extends BasePlant {

    public AbstractRangedPlant(EntityType<? extends AbstractRangedPlant> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        attackingGoals();
    }

    public void attackingGoals() { goalSelector.addGoal(0, new PlantActionGoal<>(this)); }

    @Override public void personalityGoals() { }

    @Override
    public void movementGoals() {
        super.movementGoals();
        goalSelector.addGoal(1, new CombatMovementGoal<>(this, defaultPlant(8)));
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .onGoalTick(mob -> {
                    if (getTarget() != null)
                        getLookControl().setLookAt(getTarget());
                })
                .actionPredicate(DefaultActionPredicates.attackingPlant)
                ;
    }

    @Override public void performAction(double damage) { broadcastSyncedActionsEvent(); }
}
package nokunami.floral_warfare.common.entity.plants;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionProperties;
import nokunami.floral_warfare.common.entity.ai.goal.plants.attack.PlantRangedAttackGoal;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.*;

public abstract class AbstractLobbingPlant extends AbstractRangedPlant {

    public AbstractLobbingPlant(EntityType<? extends AbstractLobbingPlant> type, Level level) {
        super(type, level);
    }

    @Override
    public void targetingGoals() {
        targetSelector.addGoal(0, new PlantOwnerHurtByGoal(this));
        targetSelector.addGoal(1, new PlantOwnerHurtGoal(this));
        targetSelector.addGoal(3, new DefendGardenerGoal(this));
        targetSelector.addGoal(4, (new HurtByTargetGoal(this)).setAlertOthers());
        targetSelector.addGoal(5, new PlantDefendAttackGoal(this, getFollowRange() / 2));
        targetSelector.addGoal(6, new ResetUniversalAngerTargetGoal<>(this, true));
    }

    @Override
    public void attackingGoals() {
        goalSelector.addGoal(0, new PlantRangedAttackGoal<>(this, true));
        goalSelector.addGoal(1, new StrafeFromDangerGoal(this, 8));
    }

//    @Override
//    public void tick() {
//        super.tick();
//        if (getTarget() != null) {
//            setCustomName(Component.literal(String.valueOf(getTarget().distanceTo(this))));
//        }
//    }

    @Override
    public void syncedActions() {
        blink(10);
    }

    @Override
    public void postAttack() {
    }

    @Override
    public ActionProperties actConfig() {
        return new ActionProperties()
                .actStatus(true)
                .actionDelay(40);
    }
}

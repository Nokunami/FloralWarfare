package nokunami.floral_warfare.common.entity.plants.basic.appease;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.api.common.ai.action.DefaultActionPredicates;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.plants.PlantActionGoal;
import nokunami.floral_warfare.common.entity.plants.PlantPartEntity;
import nokunami.floral_warfare.common.registries.FWSounds;

import static nokunami.floral_warfare.common.entity.projectile.straight.PeaProjectile.defaultPea;

public class AbstractPeaHead extends PlantPartEntity {
    public int peaType = 0;

    public AbstractPeaHead(EntityType<? extends AbstractPeaHead> type, Level level) { super(type, level); }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        attackGoals();
    }

    public void attackGoals() {
        goalSelector.addGoal(0, new PlantActionGoal<>(this));
    }

    @Override
    public void preAction() {
        super.preAction();
        broadcastSyncedActionsEvent();
    }

    @Override public void performAction(double damage) { defaultPea(this, level(), damage); }

    @Override
    public void syncedActions(int id) {
        blink(5);
    }

    @Override
    public ActionConfig actConfig() {
        return new ActionConfig()
                .action(27, 5, 5)
                .actionPredicate(DefaultActionPredicates.attackingPlant)
//                .onGoalTick(mob -> LookAction.lookAt(this, mob))
                .onGoalTick(mob -> {
                    if (getTarget() != null)
                        getLookControl().setLookAt(getTarget());
                })
                ;
    }

    public int getPeaType() { return peaType; }
    public void setPeaType(int peaType) { this.peaType = peaType; }

    @Override
    public void playAttackSound() {
        SoundEvent shoot = FWSounds.THROW.get();
        if (getPeaType() >= 1) shoot = FWSounds.SHOOT_FIRE_PEA.get();
        if (getPeaType() <= -1) shoot = FWSounds.SHOOT_SNOW_PEA.get();
        playSound(shoot, 2.0F, (getRandom().nextFloat() - getRandom().nextFloat()) * 0.2F + 1.0F);
    }
}
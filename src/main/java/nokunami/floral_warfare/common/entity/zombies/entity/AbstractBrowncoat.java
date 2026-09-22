package nokunami.floral_warfare.common.entity.zombies.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.ActionConfig;
import nokunami.floral_warfare.common.entity.ai.goal.zombies.UseShieldGoal;
import nokunami.floral_warfare.common.registries.FWDamageTypes;

import static nokunami.floral_warfare.api.util.BuffUtil.buffUtil;
import static nokunami.floral_warfare.api.util.MobUtil.*;
import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class AbstractBrowncoat extends AbstractBrainMuncher {

    public AbstractBrowncoat(EntityType<? extends AbstractBrainMuncher> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public void attackingGoals() {
        super.attackingGoals();
        goalSelector.addGoal(1, new UseShieldGoal<>(this));
    }

    @Override
    public void sayBrains(int tick) {
        super.sayBrains(tick);
    }

    @Override
    public ActionConfig actConfig() {
        return super.actConfig()
                .action(30, 13, 10)
                .onGoalTick(mob -> {
                    var target = getTarget();
                    setAct(target != null && isWithinMeleeAttackRange(target));
                })
                .actionPredicate(((mob, goal) -> isAlive() || getAttackState() != 0))
                .shouldAlwaysTick((mob, goal) -> getActTick() <= getDefaultDelay())
                .shouldDecrementTick((mob, goal) -> goal.defaultTickAction() || goal.isAnimStarted)
                ;
    }

    @Override public void preAction() {
        if (getAttackState() == 0) setAttackState(1);
    }

    @Override
    public void performAction(double damage) {
        var target = getTarget();
        var i = getAttackState();
        boolean validScareNOT = target == null || !isWithinMeleeAttackRange(target);
        if (!validScareNOT) {
            customHurt(target, FWDamageTypes.ZOMBIE_EAT, this, (float) damage);
            setAttackState(i == 1 ? 2 : i == 2 ? 3 : 2);
            broadcastAnimEvent(9, false);
        }
        if (validScareNOT) setAttackState(4);
        else setRepeats(1);
    }

    @Override
    public void resetAction() {
        setAttackState(0);
    }
}
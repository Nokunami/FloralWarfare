package nokunami.floral_warfare.common.entity.ai.goal.zombies;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraftforge.common.ToolActions;
import nokunami.floral_warfare.api.common.ai.IFWAction;

import java.util.function.Predicate;

public class UseShieldGoal<T extends Mob & IFWAction> extends Goal {
    T mob;
    Predicate<T> shieldPredicate = e -> !e.isAct() && e.isAlive() && e.isAggressive();

    public UseShieldGoal(T shieldingMob) { mob = shieldingMob; }

    public UseShieldGoal<T> setPredicate(Predicate<T> predicate) { shieldPredicate = predicate; return this; }

    @Override public boolean canUse() { return shieldPredicate.test(mob) && mob.getOffhandItem().canPerformAction(ToolActions.SHIELD_BLOCK); }

    @Override
    public void start() {
        var shieldStack = mob.getOffhandItem();
        if (!shieldStack.isEmpty() && mob.getOffhandItem().canPerformAction(ToolActions.SHIELD_BLOCK)) {
            mob.startUsingItem(InteractionHand.OFF_HAND);
        }
    }

    @Override
    public void tick() {
        if (mob.getTarget() != null)
            mob.getLookControl().setLookAt(mob.getTarget());
    }

    @Override public void stop() { mob.stopUsingItem(); }
}
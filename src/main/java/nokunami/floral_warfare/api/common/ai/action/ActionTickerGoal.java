package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.ai.IFWAction;

import java.util.EnumSet;

public abstract class ActionTickerGoal<T extends Mob & IFWAction> extends Goal {
    T mob;

    public ActionTickerGoal(T actionMob) { this(actionMob, true); }
    public ActionTickerGoal(T actionMob, boolean look) {
        mob = actionMob;
        if (look) setFlags(EnumSet.of(Goal.Flag.LOOK));
    }

//    @Override public boolean canUse() { return mob.shouldTickAction(); }

//    @Override public void start() { mob.actConfig().onStartGoal(mob); }
//    @Override public void stop() { mob.actConfig().onStopGoal(mob); }

//    @Override public boolean requiresUpdateEveryTick() { return mob.updatesEveryTick(); }

    @Override public void tick() {
//        mob.actConfig().onTickGoal(mob);
//        mob.actionManager().tickActions(this, adjustedTickDelay((int) mob.getActionSpeed()));
    }
}

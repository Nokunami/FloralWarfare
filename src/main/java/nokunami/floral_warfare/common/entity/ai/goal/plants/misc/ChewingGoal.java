package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.plantTypes.IChomper;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class ChewingGoal<T extends BasePlant & IChomper> extends Goal {
    T chomper;

    public ChewingGoal(T chewingPlant) { chomper = chewingPlant; }

    @Override public boolean canUse() { return chomper.canPerformActions() && chomper.getChewingTime() > 0; }

    @Override public void stop() {
        chomper.setChompState(0);
        chomper.onChewingFinish();
        chomper.setEatTarget(false);
    }

    @Override public boolean requiresUpdateEveryTick() { return chomper.getChewingTime() > 0; }

    @Override public void tick() {
        chomper.setChewingTime((float) Math.max(chomper.getChewingTime() - chomper.getActionSpeed(), 0));
        if (chomper.getChewingTime() <= chomper.getFinishedChewingTime())
            chomper.setChompState(4);
    }
}
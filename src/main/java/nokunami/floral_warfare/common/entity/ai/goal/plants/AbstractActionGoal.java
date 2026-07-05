package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.common.IPlantAction;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

public abstract class AbstractActionGoal<T extends AbstractPlant & IPlantAction> extends Goal {
    public T plant;
    public boolean isAnimStarted;
    public boolean isActionPerformed;
    public boolean aggressive;

    public AbstractActionGoal(T actionPlant) { plant = actionPlant; }

    @Override public boolean canUse() { return plant.actConfig().goalPredicate().test(plant) || isActionPerformed; }

    @Override public void start() {
        isAnimStarted = false;
        isActionPerformed = false;
        plant.setActTick(plant.getDefaultDelay());
        plant.setAggressive(aggressive);
        plant.startAction();
    }
    @Override public void stop() {
        isAnimStarted = false;
        isActionPerformed = false;
        plant.setActTick(plant.getDefaultDelay());
        plant.setAggressive(false);
        plant.setAct(false);
        plant.stopAction();
    }

    public void tick() {
        double i = plant.getActTick();
        double i1 = plant.getActTick();
        double i2 = plant.getActTick();
        plant.setAct(plant.actConfig().actionState());
        if (shouldTickAction()) tickAct();
        if (timeToStartAnim()) preAction();
        if (timeToPerformAction()) performAction();
        if (timeToTickPostAction()) postAction();
        if (timeToResetCycle()) resetCycle();
    }

    protected void tickAct() { plant.setActTick(plant.getActTick() - getActionSpeed()); }
    protected void preAction() {
        plant.actConfig().preAction().action(plant);
        plant.preAction();
        isAnimStarted = true;
    }
    protected void performAction() {
        plant.playAttackSound();
        plant.performAction(plant.getAttackDamage());
        isActionPerformed = true;
    }
    protected void postAction() {
        plant.actConfig().postAction().action(plant);
        plant.postActionTick();
    }
    protected void resetCycle() {
        plant.setActTick(plant.getDefaultDelay());
        plant.resetAction();
        isAnimStarted = false;
        isActionPerformed = false;
    }

    public boolean shouldTickAction() { return plant.actConfig().goalPredicate().test(plant); }
    public boolean timeToStartAnim() { return plant.getActTick() <= plant.getStartAnimDelay() && !isAnimStarted; }
    public boolean timeToPerformAction() { return plant.getActTick() <= plant.getPostAnimDelay() && !isActionPerformed; }
    public boolean timeToTickPostAction() { return plant.getActTick() <= plant.getPostAnimDelay(); }
    public boolean timeToResetCycle() { return plant.getActTick() <= 0; }

    public float getActionSpeed() { return (float) (plant.getActionSpeed() * (requiresUpdateEveryTick() ? 1 : 2)); }

    public int adjustedTickDelay(int adjustment) { return requiresUpdateEveryTick() ? adjustment : reducedTickDelay(adjustment); }
    public static int reducedTickDelay(int reduction) { return Mth.positiveCeilDiv(reduction, 2); }

    public void setAggressive(boolean shouldBeAggressive) { aggressive = shouldBeAggressive; }
}
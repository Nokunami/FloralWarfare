package nokunami.floral_warfare.common.entity.ai.goal;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.api.ActionInterval;
import nokunami.floral_warfare.api.ActionRange;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.api.common.ai.IFWAction;
import nokunami.floral_warfare.common.entity.ActionConfig;

public abstract class AbstractActionGoal<T extends Mob & IFWAction> extends Goal {
    public T entity;
    public boolean isAnimStarted;
    public boolean isActionPerformed;
    public boolean aggressive;
    private int defaultRepeats;
    private final ActionConfig config;

    public AbstractActionGoal(T actionEntity) {
        entity = actionEntity;
        config = entity.actConfig();
    }

    @Override public boolean canUse() { return config().canUseGoal(entity, this) || defaultCanUse(); }
    public boolean defaultCanUse() { return isAnimStarted || isActionPerformed; }
    @Override public boolean requiresUpdateEveryTick() { return config().shouldUpdateEveryTick(entity, this); }

    @Override public void start() {
        entity.setActionStateIf(ActionState.STARTING);
        isAnimStarted = false;
        isActionPerformed = false;
        defaultRepeats = config().repeatAmount(entity);
        entity.setActTick(getInterval());
        if (resetRepeats()) entity.setRepeats(defaultRepeats);
        entity.setAggressive(aggressive);
        entity.startAction();
    }
    @Override public void stop() {
        entity.setActionStateIf(ActionState.NONE);
        isAnimStarted = false;
        isActionPerformed = false;
        entity.setActTick(getInterval());
        if (resetRepeats()) entity.setRepeats(defaultRepeats);
        entity.setAggressive(false);
        entity.setAct(false);
        entity.stopAction();
    }

    public void tick() {
        double i = entity.getActTick();
        entity.setAct(config().actState());
        if (config().goalTick() != null)
            config().tickGoal(entity);
        if (shouldTickAction()) {
            tickAct();
            if (timeToStartAnim()) preAction();
            if (timeToPerformAction()) performAction();
            if (timeToTickPostAction()) postAction();
            if (timeToResetCycle()) resetCycle();
        }
    }

    protected ActionConfig config() { return config; }
    protected ActionInterval getActionInterval() { return config().intervalSupplier().get(entity); }
    protected ActionRange getRange() { return config().rangeSupplier().get(entity); }
    protected int getInterval() { return getActionInterval().interval(); }
    protected int getPreDelay() { return getActionInterval().preAction(); }
    protected int getPostDelay() { return getActionInterval().postAction(); }
    protected int getStartAnimationDelay() { return getPreDelay() + getPostDelay(); }
    protected boolean resetRepeats() { return config().resetRepeats(entity) || entity.getRepeats() <= 0; }

    protected void tickAct() { entity.setActTick(entity.getActTick() - getActionSpeed()); }
    protected void preAction() {
        entity.setActionStateIf(ActionState.PRE_ACTION);
        entity.preAction();
        isAnimStarted = true;
    }
    protected void performAction() {
        entity.setActionStateIf(ActionState.PERFORM_ACTION);
        entity.decrementRepeat();
        entity.playAttackSound();
        entity.performAction(entity.getAttackDamage());
        isActionPerformed = true;
    }
    protected void postAction() {
        entity.setActionStateIf(ActionState.POST_ACTION);
        entity.postActionTick();
        if (entity.getRepeats() > 0) {
            isAnimStarted = !entity.repeatActionAnim();
            isActionPerformed = false;
            entity.setActTick(getStartAnimationDelay());
        }
    }
    protected void resetCycle() {
        entity.setActionStateIf(ActionState.RESETTING);
        entity.setActTick(getInterval());
        isAnimStarted = false;
        isActionPerformed = false;
        defaultRepeats = config().repeatAmount(entity);
        if (resetRepeats()) entity.setRepeats(defaultRepeats);
        entity.resetAction();
    }

    public boolean shouldTickAction() { return config().decrementTickAct(entity, this); }
    public boolean defaultTickAction() { return config().canUseGoal(entity, this) || isAnimStarted || isActionPerformed; }
    public boolean timeToStartAnim() { return (entity.getActTick() <= getStartAnimationDelay()) && !isAnimStarted; }
    public boolean timeToPerformAction() { return entity.getActTick() <= getPostDelay() && !isActionPerformed; }
    public boolean timeToTickPostAction() { return entity.getActTick() <= getPostDelay(); }
    public boolean timeToResetCycle() { return entity.getActTick() <= 0; }

    public float getActionSpeed() { return (float) entity.getActionSpeed() *(requiresUpdateEveryTick() ? 1 : 2); }

    public void setAggressive(boolean shouldBeAggressive) { aggressive = shouldBeAggressive; }
}
package nokunami.floral_warfare.api.common.ai;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import nokunami.floral_warfare.api.ActionState;
import nokunami.floral_warfare.common.entity.ActionConfig;

public interface IFWAction {

    private Mob actionSelf() { return (Mob) this; }

    double getAttackDamage();
    double getActionSpeed();
    double getFollowRange();

    void playAttackSound();

    boolean isAct();
    void setAct(boolean b);

    float getActTick();
    void setActTick(float tick);

    int getRepeats();
    void setRepeats(int tick);
    default void decrementRepeat() { setRepeats(getRepeats() - 1); }

    ActionState getActionState();
    void setActionState(ActionState state);
    default void setActionStateIf(ActionState state) { if (!getActionState().is(state)) setActionState(state); }

    /**
     * Configuration for goal actions.
     */
    default ActionConfig actConfig() { return new ActionConfig(); }

    default boolean repeatActionAnim() { return actConfig().repeatAnim(); }

    default int getDefaultDelay() { return Math.max(actConfig().actionInterval(actionSelf()).interval(), getStartAnimDelay()); }

    default int getStartAnimDelay() { return getPreAnimDelay() + getPostAnimDelay(); }
    default int getPreAnimDelay() { return actConfig().actionInterval(actionSelf()).preAction(); }
    default int getPostAnimDelay() { return actConfig().actionInterval(actionSelf()).postAction(); }

    // ----- [STATUS]

    // ----- [FUNCTIONS]

    /**
     * Fires when the goal starts
     */
    default void startAction() { }

    /**
     * Fires when the goal ends
     */
    default void stopAction() { }

    /**
     * Fires when the animation starts.
     */
    default void preAction() { }

    /**
     * Fires when the specified {@link IFWAction#getStartAnimDelay()} has been reached.
     */
    default void performAction(double damage) { }

    /**
     * Ticks after {@link IFWAction#performAction(double)} fires. (won't work if post delay is 0)
     */
    default void postActionTick() { }

    /**
     * Fires when at the end of a action cycle.
     */
    default void resetAction() { }

//    default boolean shouldTickAction() { return actionManager().shouldTick(); }
//    default boolean updatesEveryTick() { return actionManager().updatesEveryTick(); }

//    @Deprecated default ActionManager actionManager() { return new ActionManager(this); }

//    @Deprecated default List<AbstractAction<?>> actions() { return List.of(); }

    default void saveFWAction(CompoundTag tag) {
        tag.putBoolean("Act", isAct());
        tag.putFloat("ActTick", getActTick());
        tag.putInt("Repeats", getRepeats());
    }
    default void loadFWAction(CompoundTag tag) {
        setAct(tag.getBoolean("Act"));
        setActTick(tag.getFloat("ActTick"));
        setRepeats(tag.getInt("Repeats"));
    }
}

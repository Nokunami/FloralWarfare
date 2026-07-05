package nokunami.floral_warfare.api.common;

import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.common.entity.ActionConfig;

public interface IPlantAction {

    boolean isAct();
    void setAct(boolean b);

    float getActTick();
    void setActTick(float tick);

    /**
     * Configuration for goal actions.
     */
    ActionConfig actConfig();

    default boolean repeatActionAnim() { return actConfig().repeatAnim(); }

    default int getDefaultDelay() { return getStartAnimDelay() > actConfig().actionInterval() ? getStartAnimDelay() + 2 : actConfig().actionInterval(); }
//    default int getDefaultDelay() { return actConfig().actionInterval(); }

    default int getStartAnimDelay() { return getPreAnimDelay() + getPostAnimDelay(); }
    default int getPreAnimDelay() { return actConfig().preActionDelay(); }
    default int getPostAnimDelay() { return actConfig().postActionDelay(); }

    // ----- [STATUS]

    /**
     * @param target used for attacking actions
     * @return Whether goal should run
     */
    @Deprecated default boolean canUseActionGoal(Entity target) { return false; }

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
    void preAction();

    /**
     * Fires when the specified {@link IPlantAction#getStartAnimDelay()} has been reached.
     */
    void performAction(double damage);

    /**
     * Ticks after {@link IPlantAction#performAction(double)} fires. (won't work if post delay is 0)
     */
    void postActionTick();

    /**
     * Fires when at the end of a action cycle.
     */
    void resetAction();
}

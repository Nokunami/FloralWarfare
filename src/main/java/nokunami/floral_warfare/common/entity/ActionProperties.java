package nokunami.floral_warfare.common.entity;

public class ActionProperties {
    private int animDelay = 0;
    private boolean actionState = false;
    private boolean repeatAnimation = true;
    private int minActDelay = 28;
    private int maxActDelay = 32;
    private int actInterval = 0;
    private int defaultActTick = 32;

    public int animDelay() { return animDelay; }
    public boolean actionState() { return actionState; }
    public boolean repeatAnim() { return repeatAnimation; }
    public int getMinActDelay() { return minActDelay; }
    public int getMaxActSpeed() { return maxActDelay; }
    public int getActInterval() { return actInterval; }
    public int getDefaultActTick() { return defaultActTick; }


    /**
     * <p>When should the animation play in ticks..<p/>
     */
    public ActionProperties animDelay(int tick) {
        animDelay = tick;
        return this;
    }

    /**
     * <p>Sets the Act Status whilest performing action, useful for animations and texture swaping.<p/>
     */
    public ActionProperties actStatus(boolean config) {
        actionState = config;
        return this;
    }

    /**
     * <p>Whether to repeat the attack animation or not, only applies to burst attacks.<p/>
     */
    public ActionProperties repeat(boolean repeat) {
        repeatAnimation = repeat;
        return this;
    }

    /**
     * @param defaultDelay Sets the default action delay.
     * @param min Sets the minimum action delay.
     * @param max Sets the maximum action delay.
     */
    public ActionProperties actionDelay(int defaultDelay, int min, int max) {
        minActDelay = min;
        maxActDelay = max;
        defaultActTick = defaultDelay;
        return this;
    }

    /**
     * @param defaultDelay Sets the default action delay.
     * @param delay Sets the minimum and maximum action delay.
     */
    public ActionProperties actionDelay(int defaultDelay, int delay) {
        return actionDelay(defaultDelay, delay, defaultDelay);
    }

    /**
     * @param delay Sets the minimum, maximum and default action delay.
     */
    public ActionProperties actionDelay(int delay) {
        return actionDelay(delay, delay);
    }

    /**
     * @param delay Sets the minimum action delay.
     */
    public ActionProperties minActionDelay(int delay) {
        minActDelay = delay;
        return this;
    }

    /**
     * @param delay Sets the maximum action delay.
     */
    public ActionProperties maxActionDelay(int delay) {
        maxActDelay = delay;
        return this;
    }

    /**
     * @param delay Sets the default action delay.
     */
    public ActionProperties defaultActionDelay(int delay) {
        defaultActTick = delay;
        return this;
    }

    /**
     * @param delay Sets the minimum, maximum and default action delay.
     */
    public ActionProperties actInterval(int delay) {
        actInterval = delay;
        return this;
    }
}

package nokunami.floral_warfare.common.entity;

import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class ActionConfig {
    private BasePlant plant;
    private int animDelay = 0;
    private boolean actionState = false;
    private boolean repeatAnimation = true;
    private int preActDelay = 20;
    private int postActDelay = 20;
    private int actionInterval = 20;

    public ActionConfig() { }

    public ActionConfig(BasePlant basePlant) { plant = basePlant; }

    public BasePlant plant() { return plant; }
    public int animDelay() { return animDelay; }
    public boolean actionState() { return actionState; }
    public boolean repeatAnim() { return repeatAnimation; }
    public int preActionDelay() { return preActDelay; }
    public int postActionDelay() { return postActDelay; }
    public int actionInterval() { return actionInterval; }

    /**
     * <p>When should the animation play in ticks..<p/>
     */
    public ActionConfig animDelay(int tick) {
        animDelay = tick;
        return this;
    }

    /**
     * <p>Sets the Act Status whilest performing action, useful for animations and texture swaping.<p/>
     */
    public ActionConfig actStatus(boolean config) {
        actionState = config;
        return this;
    }

    /**
     * <p>Whether to repeat the attack animation or not, only applies to burst attacks.<p/>
     */
    public ActionConfig repeat(boolean repeat) {
        repeatAnimation = repeat;
        return this;
    }

    /**
     * @param interval Sets the interval for action.
     * @param preDelay Sets the ticks before animation.
     * @param postDelay Sets the ticks before animation.
     */
    public ActionConfig action(int interval, int preDelay, int postDelay) {
        actionInterval = interval;
        preActDelay = preDelay;
        postActDelay = postDelay;
        return this;
    }
}

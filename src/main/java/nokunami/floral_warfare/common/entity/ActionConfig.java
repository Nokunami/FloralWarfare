package nokunami.floral_warfare.common.entity;

import net.minecraft.world.entity.LivingEntity;

import java.util.function.Predicate;

public class ActionConfig {
    private boolean actionState = false;
    private boolean repeatAnimation = true;
    private int preActDelay = 20;
    private int postActDelay = 20;
    private int actionInterval = 20;
    private Predicate<LivingEntity> canUseGoal = plant -> true;
    private PreAction preAction = entity -> {};
    private PostAction postAction = entity -> {};

    public ActionConfig() { }

    public boolean actionState() { return actionState; }
    public boolean repeatAnim() { return repeatAnimation; }
    public int preActionDelay() { return preActDelay; }
    public int postActionDelay() { return postActDelay; }
    public int actionInterval() { return actionInterval; }
    public Predicate<LivingEntity> goalPredicate() { return canUseGoal; }
    public boolean canUseGoal(LivingEntity entity) {
        if (canUseGoal != null) return canUseGoal.test(entity);
        return false;
    }
    public PreAction preAction() { return preAction; }
    public PostAction postAction() { return postAction; }

    /**
     * <p>Sets the Act Status whilest performing action, useful for animations and texture swaping.
     */
    public ActionConfig actStatus(boolean config) {
        actionState = config;
        return this;
    }

    /**
     * <p>Whether to repeat the attack animation or not, only applies to burst attacks.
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

    /**
     * @param predicate Defines a custom predicate.
     */
    public ActionConfig predicate(Predicate<LivingEntity> predicate) {
        canUseGoal = predicate;
        return this;
    }

    /**
     * @param action Defines a action when the animation plays.
     */
    public ActionConfig preAction(PreAction action) {
        preAction = action;
        return this;
    }

    /**
     * @param action Defines a action after.
     */
    public ActionConfig postAction(PostAction action) {
        postAction = action;
        return this;
    }

    public interface PreAction { void action(LivingEntity entity); }
    public interface PostAction { void action(LivingEntity entity); }
}

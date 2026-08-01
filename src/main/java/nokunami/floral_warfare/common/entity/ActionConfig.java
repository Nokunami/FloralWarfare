package nokunami.floral_warfare.common.entity;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import nokunami.floral_warfare.api.*;
import nokunami.floral_warfare.api.common.ai.IFWAction;

import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

import static nokunami.floral_warfare.api.util.MobUtil.AttributeUtil.attributeUtil;

public class ActionConfig {
    private boolean actState = false;
    private boolean repeatAnimation = true;
    private Predicate<Mob> resetRepeats = mob -> true;
    private ToIntFunction<Mob> repeatAmount = mob -> 1;
    private ActionIntervalSupplier<Mob> intervalSupplier = ifwAction -> new ActionInterval(40, 20, 20);
    private ActionRangeSupplier<Mob> rangeSupplier = mob -> {
        double value = attributeUtil(mob, Attributes.FOLLOW_RANGE).doubleValue();
        double min = value, max = value;
        if (mob instanceof IFWAction fw) {
            min = fw.getFollowRange();
            max = fw.getFollowRange();
        }
        return new ActionRange(min, max);
    };

    private Consumer<Mob> goalTick = mob -> {};
    private Predicate<Mob> canUseGoal = plant -> true;
    private Predicate<Mob> updatesEveryTick = mob -> mob instanceof IFWAction action && action.getActTick() <= action.getDefaultDelay();

    public ActionConfig() { }

    public boolean actState() { return actState; }
    public boolean repeatAnim() { return repeatAnimation; }
    public Predicate<Mob> resetRepeats() { return resetRepeats; }
    public boolean resetRepeats(Mob entity) { return resetRepeats.test(entity); }
    public int repeatAmount(Mob mob) { return repeatAmount.applyAsInt(mob); }

    public ActionIntervalSupplier<Mob> intervalSupplier() { return intervalSupplier; }
    public ActionInterval actionInterval(Mob mob) { return intervalSupplier().get(mob); }

    public ActionRangeSupplier<Mob> rangeSupplier() { return rangeSupplier; }
    public ActionRange range(Mob mob) { return rangeSupplier().get(mob); }

    public Consumer<Mob> goalTick() { return goalTick; }
    public void tickGoal(Mob entity) { goalTick.accept(entity); }
    public Predicate<Mob> canUseGoal() { return canUseGoal; }
    public boolean canUseGoal(Mob entity) { return canUseGoal.test(entity); }
    public boolean shouldUpdateEveryTick(Mob mob) { return updatesEveryTick.test(mob); }

    /**
     * <p>Sets the Act Status whilest performing action, useful for animations and texture swaping.
     */
    public ActionConfig actStatus(boolean config) { actState = config; return this; }

    /**
     * <p>Whether to repeat the attack animation or not, only applies to burst attacks.
     */
    public ActionConfig repeatAnimation(boolean repeat) { repeatAnimation = repeat; return this; }

    public ActionConfig repeat(int times, boolean animation) { return repeat(times, mob -> true, animation); }
    public ActionConfig repeat(int times, Predicate<Mob> resetPredicate, boolean animation) {
        return repeat(mob -> times, resetPredicate, animation);
    }
    public ActionConfig repeat(ToIntFunction<Mob> times, Predicate<Mob> resetPredicate, boolean animation) {
        repeatAmount = times; resetRepeats = resetPredicate; repeatAnimation = animation;
        return this;
    }

    /**
     * @param interval Sets the interval for action.
     * @param preDelay Sets the ticks before to play animation before performing Action.
     * @param postDelay Sets the ticks after performing action. (used for post effects like fire breath, etc.)
     */
    public ActionConfig action(int interval, int preDelay, int postDelay) {
        return action(mob -> new ActionInterval(interval, preDelay, postDelay));
    }
    /**
     * Applies a ActionInterval with a function.
     */
    public ActionConfig action(ActionIntervalSupplier<Mob> supplier) {
        intervalSupplier = supplier; return this;
    }

    /**
     * @param actionRange Sets the range for action.
     */
    public ActionConfig range(double actionRange) {
        return range(mob -> new ActionRange(actionRange, actionRange));
    }
    /**
     * @param actionRange Sets the range for action, if target is within this range it will perform the action.
     * @param maxRange Sets the max distance, if target is greater than this, it'll forget.
     */
    public ActionConfig range(double actionRange, double maxRange) {
        return range(mob -> new ActionRange(actionRange, maxRange));
    }
    /**
     * Applies a ActionRange with a function.
     */
    public ActionConfig range(ActionRangeSupplier<Mob> supplier) {
        rangeSupplier = supplier; return this;
    }

    /**
     * @param predicate Defines a predicate to use action goal.
     */
    public ActionConfig actionPredicate(Predicate<Mob> predicate) { canUseGoal = predicate; return this; }

    /**
     * @param predicate Defines a predicate to check if goal should update on every tick.
     */
    public ActionConfig shouldAlwaysTick(Predicate<Mob> predicate) { updatesEveryTick = predicate; return this; }

    /**
     * @param predicate Defines a predicate to consumer to tick when goal is active.
     */
    public ActionConfig onGoalTick(Consumer<Mob> predicate) { goalTick = predicate; return this; }
}

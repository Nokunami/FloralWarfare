package nokunami.floral_warfare.api.common.ai.action;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class ActionProperties {
    int preAnimation;
    int postAnimation;
    int interval;
    int repeat = 0;
    boolean repeatAnim;
    int postTick;
    boolean shouldTickPost;
    boolean alwaysTick = true;
    Predicate<LivingEntity> goalPredicate = entity -> false;
    BiPredicate<LivingEntity, @Nullable ActionInstance> updatesEveryTick = (entity, instance) -> false;

    public static ActionProperties actionProperties(int interval, int preAnim, int postAnim) {
        return new ActionProperties(interval, preAnim, postAnim);
    }

    public ActionProperties(int actionInterval, int preAnim, int postAnim) {
        interval = actionInterval;
        preAnimation = preAnim;
        postAnimation = postAnim;
    }

    public ActionProperties setActionInterval(int actionInterval, int preAnim, int postAnim) {
        interval = actionInterval;
        preAnimation = preAnim;
        postAnimation = postAnim;
        return this;
    }
    /**
     * @param duration set the duration for Post Action, (Capped by {@link ActionProperties#postAnimation})
     */
    public ActionProperties postAction(int duration) {
        shouldTickPost = true;
        postTick = Math.min(postAnimation, duration);
        return this;
    }
    public ActionProperties repeat(int i) {
        return repeat(i, true);
    }
    public ActionProperties repeat(int i, boolean anim) {
        repeat = i;
        repeatAnim = anim;
        return this;
    }
    public ActionProperties setTicking(boolean ticking) {
        alwaysTick = ticking;
        return this;
    }

    public int getPreAnimation() { return preAnimation; }
    public int getPostAnimation() { return preAnimation + postAnimation; }
    public int getPostTick() { return postTick; }
    public int getRepeats() { return repeat; }
    public boolean shouldRepeatAnimation() { return repeatAnim; }
    public boolean alwaysTick() { return alwaysTick; }

    public int getActionDuration() { return Math.max(interval, preAnimation + postAnimation); }

    public boolean shouldTickPost() { return shouldTickPost; }

    public ActionProperties setGoalPredicate(Predicate<LivingEntity> predicate) {
        goalPredicate = predicate;
        return this;
    }
    public Predicate<LivingEntity> getGoalPredicate() { return goalPredicate; }
    public boolean testPredicate(LivingEntity entity) { return goalPredicate.test(entity); }

    public ActionProperties setUpdatesEveryTick(BiPredicate<LivingEntity, ActionInstance> predicate) {
        updatesEveryTick = predicate;
        return this;
    }
    public BiPredicate<LivingEntity, @Nullable ActionInstance> getUpdatesEveryTick() { return updatesEveryTick; }
    public boolean updatesEveryTick(LivingEntity entity, @Nullable ActionInstance instance) { return updatesEveryTick.test(entity, instance); }

    public boolean checkTickPost(ActionInstance cooldown) {
        return /*cooldown.getTick() <= getPostAnimation() && */shouldTickPost() && cooldown.getState() == 2;
    }
}
package nokunami.floral_warfare.common.entity.ai.goal.plants;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import nokunami.floral_warfare.common.entity.ai.goal.SecondHeadTargetGoal;

import javax.annotation.Nullable;
import java.util.EnumSet;
import java.util.function.Predicate;

public class NearestSecondAttackaleTargetGoal<T extends LivingEntity> extends SecondHeadTargetGoal {
    public static final int DEFAULT_RANDOM_INTERVAL = 10;
    public final Class<T> targetType;
    public final int randomInterval;
    @Nullable
    public LivingEntity secondTarget;
    /** This filter is applied to the Entity search. Only matching entities will be targeted. */
    public TargetingConditions targetConditions;

    public NearestSecondAttackaleTargetGoal(Mob mob, Class<T> secondTarget, boolean mustSee) {
        this(mob, secondTarget, 10, mustSee, false, null);
    }

    public NearestSecondAttackaleTargetGoal(Mob mob, Class<T> secondTarget, boolean mustSee, Predicate<LivingEntity> predicate) {
        this(mob, secondTarget, 10, mustSee, false, predicate);
    }

    public NearestSecondAttackaleTargetGoal(Mob mob, Class<T> secondTarget, boolean mustSee, boolean pMustReach) {
        this(mob, secondTarget, 10, mustSee, pMustReach, null);
    }

    public NearestSecondAttackaleTargetGoal(Mob mob, Class<T> secondTarget, int randomInterval, boolean mustSee, boolean mustReach, @Nullable Predicate<LivingEntity> predicate) {
        super(mob, mustSee, mustReach);
        this.targetType = secondTarget;
        this.randomInterval = reducedTickDelay(randomInterval);
        this.setFlags(EnumSet.of(Goal.Flag.TARGET));
        this.targetConditions = TargetingConditions.forCombat().range(this.getFollowDistance()).selector(predicate);
    }

    /**
     * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
     * method as well.
     */
    public boolean canUse() {
        if (this.randomInterval > 0 && this.mob.getRandom().nextInt(this.randomInterval) != 0) {
            return false;
        } else {
            this.findTarget();
            return this.secondTarget != null;
        }
    }

    protected AABB getTargetSearchArea(double targetDistance) {
        return this.mob.getBoundingBox().inflate(targetDistance, 4.0D, targetDistance);
    }

    protected void findTarget() {
        if (this.targetType != Player.class && this.targetType != ServerPlayer.class) {
            this.secondTarget = this.mob.level().getNearestEntity(this.mob.level().getEntitiesOfClass(this.targetType, this.getTargetSearchArea(this.getFollowDistance()), (t) -> true), this.targetConditions, this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
        } else {
            this.secondTarget = this.mob.level().getNearestPlayer(this.targetConditions, this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
        }

    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        this.mob.setTarget(this.secondTarget);
        super.start();
    }

    public void setTarget(@Nullable LivingEntity secondTarget) {
        this.secondTarget = secondTarget;
    }
}
package nokunami.floral_warfare.common.entity.ai.goal;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.scores.Team;
import nokunami.floral_warfare.api.common.targeting.TertiaryTargeting;

import javax.annotation.Nullable;

public abstract class ThirdHeadTargetGoal<T extends Mob & TertiaryTargeting> extends Goal {
    private static final int EMPTY_REACH_CACHE = 0;
    private static final int CAN_REACH_CACHE = 1;
    private static final int CANT_REACH_CACHE = 2;
    /** The entity that this goal belongs to */
    protected final T mob;
    protected final boolean mustSee;
    private final boolean mustReach;
    private int reachCache;
    private int reachCacheTime;
    private int unseenTicks;
    @Nullable
    protected LivingEntity thirdTarget;
    protected int unseenMemoryTicks = 60;

    public ThirdHeadTargetGoal(T pMob, boolean pMustSee) {
        this(pMob, pMustSee, false);
    }

    public ThirdHeadTargetGoal(T mob, boolean mustSee, boolean mustReach) {
        this.mob = mob;
        this.mustSee = mustSee;
        this.mustReach = mustReach;
    }

    @Override
    public boolean canUse() {
        return true;
    }

    /**
     * Returns whether an in-progress EntityAIBase should continue executing
     */
    public boolean canContinueToUse() {
        LivingEntity target = this.mob.getThirdTarget();
        if (target == null) {
            target = this.thirdTarget;
        }

        if (target == null) {
            return false;
        } else if (!this.mob.canAttack(target)) {
            return false;
        } else {
            Team team = this.mob.getTeam();
            Team team1 = target.getTeam();
            if (team != null && team1 == team) {
                return false;
            } else {
                double d0 = this.getFollowDistance();
                if (this.mob.distanceToSqr(target) > d0 * d0) {
                    return false;
                } else {
                    if (this.mustSee) {
                        if (this.mob.getSensing().hasLineOfSight(target)) {
                            this.unseenTicks = 0;
                        } else if (++this.unseenTicks > reducedTickDelay(this.unseenMemoryTicks)) {
                            return false;
                        }
                    }

                    this.mob.setThirdTarget(target);
                    return true;
                }
            }
        }
    }

    protected double getFollowDistance() {
        return this.mob.getAttributeValue(Attributes.FOLLOW_RANGE);
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        this.reachCache = 0;
        this.reachCacheTime = 0;
        this.unseenTicks = 0;
    }

    /**
     * Reset the task's internal state. Called when this task is interrupted by another one
     */
    public void stop() {
        this.mob.setThirdTarget(null);
        this.thirdTarget = null;
    }

    /**
     * Checks if this is a suitable target.
     */
    protected boolean canAttack(@Nullable LivingEntity potentialTarget, TargetingConditions targetPredicate) {
        if (potentialTarget == null) {
            return false;
        } else if (!targetPredicate.test(this.mob, potentialTarget)) {
            return false;
        } else if (!this.mob.isWithinRestriction(potentialTarget.blockPosition())) {
            return false;
        } else {
            if (this.mustReach) {
                if (--this.reachCacheTime <= 0) {
                    this.reachCache = 0;
                }

                if (this.reachCache == 0) {
                    this.reachCache = this.canReach(potentialTarget) ? 1 : 2;
                }

                if (this.reachCache == 2) {
                    return false;
                }
            }

            return true;
        }
    }

    /**
     * Checks to see if this entity can find a short path to the given secondTarget.
     */
    private boolean canReach(LivingEntity secondTarget) {
        this.reachCacheTime = reducedTickDelay(10 + this.mob.getRandom().nextInt(5));
        Path path = this.mob.getNavigation().createPath(secondTarget, 0);
        if (path == null) {
            return false;
        } else {
            Node node = path.getEndNode();
            if (node == null) {
                return false;
            } else {
                int i = node.x - secondTarget.getBlockX();
                int j = node.z - secondTarget.getBlockZ();
                return (double)(i * i + j * j) <= 2.25D;
            }
        }
    }

    public ThirdHeadTargetGoal<?> setUnseenMemoryTicks(int pUnseenMemoryTicks) {
        this.unseenMemoryTicks = pUnseenMemoryTicks;
        return this;
    }
}

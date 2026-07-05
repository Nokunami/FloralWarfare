package nokunami.floral_warfare.common.entity.ai.goal.plants.targeting;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.scores.Team;

import javax.annotation.Nullable;

public abstract class CustomTargetGoal extends Goal {
    /** The entity that this goal belongs to */
    protected final Mob mob;
    protected final boolean mustSee;
    protected final boolean mustReach;
    protected int reachCache;
    protected int reachCacheTime;
    protected int unseenTicks;
    @Nullable
    protected LivingEntity targetMob;
    protected int unseenMemoryTicks = 60;

    public CustomTargetGoal(Mob mob, boolean mustSee) { this(mob, mustSee, false); }

    public CustomTargetGoal(Mob mob, boolean mustSeeTarget, boolean mustReachTarget) {
        this.mob = mob;
        mustSee = mustSeeTarget;
        mustReach = mustReachTarget;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity livingentity = getTarget();
        if (livingentity == null) livingentity = targetMob;

        if (livingentity == null || isInvalid(livingentity)) return false;
        else {
            Team mobTeam = mob.getTeam();
            Team targetTeam = livingentity.getTeam();
            if (mobTeam != null && targetTeam == mobTeam) return false;
            else {
                double d0 = getFollowDistance();
                if (mob.distanceToSqr(livingentity) > Mth.square(d0)) return false;
                else {
                    if (mustSee) {
                        if (mob.getSensing().hasLineOfSight(livingentity)) unseenTicks = 0;
                        else return !(++unseenTicks > reducedTickDelay(unseenMemoryTicks));
                    }
                    setTarget(livingentity);
                    return true;
                }
            }
        }
    }

    public boolean isInvalid(LivingEntity entity) {
        return !mob.canAttack(entity);
    }

    protected double getFollowDistance() { return mob.getAttributeValue(Attributes.FOLLOW_RANGE); }

    protected LivingEntity getTarget() { return mob.getTarget(); }
    protected void setTarget(LivingEntity entity) { mob.setTarget(entity); }

    @Override
    public void start() {
        reachCache = 0;
        reachCacheTime = 0;
        unseenTicks = 0;
    }

    @Override
    public void stop() {
        setTarget(null);
        targetMob = null;
    }

    protected boolean canAttack(@Nullable LivingEntity potentialTarget, TargetingConditions targetPredicate) {
        if (potentialTarget == null || !targetPredicate.test(mob, potentialTarget) || !mob.isWithinRestriction(potentialTarget.blockPosition())) {
            return false;
        } else {
            if (mustReach) {
                if (--reachCacheTime <= 0) reachCache = 0;
                if (reachCache == 0) reachCache = canReach(potentialTarget) ? 1 : 2;
                return reachCache != 2;
            }
            return true;
        }
    }

    private boolean canReach(LivingEntity pTarget) {
        reachCacheTime = reducedTickDelay(10 + mob.getRandom().nextInt(5));
        Path path = mob.getNavigation().createPath(pTarget, 0);
        if (path == null) {
            return false;
        } else {
            Node node = path.getEndNode();
            if (node == null) {
                return false;
            } else {
                int i = node.x - pTarget.getBlockX();
                int j = node.z - pTarget.getBlockZ();
                return (double) (i * i + j * j) <= 2.25D;
            }
        }
    }

    public CustomTargetGoal setUnseenMemoryTicks(int ticks) {
        unseenMemoryTicks = ticks;
        return this;
    }
}
package nokunami.floral_warfare.common.entity.ai.goal;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.ai.goal.plants.defend.MoveGoalProperties;

import javax.annotation.Nullable;
import java.util.EnumSet;

import static nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl.fastStrafe;

public class AbstractMovementGoal<T extends Mob> extends Goal {
    protected T mob;
    protected LivingEntity target;
    protected MoveGoalProperties<T> config;
    protected PathNavigation navigation;
    protected int tickStrafeZ;
    protected boolean shouldTurn;

    protected double speedModifier;
    protected double strafeDist;

    protected int ticksUntilNextRecal;

    public AbstractMovementGoal(T strafingMob) { this(strafingMob, new MoveGoalProperties<T>().setStrafe(8)); }
    public AbstractMovementGoal(T strafingMob, @Nullable MoveGoalProperties<T> properties) {
        mob = strafingMob;
        config = properties;
        if (properties != null) {
            speedModifier = properties.speedModifier();
            navigation = strafingMob.getNavigation();
            strafeDist = properties.strafeDist();
        }
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override public boolean canUse() { return config != null && config.getCanUseGoal().test(this, mob); }
    @Override public boolean canContinueToUse() { return config != null && config.getContinueToUseGoal().test(this, mob); }
    public boolean defaultGoalCanUse() { return !unableToMove(); }
    public boolean unableToMove() { return mob.isPassenger() || mob.isLeashed(); }

    @Override public void start() { target = config.getTargetFunction().apply(mob); }

    @Override public void stop() {
        mob.getNavigation().stop();
        mob.getMoveControl().strafe(0, 0);
    }

    @Override
    public void tick() {
        if (shouldStrafe())
            strafe(target);
        else if (shouldMoveTowardsTarget())
            moveTowardsTarget(target);

        mob.setSprinting(shouldSprint());
    }

    protected boolean shouldStrafe() {
        return target != null && strafeDist > 0 && mob.distanceTo(target) < strafeDist && config.maintainDistance();
    }

    public void strafe(LivingEntity target) {
        if (target != null) {
            float xSpeed = mob.closerThan(target, strafeDist) ? (float) (strafeDist / Math.max(target.distanceTo(mob), 1)) : 0;
            if (!mob.hasLineOfSight(target)) {
                tickStrafeZ++;
                if (tickStrafeZ > 20) shouldTurn = !shouldTurn;
            }
            float zSpeed = mob.hasLineOfSight(target) ? 0 : (float) ((strafeDist / Math.max(target.distanceTo(mob), 1)) * (shouldTurn ? 1 : -1));
            fastStrafe(mob, -Mth.clamp(xSpeed, 0, 20), zSpeed);
            mob.setYRot(Mth.rotateIfNecessary(mob.getYRot(), mob.yHeadRot, 0));
        }
    }

    protected boolean shouldMoveTowardsTarget() {
        return target != null && mob.distanceTo(target) > strafeDist + 1 && config.closeDistance();
    }

    protected void moveTowardsTarget(LivingEntity target) {
        double perceivedTargetDist = mob.getPerceivedTargetDistanceSquareForMeleeAttack(target);

        ticksUntilNextRecal = Math.max(ticksUntilNextRecal - 1, 0);
        Vec3 direction = mob.position().subtract(target.position()).normalize();
        Vec3 destination = target.position().add(direction.scale(strafeDist));
        if (ticksUntilNextRecal <= 0) {
            if (perceivedTargetDist > Mth.square(32)) ticksUntilNextRecal += 10;
            else if (perceivedTargetDist > Mth.square(16)) ticksUntilNextRecal += 5;

            if (!mob.getNavigation().moveTo(destination.x, destination.y, destination.z, speedModifier))
                ticksUntilNextRecal += 15;
        }
        ticksUntilNextRecal = adjustedTickDelay(ticksUntilNextRecal);
    }

    protected boolean shouldSprint() { return false; }

    public LivingEntity getTarget() { return mob.getTarget(); }
    public LivingEntity getCachedTarget() { return target; }
    public PathNavigation getNav() { return navigation; }
}

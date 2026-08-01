package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl;

import java.util.EnumSet;

import static nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl.fastStrafe;

public class CombatMovementGoal<T extends Mob> extends Goal {
    T mob;
    LivingEntity target;
    MoveGoalProperties<T> config;
    protected final PathNavigation pathNav;
    private int tickStrafeZ;
    private boolean shouldTurn;

    private final double speedModifier;
    private int ticksUntilNextRecal;

    public CombatMovementGoal(T strafingMob) { this(strafingMob, new MoveGoalProperties<T>().setStrafe(8)); }
    public CombatMovementGoal(T strafingMob, MoveGoalProperties<T> properties) {
        mob = strafingMob;
        config = properties;
        speedModifier = 1;
        pathNav = strafingMob.getNavigation();
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override public boolean canUse() { return config.getCanUseGoal().test(mob) && getTarget() != null && !unableToMove(); }
    @Override public boolean canContinueToUse() { return (mob.getMoveControl().hasWanted()) && getTarget() != null && target.isAlive() && !unableToMove(); }
    private boolean unableToMove() { return mob.isPassenger() || mob.isLeashed(); }

    @Override
    public void stop() {
        mob.getNavigation().stop();
        PlantMoveControl.shouldLookAtDirection(mob, true);
    }

    @Override
    public void tick() {
        target = config.getTargetFunction().apply(mob);
        if (target != null) {

            double strafeDist = config.strafeDist();
            double perceivedTargetDist = mob.getPerceivedTargetDistanceSquareForMeleeAttack(target);

            if (strafeDist > 0 && mob.distanceTo(target) < strafeDist && config.maintainDistance()) {
                strafe(target);
            } else if (mob.distanceTo(target) > strafeDist + 1 && config.closeDistance()) {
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
        }
    }

    public void strafe(LivingEntity target) {
        double dist = config.strafeDist();
        float xSpeed = mob.closerThan(target, dist) ? (float) (dist / Math.max(target.distanceTo(mob), 1)) : 0;
        if (!mob.hasLineOfSight(target)) {
            tickStrafeZ++;
            if (tickStrafeZ > 20) shouldTurn = !shouldTurn;
        }
        float zSpeed = mob.hasLineOfSight(target) ? 0 : (float) ((dist / Math.max(target.distanceTo(mob), 1)) * (shouldTurn ? 1 : -1));
        fastStrafe(mob, -Mth.clamp(xSpeed, 0, 20), zSpeed);
        mob.setYRot(Mth.rotateIfNecessary(mob.getYRot(), mob.yHeadRot, 0));
    }

    public LivingEntity getTarget() { return mob.getTarget(); }
}

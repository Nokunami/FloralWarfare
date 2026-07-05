package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

import java.util.EnumSet;

import static nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl.fastStrafe;

public class PlantCombatMovementGoal1 extends Goal {
    BasePlant plant;
    LivingEntity target;
    MoveGoalProperties config;
    protected final PathNavigation pathNav;
    private int tickStrafeZ;
    private boolean shouldTurn;

    private final double speedModifier;
    private final boolean followEvenIfNotSeen;
    private Path path;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private Vec3 pathedTarget = new Vec3(0, 0, 0);
    private int ticksUntilNextRecal;
    private long lastCanUseCheck;
    private static final long COOLDOWN_BETWEEN_CAN_USE_CHECKS = 20L;
    private int failedPathFindingPenalty = 0;
    private boolean canPenalize = false;

    public PlantCombatMovementGoal1(BasePlant basePlant, MoveGoalProperties properties) {
        plant = basePlant;
//        distToStrafe = dist;
        config = properties;
        speedModifier = 1;
        followEvenIfNotSeen = false;
//        target = entity;
        pathNav = basePlant.getNavigation();
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
//        return plant.canPerformActions() && target != null && plant.closerThan(target, config.strafeDist()) && !plant.isRooted();
//        target = plant.getTarget();
        return config.getCanUseGoal().test(plant) && plant.canPerformActions() && getTarget() != null && !plant.isRooted();
    }

    @Override
    public boolean canContinueToUse() {
        return (!plant.isSleeping() || plant.getMoveControl().hasWanted()) && getTarget() != null && target.isAlive();
    }

    @Override
    public void stop() {
        plant.getNavigation().stop();
        PlantMoveControl.shouldLookAtDirection(plant, true);
    }

    @Override
    public void tick() {
        target = getTarget();
        if (!plant.isRooted() && target != null) {
//            plant.getLookControl().setLookAt(target, 30.0F, 30.0F);

            double strafeDist = config.strafeDist();
            double perceivedTargetDist = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);


            if (plant.distanceTo(target) < strafeDist) {
                strafe();
            } else if (plant.distanceTo(target) > strafeDist + 1) {
                ticksUntilNextRecal = Math.max(ticksUntilNextRecal - 1, 0);
//                if (senseTarget(target) && ticksUntilNextRecal <= 0 && (isValidForPath(strafeDist) || plant.getRandom().nextFloat() < 0.05F)) {
//                    pathedTarget = target.position();
//                    ticksUntilNextRecal = 4 + plant.getRandom().nextInt(7);
//                    if (canPenalize) {
//                        ticksUntilNextRecal += failedPathFindingPenalty;
//                        if (plant.getNavigation().getPath() != null) {
//                            Node finalPathPoint = plant.getNavigation().getPath().getEndNode();
//                            if (finalPathPoint != null && distanceToSqrNode(finalPathPoint))
//                                failedPathFindingPenalty = 0;
//                            else
//                                failedPathFindingPenalty += 10;
//                        } else failedPathFindingPenalty += 10;
//                    }
//                    if (perceivedTargetDist > Mth.square(32)) ticksUntilNextRecal += 10;
//                    else if (perceivedTargetDist > Mth.square(16)) ticksUntilNextRecal += 5;
//
//                    if (!plant.getNavigation().moveTo(target, speedModifier))
//                        ticksUntilNextRecal += 15;
//
//                    ticksUntilNextRecal = adjustedTickDelay(ticksUntilNextRecal);
//                }
//                Vec3 pos = DefaultRandomPos.getPosTowards(plant, (int) strafeDist, (int) plant.getFollowRange(), target.position(), ((float)Math.PI / 2F));
                Vec3 direction = plant.position().subtract(target.position()).normalize();
                Vec3 destination = target.position().add(direction.scale(strafeDist));
                if (ticksUntilNextRecal <= 0) {
                    if (perceivedTargetDist > Mth.square(32)) ticksUntilNextRecal += 10;
                    else if (perceivedTargetDist > Mth.square(16)) ticksUntilNextRecal += 5;

                    if (!plant.getNavigation().moveTo(destination.x, destination.y, destination.z, speedModifier))
                        ticksUntilNextRecal += 15;
                }
                ticksUntilNextRecal = adjustedTickDelay(ticksUntilNextRecal);
            }
        }
    }

    public void strafe() {
        if (target != null) {
            double strafeDist = config.strafeDist();
            float xSpeed = plant.closerThan(target, strafeDist) ? (float) (strafeDist / Math.max(target.distanceTo(plant), 1)) : 0;
            if (!plant.hasLineOfSight(target)) {
                tickStrafeZ++;
                if (tickStrafeZ > 20) {
                    shouldTurn = !shouldTurn;
                }
            }
            float zSpeed = plant.hasLineOfSight(target) ? 0 : (float) ((strafeDist / Math.max(target.distanceTo(plant), 1)) * (shouldTurn ? 1 : -1));
//        plant.getMoveControl().strafe(-Mth.clamp(xSpeed, 1, 20), 0);
            fastStrafe(plant, -Mth.clamp(xSpeed, 0, 20), zSpeed);
//        if ()
            plant.setYRot(Mth.rotateIfNecessary(plant.getYRot(), plant.yHeadRot, 0));
        }
    }

    public void avoid() {
        PlantMoveControl.shouldLookAtDirection(plant, false);
        Vec3 vec3 = DefaultRandomPos.getPosAway(plant, 16, 7, target.position());
        if (vec3 != null) {
            path = pathNav.createPath(vec3.x, vec3.y, vec3.z, 0);
            plant.getNavigation().moveTo(path, 1);
        }
    }

    public void movement() {
        if (target != null) {
            double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
            if (!plant.isRooted() && plant.distanceTo(target) > config.strafeDist()) {
                ticksUntilNextRecal = Math.max(ticksUntilNextRecal - 1, 0);
                if ((followEvenIfNotSeen || senseTarget(target)) && ticksUntilNextRecal <= 0 && (isPathZero() || isDistMoreThanZero() || plant.getRandom().nextFloat() < 0.05F)) {
                    pathedTargetX = target.getX();
                    pathedTargetY = target.getY();
                    pathedTargetZ = target.getZ();
                    ticksUntilNextRecal = 4 + plant.getRandom().nextInt(7);
                    if (canPenalize) {
                        ticksUntilNextRecal += failedPathFindingPenalty;
                        if (plant.getNavigation().getPath() != null) {
                            Node finalPathPoint = plant.getNavigation().getPath().getEndNode();
                            if (finalPathPoint != null && distanceToSqrNode(finalPathPoint))
                                failedPathFindingPenalty = 0;
                            else
                                failedPathFindingPenalty += 10;
                        } else failedPathFindingPenalty += 10;
                    }
                    if (d0 > Mth.square(32)) ticksUntilNextRecal += 10;
                    else if (d0 > Mth.square(16)) ticksUntilNextRecal += 5;

                    if (!plant.getNavigation().moveTo(target, speedModifier))
                        ticksUntilNextRecal += 15;

                    ticksUntilNextRecal = adjustedTickDelay(ticksUntilNextRecal);
                }
            }
        }
    }

    public boolean senseTarget(LivingEntity target) { return followEvenIfNotSeen || plant.getSensing().hasLineOfSight(target); }
    public boolean isPathZero() { return pathedTargetX == 0 && pathedTargetY == 0 && pathedTargetZ == 0; }
    public boolean isDistMoreThanZero() { return target.distanceToSqr(pathedTargetX, pathedTargetY, pathedTargetZ) >= 1.0D; }
    public boolean isValidForPath(double distance) {
        return pathedTarget.x == 0 && pathedTarget.y == 0 && pathedTarget.z == 0 || target.distanceToSqr(pathedTarget.x, pathedTarget.y, pathedTarget.z) >= distance;
    }
    public boolean distanceToSqrNode(Node node) { return target.distanceToSqr(node.x, node.y, node.z) < 1; }

    public LivingEntity getTarget() {
        return plant.getTarget();
    }
}

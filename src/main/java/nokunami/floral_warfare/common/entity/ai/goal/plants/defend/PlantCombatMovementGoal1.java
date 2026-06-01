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

public class PlantCombatMovementGoal1 extends Goal {
    BasePlant plant;
    LivingEntity target;
    MoveGoalProperties config;
    protected final PathNavigation pathNav;

    private final double speedModifier;
    private final boolean followingTargetEvenIfNotSeen;
    private Path path;
    private double pathedTargetX;
    private double pathedTargetY;
    private double pathedTargetZ;
    private double[] pathedTarget = new double[]{0, 0, 0};
    private int ticksUntilNextPathRecal;
    private long lastCanUseCheck;
    private static final long COOLDOWN_BETWEEN_CAN_USE_CHECKS = 20L;
    private int failedPathFindingPenalty = 0;
    private boolean canPenalize = false;

    public PlantCombatMovementGoal1(BasePlant basePlant, MoveGoalProperties properties) {
        plant = basePlant;
//        distToStrafe = dist;
        config = properties;
        speedModifier = 1;
        followingTargetEvenIfNotSeen = false;
//        target = entity;
        pathNav = basePlant.getNavigation();
    }

    @Override
    public boolean canUse() {
//        return plant.canPerformActions() && target != null && plant.closerThan(target, config.strafeDist()) && !plant.isRooted();
        if (plant.getTarget() != null) target = plant.getTarget();
        return plant.canPerformActions() && target != null && plant.closerThan(target, config.strafeDist()) && !plant.isRooted();
    }

    @Override
    public boolean canContinueToUse() {
        return (!plant.isSleeping() || plant.getMoveControl().hasWanted()) && super.canContinueToUse();
    }

    @Override
    public void stop() {
        PlantMoveControl.shouldLookAtDirection(plant, true);
    }

    @Override
    public void tick() {
//        float speed = target != null && plant.closerThan(target, config.strafeDist()) ? (float) (config.strafeDist() / Math.max(target.distanceTo(plant), 1)) : 0;
//        plant.getMoveControl().strafe(-Mth.clamp(speed, 1, 20), 0);
//        plant.setYRot(Mth.rotateIfNecessary(plant.getYRot(), plant.yHeadRot, 0));
//        if (target != null) movement();
        avoid();
    }

    public void avoid() {
        Vec3 vec3 = DefaultRandomPos.getPosAway(plant, 16, 7, target.position());
        PlantMoveControl.shouldLookAtDirection(plant, false);
        if (vec3 != null) {
            path = pathNav.createPath(vec3.x, vec3.y, vec3.z, 0);
            plant.getNavigation().moveTo(path, 1);
        }
    }

    public void movement() {
        if (target != null) {
            double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
            if (plant.isTamed() && !plant.isRooted()) {
                ticksUntilNextPathRecal = Math.max(ticksUntilNextPathRecal - 1, 0);
                if ((followingTargetEvenIfNotSeen || hasLineOfSight(target)) && ticksUntilNextPathRecal <= 0 && (isPathZero() || isDistMoreThanZero() || plant.getRandom().nextFloat() < 0.05F)) {
                    pathedTargetX = target.getX();
                    pathedTargetY = target.getY();
                    pathedTargetZ = target.getZ();
                    ticksUntilNextPathRecal = 4 + plant.getRandom().nextInt(7);
                    if (canPenalize) {
                        ticksUntilNextPathRecal += failedPathFindingPenalty;
                        if (plant.getNavigation().getPath() != null) {
                            Node finalPathPoint = plant.getNavigation().getPath().getEndNode();
                            if (finalPathPoint != null && distanceToSqrNode(finalPathPoint))
                                failedPathFindingPenalty = 0;
                            else
                                failedPathFindingPenalty += 10;
                        } else failedPathFindingPenalty += 10;
                    }
                    if (d0 > Mth.square(32)) ticksUntilNextPathRecal += 10;
                    else if (d0 > Mth.square(16)) ticksUntilNextPathRecal += 5;

                    if (!plant.getNavigation().moveTo(target, speedModifier))
                        ticksUntilNextPathRecal += 15;

                    ticksUntilNextPathRecal = adjustedTickDelay(ticksUntilNextPathRecal);
                }
            }
        }
    }

    public boolean hasLineOfSight(LivingEntity target) { return plant.getSensing().hasLineOfSight(target); }
    public boolean isPathZero() { return pathedTargetX == 0 && pathedTargetY == 0 && pathedTargetZ == 0; }
    public boolean isDistMoreThanZero() { return target.distanceToSqr(pathedTargetX, pathedTargetY, pathedTargetZ) >= 1.0D; }
    public boolean distanceToSqrNode(Node node) { return target.distanceToSqr(node.x, node.y, node.z) < 1; }
}

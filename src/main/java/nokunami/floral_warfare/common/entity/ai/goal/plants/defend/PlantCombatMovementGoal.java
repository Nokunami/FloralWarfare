package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import nokunami.floral_warfare.common.entity.plants.BasePlant;

public class PlantCombatMovementGoal extends Goal {
    BasePlant plant;
    LivingEntity target;
    double distToStrafe;

//    private final double speedModifier;
//    private final boolean followingTargetEvenIfNotSeen;
//    private Path path;
//    private double pathedTargetX;
//    private double pathedTargetY;
//    private double pathedTargetZ;
//    private double[] pathedTarget = new double[]{0, 0, 0};
//    private int ticksUntilNextPathRecal;
//    private long lastCanUseCheck;
//    private static final long COOLDOWN_BETWEEN_CAN_USE_CHECKS = 20L;
//    private int failedPathFindingPenalty = 0;
//    private boolean canPenalize = false;

    public PlantCombatMovementGoal(BasePlant plant, double dist) {
        this.plant = plant;
        distToStrafe = dist;
//        speedModifier = 1;
//        followingTargetEvenIfNotSeen = false;
    }

    @Override
    public boolean canUse() {
        return plant.canPerformActions() && plant.getTarget() != null && plant.closerThan(plant.getTarget(), distToStrafe) && !plant.isRooted();
    }

    @Override
    public boolean canContinueToUse() {
        return (!plant.isSleeping() || plant.getMoveControl().hasWanted()) && super.canContinueToUse();
    }

    @Override
    public void tick() {
        LivingEntity target = plant.getTarget();
        float speed = target != null && plant.closerThan(target, distToStrafe) ? (float) (distToStrafe / Math.max(target.distanceTo(plant), 1)) : 0;
        plant.getMoveControl().strafe(-Mth.clamp(speed, 1, 20), 0);
        plant.setYRot(Mth.rotateIfNecessary(plant.getYRot(), plant.yHeadRot, 0));
//        if (target != null) movement(target);
    }
    
    public void movement(LivingEntity target) {
        double d0 = plant.getPerceivedTargetDistanceSquareForMeleeAttack(target);
//        if (plant.isTamed() && !plant.isRooted()) {
//            ticksUntilNextPathRecal = Math.max(ticksUntilNextPathRecal - 1, 0);
//            if ((followingTargetEvenIfNotSeen || hasLineOfSight(target)) && ticksUntilNextPathRecal <= 0 && (isPathZero() || isDistMoreThanZero(target) || plant.getRandom().nextFloat() < 0.05F)) {
//                pathedTargetX = target.getX();
//                pathedTargetY = target.getY();
//                pathedTargetZ = target.getZ();
//                ticksUntilNextPathRecal = 4 + plant.getRandom().nextInt(7);
//                if (canPenalize) {
//                    ticksUntilNextPathRecal += failedPathFindingPenalty;
//                    if (plant.getNavigation().getPath() != null) {
//                        Node finalPathPoint = plant.getNavigation().getPath().getEndNode();
//                        if (finalPathPoint != null && target.distanceToSqr(finalPathPoint.x, finalPathPoint.y, finalPathPoint.z) < 1)
//                            failedPathFindingPenalty = 0;
//                        else
//                            failedPathFindingPenalty += 10;
//                    } else failedPathFindingPenalty += 10;
//                }
//                if (d0 > Mth.square(32)) ticksUntilNextPathRecal += 10;
//                else if (d0 > Mth.square(16)) ticksUntilNextPathRecal += 5;
//
//                if (!plant.getNavigation().moveTo(target, speedModifier))
//                    ticksUntilNextPathRecal += 15;
//
//                ticksUntilNextPathRecal = adjustedTickDelay(ticksUntilNextPathRecal);
//            }
//        }
    }

    public boolean hasLineOfSight(LivingEntity target) {
        return plant.getSensing().hasLineOfSight(target);
    }

//    public boolean isPathZero() {
//        return pathedTargetX == 0 && pathedTargetY == 0 && pathedTargetZ == 0;
//    }

//    public boolean isDistMoreThanZero(LivingEntity target) {
//        return target.distanceToSqr(pathedTargetX, pathedTargetY, pathedTargetZ) >= 1.0D;
//    }
}

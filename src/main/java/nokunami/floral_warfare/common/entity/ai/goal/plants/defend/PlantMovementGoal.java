package nokunami.floral_warfare.common.entity.ai.goal.plants.defend;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import nokunami.floral_warfare.api.common.ai.action.LookAction;
import nokunami.floral_warfare.common.entity.ai.goal.AbstractMovementGoal;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.tag.FWBlockTags;
import nokunami.floral_warfare.common.tag.FWFluidTags;

import javax.annotation.Nullable;

import static nokunami.floral_warfare.common.entity.ai.control.PlantLookControl.setClampHeadRotation;
import static nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl.fastStrafe;
import static nokunami.floral_warfare.common.entity.ai.control.PlantMoveControl.sprintJumping;

public class PlantMovementGoal<T extends AbstractPlant> extends AbstractMovementGoal<T> {
    private static final int TELEPORT_DISTANCE = 16;
    private static final int MIN_HORIZONTAL_DIST_TELEPORT = 2;
    private static final int MAX_HORIZONTAL_DIST_TELEPORT = 5;
    private static final int MAX_VERTICAL_DIST_TELEPORT = 2;
    private LivingEntity owner;
    private Entity vehicle;
    private final LevelReader level;
    private int timeToRecalcPath;
    private float stopDist;
    private float startDist;
    private float oldWaterCost;
    @Nullable
    protected Path path;

    public PlantMovementGoal(T mob, @Nullable PlantMoveGoalProperties properties) {
        super(mob, properties != null ? (MoveGoalProperties<T>) properties.getGoalProperties() : null);
        level = mob.level();
        if (properties != null) {
            startDist = (float) properties.startDistance();
            stopDist = (float) properties.stopDistance();
        }
    }

    @Override
    public boolean defaultGoalCanUse() {
        var mobOwner = mob.getOwner();
        boolean followOwner = mobOwner != null && !mobOwner.isSpectator() && mob.distanceTo(mobOwner) > startDist;
        boolean target = getTarget() != null;

        return (followOwner || target) && !unableToMove();
    }

    @Override public boolean unableToMove() { return mob.isRooted() || mob.isOrderedToSit() || mob.isPlantSleeping() || !mob.isAbleToMove() || super.unableToMove(); }

    @Override
    public void start() {
        super.start();
        owner = mob.getOwner();
        timeToRecalcPath = 0;
        oldWaterCost = mob.getPathfindingMalus(BlockPathTypes.WATER);
        mob.setPathfindingMalus(BlockPathTypes.WATER, 0);
        setClampHeadRotation(mob, true);
    }

    @Override
    public void stop() {
        super.stop();
        owner = null;
        navigation.stop();
        mob.setPathfindingMalus(BlockPathTypes.WATER, oldWaterCost);
        if (mob.isSprinting()) mob.setSprinting(false);
        sprintJumping(mob, false);
//        shouldLookAtDirection(mob, true);
        mob.setRotateHeadTowardsMovement(true);
        setClampHeadRotation(mob, true);
    }

    @Override
    public void tick() {
        boolean targeting = getTarget() != null;
        if (owner != null && !(targeting && !isOwnerFar())) {
            if (vehicle != owner.getVehicle()) vehicle = owner.getVehicle();
            followOwner();
        } else {
            if (shouldStrafe())
                strafe(target);
            else if (shouldMoveTowardsTarget())
                moveTowardsTarget(target);
        }
//        dismountVehicle();

//        mob.setRotateHeadTowardsMovement(!targeting);
//        setClampHeadRotation(mob, !targeting);
        mob.setSprinting(shouldSprint());
    }

    @Override
    protected boolean shouldStrafe() {
//        if (owner != null && target != null && strafeDist > 0) {
//            boolean ownerNearby = owner.distanceTo(mob) < TELEPORT_DISTANCE * 0.8;
//            boolean targetNeary = mob.distanceTo(target) < strafeDist;
//        }
        return super.shouldStrafe();
    }

    @Override public void strafe(LivingEntity target) {
        float xSpeed = mob.closerThan(target, strafeDist) ? (float) (strafeDist / Math.max(target.distanceTo(mob), 1)) : 0;
        if (!mob.hasLineOfSight(target)) {
            if (tickStrafeZ++ % 20 == 0) shouldTurn = !shouldTurn;
        }
        float zSpeed = mob.hasLineOfSight(target) ? 0 : (float) ((strafeDist / Math.max(target.distanceTo(mob), 1)) * (shouldTurn ? 1 : -1));
        fastStrafe(mob, -Mth.clamp(xSpeed, 0, 20), zSpeed);
        mob.setYRot(Mth.rotateIfNecessary(mob.getYRot(), mob.yHeadRot, 0));
    }

    @Override
    protected boolean shouldMoveTowardsTarget() {
        boolean ownerNearby = owner != null && owner.distanceTo(mob) < TELEPORT_DISTANCE * 0.8;
        return ownerNearby && super.shouldMoveTowardsTarget();
    }

    protected boolean isOwnerFar() { return owner.distanceTo(mob) > TELEPORT_DISTANCE * 0.8; }

    protected void followOwner() {
        if (mob.distanceToSqr(owner) > startDist) {
            LookAction.lookAt(mob, owner);
            if (--timeToRecalcPath <= 0) {
                timeToRecalcPath = adjustedTickDelay(5);
                if (mob.distanceToSqr(owner) >= Mth.square(TELEPORT_DISTANCE))
                    teleportToOwner();
                moveToOwner();
            }
        }
    }

    protected void moveToOwner() {
        if (owner != null) {
            var vehicle = owner.getVehicle();
            Entity follow = owner;
            if (vehicle != null) {
                follow = vehicle;
                if (mob.distanceToSqr(vehicle) < Mth.square(4) && vehicle.canBeRiddenUnderFluidType(mob.getEyeInFluidType(), mob))
                    mob.startRiding(vehicle);
            }
            if (mob.distanceTo(owner) > 3 && vehicle != null) mob.stopRiding();
            navigation.moveTo(follow, speedModifier);
        }
    }

//    protected void dismountVehicle() {
//        boolean shouldDismount = false;
//        if (owner != null)
//            if (mob.distanceTo(owner) > 3 && mob.getVehicle() != null) shouldDismount = true;
//
//        if (target != null) {
//
//        }
//
//        if (shouldDismount) mob.stopRiding();
//    }

    protected void teleportToOwner() {
        BlockPos blockpos = owner.blockPosition();

        float yRad = owner.getYRot() * Mth.DEG_TO_RAD;
        float fx = -Mth.sin(yRad);
        float fz = -Mth.cos(yRad);

        for(int i = 0; i < 10; ++i) {
            int j = randomIntInclusive(-MAX_HORIZONTAL_DIST_TELEPORT, MAX_HORIZONTAL_DIST_TELEPORT);
            int k = randomIntInclusive(-MAX_VERTICAL_DIST_TELEPORT, MAX_VERTICAL_DIST_TELEPORT);
            int l = randomIntInclusive(-MAX_HORIZONTAL_DIST_TELEPORT, MAX_HORIZONTAL_DIST_TELEPORT);

            if (j * fx + l * fz > 0) continue;

            boolean flag = maybeTeleportTo(blockpos.getX() + j, blockpos.getY() + k, blockpos.getZ() + l);
            if (flag) return;
        }
    }

    private boolean maybeTeleportTo(int pX, int pY, int pZ) {
        if (Math.abs((double) pX - owner.getX()) < MIN_HORIZONTAL_DIST_TELEPORT && Math.abs((double) pZ - owner.getZ()) < MIN_HORIZONTAL_DIST_TELEPORT) {
            return false;
        } else if (!canTeleportTo(new BlockPos(pX, pY, pZ))) {
            return false;
        } else {
            mob.moveTo((double) pX + 0.5, pY, (double) pZ + 0.5, mob.getYRot(), mob.getXRot());
            navigation.stop();
            return true;
        }
    }

    private boolean canTeleportTo(BlockPos pPos) {
        BlockPathTypes blockpathtypes = WalkNodeEvaluator.getBlockPathTypeStatic(level, pPos.mutable());
        BlockPos blockpos = pPos.subtract(mob.blockPosition());
        boolean noCollision = level.noCollision(mob, mob.getBoundingBox().move(blockpos));

        if (blockpathtypes.equals(BlockPathTypes.WALKABLE))
            return noCollision;
        else {
            BlockState blockState = level.getBlockState(pPos.below());
            FluidState fluidState = level.getFluidState(pPos.below());
            return (level.containsAnyLiquid(mob.getBoundingBox().move(blockpos)) &&
                    !(blockState.is(FWBlockTags.BLOCK_PLANT_TELEPORT_BLACKLIST))
                    || fluidState.is(FWFluidTags.FLUID_PLANT_TELEPORT_BLACKLIST)) && noCollision;
        }
    }

    private int randomIntInclusive(int min, int max) { return mob.getRandom().nextInt(max - min + 1) + min; }

    @Override
    protected boolean shouldSprint() {
        var targetPos = navigation.getTargetPos();
        if (targetPos != null && mob.canSprint()) {
            var distToTarget = Math.sqrt(mob.distanceToSqr(targetPos.getX(), targetPos.getY(), targetPos.getZ()));
            var distRequired = TELEPORT_DISTANCE / 2;
            return distToTarget >= distRequired || owner != null && owner.isSprinting();
        }
        return super.shouldSprint();
    }

    public LivingEntity getOwner() { return owner; }
    public double getStartDist() { return startDist; }
    public double getStopDist() { return stopDist; }
}
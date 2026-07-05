package nokunami.floral_warfare.common.entity.ai.control;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PlantMoveControl extends MoveControl {
    public static final float MIN_SPEED = 5.0E-4F;
    public static final float MIN_SPEED_SQR = 2.5000003E-7F;
    protected static final int MAX_TURN = 90;
    protected boolean lookAtDirection = true;
    protected boolean sprintJumping = false;
    protected double distToSprint = 8;
    protected MoveOperation moveOperation = MoveOperation.WAIT;

    public PlantMoveControl(Mob mob) { super(mob); }

    public static void shouldLookAtDirection(Mob mob, boolean lookAtDirection) {
        if (mob.getMoveControl() instanceof PlantMoveControl plantMoveControl) plantMoveControl.shouldLookAtDirection(lookAtDirection);
    }

    public static void fastStrafe(Mob mob, float forward, float strafe) {
        if (mob.getMoveControl() instanceof PlantMoveControl plantMoveControl) plantMoveControl.fastStrafe(forward, strafe);
    }

    public static void sprintJumping(Mob mob, boolean sprintJumping) {
        if (mob.getMoveControl() instanceof PlantMoveControl plantMoveControl) plantMoveControl.setSprintJumping(sprintJumping);
    }

    public static void setSprintDistance(Mob mob, double sprint) {
        if (mob.getMoveControl() instanceof PlantMoveControl plantMoveControl) plantMoveControl.setSprintDistance(sprint);
    }

    @Override
    public void setWantedPosition(double pX, double pY, double pZ, double pSpeed) {
        wantedX = pX;
        wantedY = pY;
        wantedZ = pZ;
        speedModifier = pSpeed;
//        if (!isOperation1(MoveOperation.JUMPING)) {
//            setOperation1(MoveOperation.MOVE_TO);
//        }
        if (!isOperation(Operation.JUMPING) || sprintJumping) {
            setOperation(Operation.MOVE_TO);
        }
//        setOperation(Operation.MOVE_TO);
    }

    @Override
    public void strafe(float forward, float strafe) {
        setOperation(Operation.STRAFE);
        strafeForwards = forward;
        strafeRight = strafe;
        speedModifier = 0.25D;
    }

    public void fastStrafe(float forward, float strafe) {
        setOperation(Operation.STRAFE);
        strafeForwards = forward;
        strafeRight = strafe;
        speedModifier = 0.5D;
    }

    @Override
    public void tick() {
        float movementSpeed = (float) mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
        if (isOperation(Operation.STRAFE)) {
            float speed = (float) speedModifier * movementSpeed;
            float forwards = strafeForwards;
            float right = strafeRight;
            float f4 = Mth.sqrt(sqr(forwards) + sqr(right));
            if (f4 < 1) f4 = 1;

            f4 = speed / f4;
            forwards *= f4;
            right *= f4;
            float f5 = Mth.sin(mob.getYRot() * ((float) Math.PI / 180));
            float f6 = Mth.cos(mob.getYRot() * ((float) Math.PI / 180));
            float relativeX = forwards * f6 - right * f5;
            float relativeZ = right * f6 + forwards * f5;
            boolean isWalk = isWalkable(relativeX, relativeZ);
            if (!isWalk) {
                strafeForwards = 1.0F;
                strafeRight = 0.0F;
            }

            mob.setSpeed(speed);
            mob.setZza(strafeForwards);
            mob.setXxa(strafeRight);
            setOperation(Operation.WAIT);
        } else if (isOperation(Operation.MOVE_TO)) {
            setOperation(Operation.WAIT);
            double targetX = wantedX - mob.getX();
            double targetZ = wantedZ - mob.getZ();
            double targetY = wantedY - mob.getY();
            double targetSqr = sqr(targetX) + sqr(targetY) + sqr(targetZ);
            if (targetSqr < MIN_SPEED_SQR) {
                mob.setZza(0);
                return;
            }

//            PathNavigation navigation = mob.getNavigation();
//            NodeEvaluator nodeEvaluator = navigation.getNodeEvaluator();
//            if (navigation.getPath() != null) {
//                Path path = navigation.getPath();
//                if (path.getEndNode() != null) {
//                    Vec3 end = path.getEndNode().asVec3();
//                    mob.setSprinting(Mth.sqrt((float) mob.distanceToSqr(end)) > distToSprint);
//                }
//            } else {
//
//            }

            float targetAngle = (float) (Mth.atan2(targetZ, targetX) * (180 / Math.PI)) - MAX_TURN;
            if (lookAtDirection) {
                mob.setYRot(rotlerp(mob.getYRot(), targetAngle, MAX_TURN)); // TODO: HERE YOU ARE, I HAVE WORDS FOR YOU.
            }

            mob.setSpeed((float) (speedModifier * movementSpeed));
            shouldJump(new Vec3(targetX, targetY, targetZ));
        } else if (isOperation(Operation.JUMPING)) {
            mob.setSpeed((float) (speedModifier * movementSpeed));
            if (mob.onGround() && !sprintJumping) setOperation(Operation.WAIT);
        } else mob.setZza(0);
    }

    private void shouldJump(Vec3 target) {
        BlockPos pos = mob.blockPosition();
        BlockState state = mob.level().getBlockState(pos);
        VoxelShape voxelShape = state.getCollisionShape(mob.level(), pos);
        if (target.y > (double) mob.getStepHeight()
                && sqr(target.x) + sqr(target.z) < (double) Math.max(1, mob.getBbWidth())
                || !voxelShape.isEmpty() && mob.getY() < voxelShape.max(Direction.Axis.Y) + (double) pos.getY() && !state.is(BlockTags.DOORS)
                && !state.is(BlockTags.FENCES)) {
            mob.getJumpControl().jump();
            setOperation(Operation.JUMPING);
        }
    }

//    public boolean isWalkable(float relativeX, float relativeZ) {
//        PathNavigation path = mob.getNavigation();
//        NodeEvaluator nodeEvaluator = path.getNodeEvaluator();
//        int x = Mth.floor(mob.getX() + relativeX);
//        int z = Mth.floor(mob.getZ() + relativeZ);
//
//        BlockPathTypes blockPath = nodeEvaluator.getBlockPathType(mob.level(), x, mob.getBlockY(), z);
//        if (blockPath == BlockPathTypes.OPEN) {
//            for (int s = 0; s < mob.getMaxFallDistance(); s++) {
//                BlockPathTypes blockPath1 = nodeEvaluator.getBlockPathType(mob.level(), x, mob.getBlockY() - s, z);
//                if (blockPath1 == BlockPathTypes.WALKABLE)
//                    return true;
//            }
//        }
//        boolean canJump = nodeEvaluator.getBlockPathType(mob.level(), x, mob.getBlockY() + 1, z) == BlockPathTypes.WALKABLE;
//        if (nodeEvaluator.getBlockPathType(mob.level(), x + 1, mob.getBlockY() + 1, z) == BlockPathTypes.WALKABLE) {
//            canJump = true;
//        }
//        if (nodeEvaluator.getBlockPathType(mob.level(), x + 1, mob.getBlockY() + 1, z + 1) == BlockPathTypes.WALKABLE) {
//            canJump = true;
//        }
//        if (nodeEvaluator.getBlockPathType(mob.level(), x, mob.getBlockY() + 1, z + 1) == BlockPathTypes.WALKABLE) {
//            canJump = true;
//        }
//        if (nodeEvaluator.getBlockPathType(mob.level(), x - 1, mob.getBlockY() + 1, z) == BlockPathTypes.WALKABLE) {
//            canJump = true;
//        }
//        if (nodeEvaluator.getBlockPathType(mob.level(), x, mob.getBlockY() + 1, z - 1) == BlockPathTypes.WALKABLE) {
//            canJump = true;
//        }
//        if (nodeEvaluator.getBlockPathType(mob.level(), x - 1, mob.getBlockY() + 1, z - 1) == BlockPathTypes.WALKABLE) {
//            canJump = true;
//        }
//        if (canJump) {
//            mob.getJumpControl().jump();
//            return true;
//        }
//        return blockPath == BlockPathTypes.WALKABLE;
//    }
    public boolean isWalkable(float relativeX, float relativeZ) {
        NodeEvaluator nodeEvaluator = mob.getNavigation().getNodeEvaluator();
        int x = Mth.floor(mob.getX() + relativeX);
        int y = mob.getBlockY();
        int z = Mth.floor(mob.getZ() + relativeZ);
        int mobHeight = Mth.ceil(mob.getBbHeight());

        BlockPathTypes blockPath = nodeEvaluator.getBlockPathType(mob.level(), x, y, z);

        if (blockPath == BlockPathTypes.OPEN)
            for (int s = 0; s < mob.getMaxFallDistance(); s++)
                if (nodeEvaluator.getBlockPathType(mob.level(), x, y - s, z) == BlockPathTypes.WALKABLE)
                    return true;

//        // Jumping onto walkable ground at +1 (self + 6 neighbors)
//        int[][] offsets = {{0, 0}, {1, 0}, {1, 1}, {0, 1}, {-1, 0}, {0, -1}, {-1, -1}};
//        for (int[] offset : offsets)
//            if (nodeEvaluator.getBlockPathType(mob.level(), x + offset[0], y + 1, z + offset[1]) == BlockPathTypes.WALKABLE) {
//                mob.getJumpControl().jump();
//                return true;
//            }

        // Jumping onto walkable ground at +1 (self + all 8 neighbors), if there's clearance to jump
        if (hasHeadroom(nodeEvaluator, x, y, z, mobHeight)) {
            int[][] offsets = {
                    {0, 0},
                    {1, 0}, {1, 1}, {0, 1}, {-1, 0}, {0, -1}, {-1, -1}, {1, -1}, {-1, 1}
            };
            for (int[] offset : offsets) {
                int nx = x + offset[0];
                int nz = z + offset[1];
                boolean landingClear = nodeEvaluator.getBlockPathType(mob.level(), nx, y + 1, nz) == BlockPathTypes.WALKABLE;
                if (landingClear && hasHeadroom(nodeEvaluator, nx, y + 1, nz, mobHeight)) {
                    mob.getJumpControl().jump();
                    return true;
                }
            }
        }

        return blockPath == BlockPathTypes.WALKABLE;
    }

    private boolean hasHeadroom(NodeEvaluator nodeEvaluator, int x, int y, int z, int mobHeight) {
        for (int h = 1; h <= mobHeight; h++) {
            if (nodeEvaluator.getBlockPathType(mob.level(), x, y + h, z) == BlockPathTypes.BLOCKED) {
                return false;
            }
        }
        return true;
    }

    private float sqr(double value) { return (float) (value * value); }

    public void shouldLookAtDirection(boolean look) { lookAtDirection = look; }

    public void setSprintJumping(boolean b) { sprintJumping = b; }

    public void setSprintDistance(double distance) { distToSprint = distance; }

    private void setOperation(Operation moveOperation) { operation = moveOperation; }
    private boolean isOperation(Operation moveOperation) { return operation == moveOperation; }

    private void setOperation1(MoveOperation operation) { moveOperation = operation; }
    private boolean isOperation1(MoveOperation operation) { return moveOperation == operation; }
}

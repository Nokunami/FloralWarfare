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
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PlantMoveControl extends MoveControl {
    public static final float MIN_SPEED = 5.0E-4F;
    public static final float MIN_SPEED_SQR = 2.5000003E-7F;
    protected static final int MAX_TURN = 90;
    protected boolean lookAtDirection = true;

    public PlantMoveControl(Mob mob) { super(mob); }

    public static void shouldLookAtDirection(Mob mob, boolean lookAtDirection) {
        if (mob.getMoveControl() instanceof PlantMoveControl plantMoveControl) plantMoveControl.shouldLookAtDirection(lookAtDirection);
    }

    @Override
    public void tick() {
        float movementSpeed = (float) mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
        if (isOperation(Operation.STRAFE)) {
            float speed = (float) speedModifier * movementSpeed;
            float forwards = strafeForwards;
            float right = strafeRight;
//            float f4 = Mth.sqrt(forwards * forwards + right * right);
            float f4 = Mth.sqrt(sqr(forwards) + sqr(right));
            if (f4 < 1) f4 = 1;

            f4 = speed / f4;
            forwards *= f4;
            right *= f4;
            float f5 = Mth.sin(mob.getYRot() * ((float) Math.PI / 180));
            float f6 = Mth.cos(mob.getYRot() * ((float) Math.PI / 180));
            float f7 = forwards * f6 - right * f5;
            float f8 = right * f6 + forwards * f5;
            if (!isWalkable(f7, f8)) {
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

            float targetAngle = (float) (Mth.atan2(targetZ, targetX) * (180 / Math.PI)) - MAX_TURN;
            if (lookAtDirection) {
                mob.setYRot(rotlerp(mob.getYRot(), targetAngle, MAX_TURN)); // TODO: HERE YOU ARE, I HAVE WORDS FOR YOU.
            } else {
                mob.setZza(1);
            }

            mob.setSpeed((float) (speedModifier * movementSpeed));
            shouldJump(new Vec3(targetX, targetY, targetZ));
        } else if (isOperation(Operation.JUMPING)) {
            mob.setSpeed((float) (speedModifier * movementSpeed));
            if (mob.onGround()) setOperation(Operation.WAIT);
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

    private float sqr(double value) { return (float) (value * value); }

    public void shouldLookAtDirection(boolean look) { lookAtDirection = look; }

    private void setOperation(Operation moveOperation) { operation = moveOperation; }
    private boolean isOperation(Operation moveOperation) { return operation == moveOperation; }

    private boolean isWalkable(float relativeX, float relativeZ) {
        PathNavigation path = mob.getNavigation();
        NodeEvaluator nodeEvaluator = path.getNodeEvaluator();
        return nodeEvaluator.getBlockPathType(mob.level(), Mth.floor(mob.getX() + (double) relativeX), mob.getBlockY(), Mth.floor(mob.getZ() + (double) relativeZ)) == BlockPathTypes.WALKABLE;
    }
}

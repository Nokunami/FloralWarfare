package nokunami.floral_warfare.common.entity.ai.goal.plants.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import nokunami.floral_warfare.common.FWTags;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;

import java.util.EnumSet;

public class PlantFollowOwnerGoal extends Goal {
    public static final int TELEPORT_DISTANCE = 12;
    private static final int MIN_HORIZONTAL_DIST_TELEPORT = 1;
    private static final int MAX_HORIZONTAL_DIST_TELEPORT = 3;
    private static final int MAX_VERTICAL_DIST_TELEPORT = 1;
    private final BasePlant plant;
    private LivingEntity owner;
    private final LevelReader level;
    private double speedModifier;
    private final PathNavigation navigation;
    private int timeToRecalcPath;
    private final float stopDistance;
    private final float startDistance;
    private float oldWaterCost;
    private final boolean canFly;

    public PlantFollowOwnerGoal(BasePlant pTamable, double pSpeedModifier, float pStartDistance, float pStopDistance, boolean pCanFly) {
        plant = pTamable;
        level = pTamable.level();
        speedModifier = pSpeedModifier;
//        if (pTamable.getAttribute(Attributes.MOVEMENT_SPEED) != null)
//            speedModifier = pTamable.getAttributeValue(Attributes.MOVEMENT_SPEED);
        navigation = pTamable.getNavigation();
        startDistance = pStartDistance;
        stopDistance = pStopDistance;
        canFly = pCanFly;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        if (!(pTamable.getNavigation() instanceof GroundPathNavigation) && !(pTamable.getNavigation() instanceof FlyingPathNavigation)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    public boolean canUse() {
        LivingEntity livingentity = plant.getOwner();
        if (livingentity == null || livingentity.isSpectator() || unableToMove() || plant.distanceToSqr(livingentity) < Mth.square(startDistance)) {
            return false;
        } else {
            owner = livingentity;
            return true;
        }
    }

    public boolean canContinueToUse() {
        if (navigation.isDone()) {
            return false;
        } else if (unableToMove()) {
            return false;
        } else {
            return !(plant.distanceToSqr(owner) <= (double)(stopDistance * stopDistance));
        }
    }

    private boolean unableToMove() {
        return plant.isOrderedToSit() || plant.isPassenger() || plant.isLeashed();
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void start() {
        timeToRecalcPath = 0;
        oldWaterCost = plant.getPathfindingMalus(BlockPathTypes.WATER);
        plant.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
    }

    /**
     * Reset the task's internal state. Called when this task is interrupted by another one
     */
    public void stop() {
        owner = null;
        navigation.stop();
        plant.setPathfindingMalus(BlockPathTypes.WATER, oldWaterCost);
        if (plant.isSprinting()) plant.setSprinting(false);
    }

    /**
     * Keep ticking a continuous task that has already been started
     */
    public void tick() {
        plant.getLookControl().setLookAt(owner, 10.0F, plant.getMaxHeadXRot());
        if (--timeToRecalcPath <= 0) {
            timeToRecalcPath = adjustedTickDelay(10);
            if (plant.distanceToSqr(owner) >= Mth.square(TELEPORT_DISTANCE)) {
                teleportToOwner();
            } else {
                if (plant.distanceToSqr(owner) >= Mth.square(TELEPORT_DISTANCE / 2)) plant.setSprinting(true);
                navigation.moveTo(owner, speedModifier);
            }

        }
    }

    private void teleportToOwner() {
        BlockPos blockpos = owner.blockPosition();

        for(int i = 0; i < 10; ++i) {
            int j = randomIntInclusive(-MAX_HORIZONTAL_DIST_TELEPORT, MAX_HORIZONTAL_DIST_TELEPORT);
            int k = randomIntInclusive(-MAX_VERTICAL_DIST_TELEPORT, MAX_VERTICAL_DIST_TELEPORT);
            int l = randomIntInclusive(-MAX_HORIZONTAL_DIST_TELEPORT, MAX_HORIZONTAL_DIST_TELEPORT);
            boolean flag = maybeTeleportTo(blockpos.getX() + j, blockpos.getY() + k, blockpos.getZ() + l);
            if (flag) {
                return;
            }
        }

    }

    private boolean maybeTeleportTo(int pX, int pY, int pZ) {
        if (Math.abs((double)pX - owner.getX()) < MIN_HORIZONTAL_DIST_TELEPORT && Math.abs((double)pZ - owner.getZ()) < MIN_HORIZONTAL_DIST_TELEPORT) {
            return false;
        } else if (!canTeleportTo(new BlockPos(pX, pY, pZ))) {
            return false;
        } else {
            plant.moveTo((double)pX + 0.5D, pY, (double)pZ + 0.5D, plant.getYRot(), plant.getXRot());
            navigation.stop();
            return true;
        }
    }

    private boolean canTeleportTo(BlockPos pPos) {
        BlockPathTypes blockpathtypes = WalkNodeEvaluator.getBlockPathTypeStatic(level, pPos.mutable());
        BlockPos blockpos = pPos.subtract(plant.blockPosition());
        boolean noCollision = level.noCollision(plant, plant.getBoundingBox().move(blockpos));

        if (blockpathtypes.equals(BlockPathTypes.WALKABLE))
            return noCollision;
        else {
            BlockState blockState = level.getBlockState(pPos.below());
            FluidState fluidState = level.getFluidState(pPos.below());
            return (level.containsAnyLiquid(plant.getBoundingBox().move(blockpos)) &&
                    !(blockState.is(FWTags.BLOCK_PLANT_TELEPORT_BLACKLIST)) || fluidState.is(FWTags.FLUID_PLANT_TELEPORT_BLOCKLIST))
                    && noCollision;
        }

//        if (blockpathtypes != BlockPathTypes.WALKABLE) {
//            return false;
//        } else {
//            BlockState blockstate = level.getBlockState(pPos.below());
//            if (!canFly && blockstate.getBlock() instanceof LeavesBlock) {
//                return false;
//            } else {
//                BlockPos blockpos = pPos.subtract(tamable.blockPosition());
//                return level.noCollision(tamable, tamable.getBoundingBox().move(blockpos));
//            }
//        }
    }

    private int randomIntInclusive(int pMin, int pMax) {
        return plant.getRandom().nextInt(pMax - pMin + 1) + pMin;
    }
}
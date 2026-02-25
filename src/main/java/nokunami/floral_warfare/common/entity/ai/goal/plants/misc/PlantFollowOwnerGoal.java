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
import nokunami.floral_warfare.common.tag.FWBlockTags;
import nokunami.floral_warfare.common.tag.FWFluidTags;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;

import java.util.EnumSet;

public class PlantFollowOwnerGoal extends Goal {
    public static final int TELEPORT_DISTANCE = 16;
    private static final int MIN_HORIZONTAL_DIST_TELEPORT = 2;
    private static final int MAX_HORIZONTAL_DIST_TELEPORT = 5;
    private static final int MAX_VERTICAL_DIST_TELEPORT = 2;
    private final AbstractPlant plant;
    private LivingEntity owner;
    private final LevelReader level;
    private double speedModifier;
    private double speedModifier1;
    private final PathNavigation navigation;
    private int timeToRecalcPath;
    private final float stopDist;
    private final float startDist;
    private float oldWaterCost;
    private final boolean canFly;

    public PlantFollowOwnerGoal(AbstractPlant abstractPlant, double speed, float startDistance, float stopDistance, boolean canFly) {
        plant = abstractPlant;
        level = abstractPlant.level();
        speedModifier = speed;
        speedModifier1 = speedModifier;
        navigation = abstractPlant.getNavigation();
        startDist = startDistance;
        stopDist = stopDistance;
        this.canFly = canFly;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
        if (!(abstractPlant.getNavigation() instanceof GroundPathNavigation) && !(abstractPlant.getNavigation() instanceof FlyingPathNavigation)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    public boolean canUse() {
        LivingEntity livingentity = plant.getOwner();
        if (livingentity == null || livingentity.isSpectator() || unableToMove() || plant.distanceToSqr(livingentity) < Mth.square(startDist)) {
            return false;
        } else {
            owner = livingentity;
            return true;
        }
    }

    public boolean canContinueToUse() {
        return !(plant.distanceToSqr(owner) <= Mth.square(stopDist)) && !(navigation.isDone() || unableToMove());
    }

    private boolean unableToMove() { return plant.isOrderedToSit() || plant.isPlantSleeping() || plant.isPassenger() || plant.isLeashed() || !plant.isAbleToMove(); }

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
            timeToRecalcPath = adjustedTickDelay(5);
            if (plant.distanceToSqr(owner) >= Mth.square(TELEPORT_DISTANCE)) {
                teleportToOwner();
            } else {
                if (plant.distanceToSqr(owner) >= Mth.square(TELEPORT_DISTANCE / 2)) plant.setSprinting(true);
                if (owner.getVehicle() != null) {
                    navigation.moveTo(owner.getVehicle(), speedModifier);
                    if (plant.distanceToSqr(owner.getVehicle()) < Mth.square(4)) plant.startRiding(owner.getVehicle());
                } else {
                    plant.stopRiding();
                    navigation.moveTo(owner, speedModifier);
                }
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
                    !(blockState.is(FWBlockTags.BLOCK_PLANT_TELEPORT_BLACKLIST)) || fluidState.is(FWFluidTags.FLUID_PLANT_TELEPORT_BLOCKLIST))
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
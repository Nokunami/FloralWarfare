package nokunami.floral_warfare.common.entity.ai.navigation;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

//TODO: im sleep deprived.
public class CustomGroundPathNavigation extends GroundPathNavigation {
    private boolean avoidSun;

    public CustomGroundPathNavigation(Mob pMob, Level pLevel) {
        super(pMob, pLevel);
    }

    @Override
    protected @NotNull PathFinder createPathFinder(int pMaxVisitedNodes) {
        nodeEvaluator = new WalkNodeEvaluator();
        nodeEvaluator.setCanPassDoors(true);
        return new PathFinder(nodeEvaluator, pMaxVisitedNodes);
    }

    /**
     * If on ground or swimming and can swim
     */
    protected boolean canUpdatePath() { return mob.onGround() || isInLiquid() || mob.isPassenger(); }

    protected @NotNull Vec3 getTempMobPos() { return new Vec3(mob.getX(), getSurfaceY(), mob.getZ()); }

    /**
     * Returns path to given BlockPos
     */
    public @NotNull Path createPath(@NotNull BlockPos pPos, int pAccuracy) {
        if (level.getBlockState(pPos).isAir()) {
            BlockPos blockpos;
            for(blockpos = pPos.below(); blockpos.getY() > level.getMinBuildHeight() && level.getBlockState(blockpos).isAir(); blockpos = blockpos.below()) {
            }

            if (blockpos.getY() > level.getMinBuildHeight()) {
                return super.createPath(blockpos.above(), pAccuracy);
            }

            while(blockpos.getY() < level.getMaxBuildHeight() && level.getBlockState(blockpos).isAir()) {
                blockpos = blockpos.above();
            }

            pPos = blockpos;
        }

        if (!level.getBlockState(pPos).isSolid()) {
            return super.createPath(pPos, pAccuracy);
        } else {
            BlockPos blockpos1;
            for(blockpos1 = pPos.above(); blockpos1.getY() < level.getMaxBuildHeight() && level.getBlockState(blockpos1).isSolid(); blockpos1 = blockpos1.above()) {
            }

            return super.createPath(blockpos1, pAccuracy);
        }
    }

    /**
     * Returns a path to the given entity or null
     */
    public @NotNull Path createPath(Entity pEntity, int pAccuracy) {
        return createPath(pEntity.blockPosition(), pAccuracy);
    }

    /**
     * Gets the safe pathing Y position for the entity depending on if it can path swim or not
     */
    private int getSurfaceY() {
        if (mob.isInWater() && canFloat()) {
            int i = mob.getBlockY();
            BlockState blockstate = level.getBlockState(BlockPos.containing(mob.getX(), (double)i, mob.getZ()));
            int j = 0;

            while(blockstate.is(Blocks.WATER)) {
                ++i;
                blockstate = level.getBlockState(BlockPos.containing(mob.getX(), (double)i, mob.getZ()));
                ++j;
                if (j > 16) {
                    return mob.getBlockY();
                }
            }

            return i;
        } else {
            return Mth.floor(mob.getY() + 0.5D);
        }
    }

    /**
     * Trims path data from the end to the first sun covered block
     */
    protected void trimPath() {
        super.trimPath();
        if (shouldAvoidSun()) {
            if (level.canSeeSky(BlockPos.containing(mob.getX(), mob.getY() + 0.5D, mob.getZ()))) {
                return;
            }

            for(int i = 0; i < path.getNodeCount(); ++i) {
                Node node = path.getNode(i);
                if (level.canSeeSky(new BlockPos(node.x, node.y, node.z))) {
                    path.truncateNodes(i);
                    return;
                }
            }
        }

    }

    protected boolean hasValidPathType(@NotNull BlockPathTypes type) {
        return switch (type) {
            case WATER, LAVA -> false;
            default -> type != BlockPathTypes.OPEN;
        };
    }

    public void setCanOpenDoors(boolean pCanOpenDoors) { nodeEvaluator.setCanOpenDoors(pCanOpenDoors); }
    public boolean canPassDoors() { return nodeEvaluator.canPassDoors(); }

    public void setCanPassDoors(boolean pCanPassDoors) { nodeEvaluator.setCanPassDoors(pCanPassDoors); }
    public boolean canOpenDoors() { return nodeEvaluator.canPassDoors(); }

    public void setAvoidSun(boolean pAvoidSun) { avoidSun = pAvoidSun; }
    public boolean shouldAvoidSun() { return avoidSun; }

    public void setCanWalkOverFences(boolean pCanWalkOverFences) { nodeEvaluator.setCanWalkOverFences(pCanWalkOverFences); }
}
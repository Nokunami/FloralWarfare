package nokunami.floral_warfare.common.entity.ai.navigation;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CustomPathNavigation extends PathNavigation {

    public CustomPathNavigation(Mob mob, Level level) { super(mob, level); }

    @Override
    protected @NotNull PathFinder createPathFinder(int maxVisitedNodes) {
        nodeEvaluator = new WalkNodeEvaluator();
        nodeEvaluator.setCanWalkOverFences(true);
        return new PathFinder(nodeEvaluator, maxVisitedNodes);
    }

    @Override
    protected @NotNull Vec3 getTempMobPos() {
        return new Vec3(mob.getX(), getSurfaceY(), mob.getZ());
    }

    @Override protected boolean canUpdatePath() { return mob.onGround() || isInLiquid() || mob.isPassenger(); }

    private int getSurfaceY() {
        if (this.mob.isInWater() && this.canFloat()) {
            int i = this.mob.getBlockY();
            BlockState blockstate = this.level.getBlockState(BlockPos.containing(this.mob.getX(), (double)i, this.mob.getZ()));
            int j = 0;

            while(blockstate.is(Blocks.WATER)) {
                ++i;
                blockstate = this.level.getBlockState(BlockPos.containing(this.mob.getX(), (double)i, this.mob.getZ()));
                ++j;
                if (j > 16) {
                    return this.mob.getBlockY();
                }
            }

            return i;
        } else {
            return Mth.floor(this.mob.getY() + 0.5D);
        }
    }

    @Override
    public @Nullable Path createPath(@NotNull BlockPos pos, int accuracy) {
        if (this.level.getBlockState(pos).isAir()) {
            BlockPos blockpos;
            for(blockpos = pos.below(); blockpos.getY() > this.level.getMinBuildHeight() && this.level.getBlockState(blockpos).isAir(); blockpos = blockpos.below()) {
            }

            if (blockpos.getY() > this.level.getMinBuildHeight()) {
                return super.createPath(blockpos.above(), accuracy);
            }

            while(blockpos.getY() < this.level.getMaxBuildHeight() && this.level.getBlockState(blockpos).isAir()) {
                blockpos = blockpos.above();
            }

            pos = blockpos;
        }

        if (!level.getBlockState(pos).isSolid()) {
            return super.createPath(pos, accuracy);
        } else {
            BlockPos blockpos1;
            for(blockpos1 = pos.above(); blockpos1.getY() < this.level.getMaxBuildHeight() && this.level.getBlockState(blockpos1).isSolid(); blockpos1 = blockpos1.above()) {
            }

            return super.createPath(blockpos1, accuracy);
        }
    }

    @Override
    public @Nullable Path createPath(@NotNull Entity entity, int accuracy) {
        return createPath(entity.blockPosition(), accuracy);
    }

//    @Override
//    protected void trimPath() {
//        super.trimPath();
//        if (this.avoidSun) {
//            if (this.level.canSeeSky(BlockPos.containing(this.mob.getX(), this.mob.getY() + 0.5D, this.mob.getZ()))) {
//                return;
//            }
//
//            for(int i = 0; i < this.path.getNodeCount(); ++i) {
//                Node node = this.path.getNode(i);
//                if (this.level.canSeeSky(new BlockPos(node.x, node.y, node.z))) {
//                    this.path.truncateNodes(i);
//                    return;
//                }
//            }
//        }
//    }


}
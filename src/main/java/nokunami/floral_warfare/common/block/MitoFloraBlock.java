package nokunami.floral_warfare.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.registries.FWItems;
import org.jetbrains.annotations.NotNull;

public class MitoFloraBlock extends CropBlock {
    private static final VoxelShape[] SHAPE_BY_AGE = new VoxelShape[]{
            Block.box(0, 0, 0, 16, 2, 16),
            Block.box(0, 0, 0, 16, 3, 16), 
            Block.box(0, 0, 0, 16, 4, 16), 
            Block.box(0, 0, 0, 16, 5, 16), 
            Block.box(0, 0, 0, 16, 6, 16), 
            Block.box(0, 0, 0, 16, 7, 16), 
            Block.box(0, 0, 0, 16, 8, 16), 
            Block.box(0, 0, 0, 16, 9, 16)
    };

    public MitoFloraBlock(Properties properties) { super(properties); }

    protected @NotNull ItemLike getBaseSeedId() { return FWItems.MITO_SEED.get(); }

    public @NotNull VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return SHAPE_BY_AGE[getAge(state)];
    }

    @Override public @NotNull IntegerProperty getAgeProperty() { return super.getAgeProperty(); }
}
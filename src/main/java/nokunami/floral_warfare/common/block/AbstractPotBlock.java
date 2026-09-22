package nokunami.floral_warfare.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.ids.InteractionIds;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings("deprecation")
public abstract class AbstractPotBlock extends Block implements SimpleWaterloggedBlock {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final BooleanProperty OCCUPIED = BlockStateProperties.OCCUPIED;
    protected VoxelShape EMPTY_POT = Shapes.join(Shapes.or(
            box(1, 0, 1, 15, 7, 15), box(0, 7, 0, 16, 12, 16)),
            box(2, 7, 2, 14, 12, 14),
            BooleanOp.ONLY_FIRST);
    protected VoxelShape FILLED_POT = Shapes.join(Shapes.or(
            box(1, 0, 1, 15, 11, 15), box(0, 7, 0, 16, 12, 16)),
            box(2, 11, 2, 14, 12, 14),
            BooleanOp.ONLY_FIRST);
    protected final Map<Item, PotInteraction> interactions;

    public AbstractPotBlock(Properties properties, Map<Item, PotInteraction> interactions) {
        super(properties);
        this.interactions = interactions;
        registerDefaultState(stateDefinition.any().setValue(WATERLOGGED, Boolean.FALSE).setValue(OCCUPIED, false));
    }

    public static void setOccupied(AbstractPlant plant, Level level, boolean occupied) {
        if (plant.isPotted() && plant.getPotPos().isPresent()) {
            var pos = new BlockPos(plant.getPotPos().get());
            var state = level.getBlockState(pos);
            if (state.getBlock() instanceof AbstractPotBlock) {
                level.setBlock(pos, state.setValue(OCCUPIED, occupied), 3);
            }
        }
    }

    public static boolean isOccupied(AbstractPlant plant, Level level) {
        var pos = plant.blockPosition();
        var state = level.getBlockState(pos);
        if (state.getBlock() instanceof AbstractPotBlock) {
            return state.getValue(OCCUPIED);
        }
        return false;
    }

    public static Map<Item, PotInteraction> getPotType(AbstractPlant plant, Level level) {
        var pos = plant.blockPosition();
        var state = level.getBlockState(pos);
        if (state.getBlock() instanceof AbstractPotBlock pot) {
            return pot.getInteractions();
        }
        return null;
    }

    @Override public @Nullable PushReaction getPistonPushReaction(BlockState state) {
        state.setValue(OCCUPIED, false);
        return PushReaction.NORMAL;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED, OCCUPIED);
    }

    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState shape, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return isSolid(shape) ? FILLED_POT : EMPTY_POT;
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        FluidState fluidstate = pContext.getLevel().getFluidState(pContext.getClickedPos());
        boolean flag = fluidstate.getType() == Fluids.WATER;
        return Objects.requireNonNull(super.getStateForPlacement(pContext)).setValue(WATERLOGGED, flag);
    }

    @Override
    public @NotNull FluidState getFluidState(@NotNull BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    public Map<Item, PotInteraction> getInteractions() { return interactions; }

    @Override
    public @NotNull InteractionResult use(@NotNull BlockState state, @NotNull Level level, @NotNull BlockPos pos, Player player, @NotNull InteractionHand hand, @NotNull BlockHitResult hit) {
        ItemStack itemstack = player.getItemInHand(hand);
        PotInteraction potInteraction = interactions.get(itemstack.getItem());
        if (state.getValue(OCCUPIED)) {
            player.displayClientMessage(Component.translatableWithFallback(InteractionIds.occupiedPot, "Pot is occupied"), true);
            return InteractionResult.CONSUME;
        } else {
            ItemStack itemStack = player.getItemInHand(hand);
            if (itemStack.getItem() instanceof SeedPacketItem packetItem) {
                if (level.isClientSide) return InteractionResult.CONSUME;
                else if (state.getValue(OCCUPIED)) {
                    player.displayClientMessage(Component.translatableWithFallback(InteractionIds.occupiedPot, "Pot is occupied"), true);
                } else return packetItem.plantOnPot(interactions, level, player, itemStack, pos);
            }
            return potInteraction.interact(state, level, pos, player, hand, itemstack);
        }
    }

    protected double getContentHeight(BlockState state) { return 0; }

    protected boolean isEntityInsideContent(BlockState state, BlockPos pos, Entity entity) {
        return entity.getY() < (double) pos.getY() + getContentHeight(state) && entity.getBoundingBox().maxY > (double) pos.getY() + 0.25D;
    }

    @Override public boolean hasAnalogOutputSignal(@NotNull BlockState state) { return true; }

    @Override
    public int getAnalogOutputSignal(BlockState state, @NotNull Level level, @NotNull BlockPos pos) {
        return state.getValue(OCCUPIED) ? 15 : 0;
    }

    public abstract boolean isSolid(BlockState state);

    @Override
    public boolean isPathfindable(@NotNull BlockState state, @NotNull BlockGetter level, @NotNull BlockPos pos, @NotNull PathComputationType type) {
        return false;
    }

    public ItemStack getBlockItem() { return new ItemStack(FWBlocks.GARDEN_POT.get()); }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        return getBlockItem();
    }
}
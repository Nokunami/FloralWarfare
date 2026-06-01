package nokunami.floral_warfare.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import nokunami.floral_warfare.common.block.entity.ZenBeaconBlockEntity;
import nokunami.floral_warfare.common.registries.FWBlockEntities;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.common.gardenOps.GardenRaidUtil.GRUtil;

@SuppressWarnings("deprecation")
public class ZenBeaconBlock extends BaseEntityBlock {
    protected VoxelShape SHAPE = Shapes.join(Shapes.or(
            box(0, 0, 0, 16, 2, 16), box(1, 2, 1, 15, 14, 15)),
            Shapes.empty(),
            BooleanOp.ONLY_FIRST);

    public ZenBeaconBlock() { super(Properties.of()); }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state) {
        return new ZenBeaconBlockEntity(pos, state);
    }

//    @Override
//    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
//        return SHAPE;
//    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState state) { return RenderShape.MODEL; }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        return level.isClientSide ? createTickerHelper(type, FWBlockEntities.ZEN_BEACON.get(), ZenBeaconBlockEntity::clientTick) : createTickerHelper(type, FWBlockEntities.ZEN_BEACON.get(), ZenBeaconBlockEntity::tick);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
//        if (!level.isClientSide) {
//            if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
//                if (!((FWServerLevelAccessor) serverLevel).FW$isGardenInvaded(serverPlayer.blockPosition())) {
//                    ((FWServerLevelAccessor) serverLevel).FW$getGardenRaids().createOrExtendRaid(serverPlayer);
//                    return InteractionResult.CONSUME;
//                }
//            }
//        }
        if (player instanceof ServerPlayer serverPlayer) {
            ServerLevel serverLevel = serverPlayer.serverLevel();
            var raid = GRUtil(serverLevel);
//            if (!((FWServerLevelAccessor) serverLevel).FW$isGardenInvaded(serverPlayer.blockPosition())) {
            if (!raid.isGardenInvaded(serverPlayer.blockPosition())) {
//                ((FWServerLevelAccessor) serverLevel).FW$getGardenRaids().createOrExtendRaid(serverPlayer);
                raid.get().createOrExtendRaid(serverPlayer);
                return InteractionResult.SUCCESS;
            }
        }

        return super.use(state, level, pos, player, hand, hitResult);
    }
}
package nokunami.floral_warfare.common.block.entity;

import com.Harbinger.Spore.Sblocks.CDUBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import nokunami.floral_warfare.common.registries.FWBlockEntities;

public class ZenBeaconBlockEntity extends BlockEntity {
    private int tick;

    public ZenBeaconBlockEntity(BlockPos pos, BlockState blockState) {
        super(FWBlockEntities.ZEN_BEACON.get(), pos, blockState);
    }

    public int getClientTicks() { return tick; }

    public static void tick(Level level, BlockPos pos, BlockState state, ZenBeaconBlockEntity blockEntity) {

    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, ZenBeaconBlockEntity blockEntity) {
        blockEntity.tick++;
    }

    public static <E extends BlockEntity> void serverTick(Level level, BlockPos blockPos, BlockState blockState, ZenBeaconBlockEntity blockEntity) {
        if (CDUBlock.isCDUUsable(blockPos,blockEntity.level)) {
//            if (blockEntity.getFuel() > 0 && !level.isClientSide){
//                blockEntity.fuel--;
//                if (blockEntity.getFuel() % 100 == 0){
//                    blockEntity.cleanInfection(blockPos);
//                }
//                if (blockEntity.getFuel() % 80 == 0){
//                    level.playSound(null,blockPos, Ssounds.CDU_AMBIENT.get(), SoundSource.BLOCKS,1,1);
//                }
//            }
        }
    }
}

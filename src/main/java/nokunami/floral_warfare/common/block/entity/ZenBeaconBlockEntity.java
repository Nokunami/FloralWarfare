package nokunami.floral_warfare.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import nokunami.floral_warfare.common.registries.FWBlockEntities;

public class ZenBeaconBlockEntity extends BlockEntity {

    public ZenBeaconBlockEntity(BlockPos pos, BlockState blockState) {
        super(FWBlockEntities.ZEN_BEACON.get(), pos, blockState);
    }


}

package nokunami.floral_warfare.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractGraveBlock extends BaseEntityBlock {

    protected AbstractGraveBlock(Properties pProperties) {
        super(pProperties);
    }
}

package nokunami.floral_warfare.common.block;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Map;

public class CollectorsPotBlock extends AbstractPotBlock {

    public CollectorsPotBlock(Properties properties, Map<Item, PotInteraction> interactions) {
        super(properties, interactions);
    }

    @Override
    public boolean isSolid(BlockState state) {
        return false;
    }
}

package nokunami.floral_warfare.common.block;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Map;

import static nokunami.floral_warfare.common.registries.FWBlocks.GARDEN_POT;

public class FilledPotBlock extends AbstractPotBlock {
    public final boolean isSolidContent;

    public FilledPotBlock(Map<Item, PotInteraction> interactionMap, boolean solid) {
        super(BlockBehaviour.Properties.copy(GARDEN_POT.get()), interactionMap);
        isSolidContent = solid;
    }

    @Override public boolean isSolid(BlockState state) { return isSolidContent; }
}
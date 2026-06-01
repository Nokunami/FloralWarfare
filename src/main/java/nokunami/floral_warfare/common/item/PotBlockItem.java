package nokunami.floral_warfare.common.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class PotBlockItem extends BlockItem {
    protected final Block pot;

    public PotBlockItem(Block block, Block filledPot, Properties properties) {
        super(block, properties);
        pot = filledPot;
    }

    @Override
    public void registerBlocks(@NotNull Map<Block, Item> blockItemMap, @NotNull Item item) {
        super.registerBlocks(blockItemMap, item);
        blockItemMap.put(pot, item);
    }

    @Override
    public void removeFromBlockToItemMap(Map<Block, Item> blockToItemMap, Item itemIn) {
        super.removeFromBlockToItemMap(blockToItemMap, itemIn);
        blockToItemMap.remove(pot);
    }
}

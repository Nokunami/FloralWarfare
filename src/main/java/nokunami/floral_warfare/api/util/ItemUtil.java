package nokunami.floral_warfare.api.util;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.item.SeedPacketItem;

public class ItemUtil {

    public static int getSunCountFromPacket(ItemStack stack, Level level) {
        if (stack != null && stack.getItem() instanceof SeedPacketItem packetItem) {
            var packetedPlant = packetItem.getType(stack.getTag()).create(level);
            return packetedPlant instanceof AbstractPlant plant ? plant.getSunCost() : 0;
        }
        return 0;
    }

    public static boolean isPacketModified(ItemStack stack) {
        return stack.getOrCreateTag().contains("ModifiedPacket");
    }
}

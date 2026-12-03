package nokunami.floral_warfare.api.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import nokunami.floral_warfare.common.entity.plants.AbstractPlant;
import nokunami.floral_warfare.common.item.SeedPacketItem;

import javax.annotation.Nullable;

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

    public static float getTamedDiscount(@Nullable ItemStack stack) {
        if (stack == null) return 1;
        var tag = stack.getOrCreateTag();
        var health = tag.getFloat("Health");
        var maxHealth = tag.getFloat("MaxHealth");
        return isPacketModified(stack) && tag.contains("Tamed") ? (
                tag.contains("Health") && tag.contains("MaxHealth") && maxHealth > 0 ?
                        1 - (health / maxHealth) : 1
        ) : 1;
    }
}

package nokunami.floral_warfare.common.inventory.tooltip;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public class SeedPacketTooltip implements TooltipComponent {
    private EntityType<?> entityType;
    private ItemStack seedPackStack;

    public SeedPacketTooltip(EntityType<?> type, ItemStack stack) {
        entityType = type;
        seedPackStack = stack;
    }

    public EntityType<?> getEntityType() { return entityType; }
    public ItemStack getSeedPackStack() { return seedPackStack; }
}

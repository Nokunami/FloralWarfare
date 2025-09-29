package nokunami.floral_warfare.common.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ZombieArmorItem extends Item implements Equipable {
    public EquipmentSlot slot;

    public ZombieArmorItem(int durability, EquipmentSlot slot, Properties properties) {
        super(properties.defaultDurability(durability));
        this.slot = slot;
    }

    @Override
    public @NotNull EquipmentSlot getEquipmentSlot() {
        return slot;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, List<Component> tooltip, @NotNull TooltipFlag advanced) {
        tooltip.add(Component.translatableWithFallback("item.floral_warafre.zombie_armo_desc", "When zombies wear this, they think it protects them... probably won't work on you though.").withStyle(ChatFormatting.GRAY));
    }
}

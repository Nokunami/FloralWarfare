package nokunami.floral_warfare.common.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class DyeablePlantCosmeticItem extends PlantCosmeticItem implements DyeableLeatherItem {
    int fallbackColor;

    public DyeablePlantCosmeticItem(int defaultColor, EquipmentSlot equipmentSlot, Properties properties, Supplier<? extends EntityType<?>> cosmeticType) {
        super(equipmentSlot, properties, cosmeticType);
        fallbackColor = defaultColor;
    }

    @Override
    public int getColor(ItemStack pStack) {
        CompoundTag compoundtag = pStack.getTagElement("display");
        return compoundtag != null && compoundtag.contains("color", 99) ? compoundtag.getInt("color") : fallbackColor;
    }
}

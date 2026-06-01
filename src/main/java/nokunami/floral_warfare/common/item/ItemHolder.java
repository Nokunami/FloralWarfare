package nokunami.floral_warfare.common.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.registries.RegistryObject;

public class ItemHolder {
    public final RegistryObject<Item> object;
    public final Item item;

    public ItemHolder(RegistryObject<Item> supplier) {
        object = supplier;
        item = null;
    }
    public ItemHolder(Item item) {
        object = null;
        this.item = item;
    }
    public ItemHolder() {
        object = null;
        item = null;
    }

    public ItemStack getStack() { return object != null ? new ItemStack(object.get()) : ItemStack.EMPTY; }

    public Item getItem() { return item != null ? item : object != null ? object.get() : Items.AIR; }
}

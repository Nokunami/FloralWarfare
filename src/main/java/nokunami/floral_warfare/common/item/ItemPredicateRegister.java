package nokunami.floral_warfare.common.item;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import nokunami.floral_warfare.common.registries.FWItems;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class ItemPredicateRegister {

    public static void register() {
        peaType(FWItems.PEA_SEED.get());
    }

    private static void peaType(Item item) {
        ItemProperties.register(item, new ResourceLocation(FWID, "snow_pea"), (itemStack, level, entity, i) -> itemStack.getOrCreateTag().getInt("SnowPea"));
        ItemProperties.register(item, new ResourceLocation(FWID, "fire_pea"), (itemStack, level, entity, i) -> itemStack.getOrCreateTag().getInt("FirePea"));
    }
}

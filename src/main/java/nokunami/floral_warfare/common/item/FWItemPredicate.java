package nokunami.floral_warfare.common.item;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.id;

public class FWItemPredicate {
    public static ResourceLocation DEGRADATION = id("degradation");

    public static void init() {
        peaType(FWItems.PEA_SEED.get());

        itemDegradation(FWItems.ZombieItems.SAFETY_CONE);
        itemDegradation(FWItems.ZombieItems.STAINED_BUCKET);

        itemDegradation(FWItems.ZombieItems.MONUMENTAL_CONE);
        itemDegradation(FWItems.ZombieItems.SACRED_BUCKET);

        itemDegradation(FWItems.ZombieItems.PIRATE_CONE);
        itemDegradation(FWItems.ZombieItems.PIRATE_BUCKET);

        itemDegradation(FWItems.ZombieItems.ROWDY_CONE);
        itemDegradation(FWItems.ZombieItems.TOUGH_BUCKET);
    }

    private static void peaType(Item item) {
        ItemProperties.register(item, new ResourceLocation(FWID, "snow_pea"), (itemStack, level, entity, i) -> itemStack.getOrCreateTag().getInt("SnowPea"));
        ItemProperties.register(item, new ResourceLocation(FWID, "fire_pea"), (itemStack, level, entity, i) -> itemStack.getOrCreateTag().getInt("FirePea"));
    }

    private static void itemDegradation(Supplier<Item> item) {
        ItemProperties.register(item.get(), DEGRADATION, (itemStack, level, entity, i)
                -> (float) itemStack.getItem().getDamage(itemStack) / itemStack.getItem().getMaxDamage(itemStack));
    }
}

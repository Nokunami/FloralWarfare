package nokunami.floral_warfare.common.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWItemTags {
    public static final TagKey<Item> PACKET_CAN_PLANT_ON = FWItem("seed_packet/can_plant_on");
    public static final TagKey<Item> PACKET_CAN_PLANT_AROUND = FWItem("seed_packet/can_plant_around");
    public static final TagKey<Item> WATERING_CANS = FWItem("watering_cans");
    public static final TagKey<Item> CONES = FWItem("zombie/cones");
    public static final TagKey<Item> BUCKETS = FWItem("zombie/buckets");
    public static final TagKey<Item> MAGNETIC_ITEMS = FWItem("magnetic_items");
    public static final TagKey<Item> ALEXS_CAVES_MAGNETIC = baseItemTag("alexscaves", "ferromagnetic_items");

    public static TagKey<Item> FWItem(String path) {
        return baseItemTag(FWID, path);
    }

    public static TagKey<Item> baseItemTag(String id, String path) {
        return TagKey.create(Registries.ITEM, new ResourceLocation(id, path));
    }
}

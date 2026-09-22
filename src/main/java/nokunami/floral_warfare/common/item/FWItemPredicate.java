package nokunami.floral_warfare.common.item;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.registries.FWItems;

import java.util.function.Supplier;

public class FWItemPredicate {
    public static ResourceLocation DEGRADATION = FloralWarfare.fwId("degradation");
    public static ResourceLocation UPGRADE_PACKET = FloralWarfare.fwId("modified_packet");
    public static ResourceLocation WATERING = FloralWarfare.fwId("watering");
    public static ResourceLocation COMMAND = FloralWarfare.fwId("command");

    public static void init() {
        peaType(FWItems.PEA_SEED.get());

        itemDegradation(FWItems.ZombieItems.SAFETY_CONE);
        itemDegradation(FWItems.ZombieItems.STAINED_BUCKET);

//        itemDegradation(FWItems.ZombieItems.MONUMENTAL_CONE);
//        itemDegradation(FWItems.ZombieItems.SACRED_BUCKET);
//
//        itemDegradation(FWItems.ZombieItems.PIRATE_CONE);
//        itemDegradation(FWItems.ZombieItems.PIRATE_BUCKET);
//
//        itemDegradation(FWItems.ZombieItems.ROWDY_CONE);
//        itemDegradation(FWItems.ZombieItems.TOUGH_BUCKET);

        upgradePacket(FWItems.PlantSeedPackets.GATLING_PEA_SEED_PACKET);
        upgradePacket(FWItems.PlantSeedPackets.TWIN_SUNFLOWER_SEED_PACKET);
        upgradePacket(FWItems.PlantSeedPackets.GLOOM_SHROOM_SEED_PACKET);
        upgradePacket(FWItems.PlantSeedPackets.CATTAIL_SEED_PACKET);
        upgradePacket(FWItems.PlantSeedPackets.WINTER_MELON_SEED_PACKET);
//        upgradePacket(FWItems.PlantSeedPackets.GOLD_MAGNET_SEED_PACKET);
//        upgradePacket(FWItems.PlantSeedPackets.SPIKEROCK_SEED_PACKET);
//        upgradePacket(FWItems.PlantSeedPackets.COB_CANNON_SEED_PACKET);

        upgradePacket(FWItems.PlantSeedPackets.SCATTER_TAIL_SEED_PACKET);
        upgradePacket(FWItems.PlantSeedPackets.FROST_PEA_SEED_PACKET);

        upgradePacket(FWItems.PlantSeedPackets.COLD_SNAPDRAGON_SEED_PACKET);

        watering(FWItems.WATERING_CAN);
        watering(FWItems.GOLDEN_WATERING_CAN);

        command(FWItems.PLANT_MEGAPHONE);
    }

    private static void peaType(Item item) {
        ItemProperties.register(item, FloralWarfare.fwId("snow_pea"), (itemStack, level, entity, i) -> itemStack.getOrCreateTag().getInt("SnowPea"));
        ItemProperties.register(item, FloralWarfare.fwId("fire_pea"), (itemStack, level, entity, i) -> itemStack.getOrCreateTag().getInt("FirePea"));
    }

    private static void itemDegradation(Supplier<Item> item) {
        ItemProperties.register(item.get(), DEGRADATION, (itemStack, level, entity, i)
                -> (float) itemStack.getItem().getDamage(itemStack) / itemStack.getItem().getMaxDamage(itemStack));
    }

    private static void upgradePacket(Supplier<Item> item) {
        ItemProperties.register(item.get(), UPGRADE_PACKET, (itemStack, level, entity, i)
                -> itemStack.getOrCreateTag().getBoolean("ModifiedPacket") ? 1 : 0);
    }

    private static void watering(Supplier<Item> item) {
        ItemProperties.register(item.get(), WATERING, (itemStack, level, entity, i)
                -> entity != null && entity.isUsingItem() && entity.getUseItem() == itemStack ? 1 : 0);
    }

    private static void command(Supplier<Item> item) {
        ItemProperties.register(item.get(), COMMAND, (itemStack, level, entity, i)
                -> entity != null && entity.isUsingItem() && entity.getUseItem() == itemStack ? 1 : 0);
    }
}
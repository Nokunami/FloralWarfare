package nokunami.floral_warfare.common.registries;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.living.plants.BasePlant;
import nokunami.floral_warfare.common.item.*;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWItems {
    public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);
    public static int veryFastRecharge = 30;
    public static int fastRecharge = 150;
    public static int slowRecharge = 600;
    public static int verySlowRecharge = 1000;

    public static final RegistryObject<Item> PEA_SEED = ITEM.register("pea_seed", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPORE = ITEM.register("spore", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHILLED_PEA_SEED = ITEM.register("chilled_pea_seed", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHARRED_PEA_SEED = ITEM.register("charred_pea_seed", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BLAZING_PEA_SEED = ITEM.register("blazing_pea_seed", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SUN = ITEM.register("sun", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RADIANT_SUN = ITEM.register("radiant_sun", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GARDENING_SHOVEL = ITEM.register("gardening_shovel", GardeningShovelItem::new);
    public static final RegistryObject<Item> WATERING_CAN = ITEM.register("watering_can", WateringCanItem::new);
    public static final RegistryObject<Item> GOLDEN_WATERING_CAN = ITEM.register("golden_watering_can", WateringCanItem::new);
    public static final RegistryObject<Item> SUN_POUCH = ITEM.register("sun_pouch", SunPouchItem::new);

    public static final RegistryObject<Item> GARDEN_POT = ITEM.register("garden_pot",
            () -> new BlockItem(FWBlocks.GARDEN_POT.get(), new Item.Properties()));

    public static final RegistryObject<Item> SEED_PACKET = registerPacket("seed_packet", null);

    public static final RegistryObject<Item> SPROUT = ITEM.register("sprout", () -> new SproutItem(FWEntityTypes.SPROUT));
    public static final RegistryObject<Item> PEA_SPROUT = ITEM.register("pea_sprout", () -> new SproutItem(FWEntityTypes.PEA_SPROUT));
    public static final RegistryObject<Item> SUN_SPROUT = ITEM.register("sun_sprout", () -> new SproutItem(FWEntityTypes.SUN_SPROUT));
    public static final RegistryObject<Item> LATENT_SPROUT = ITEM.register("latent_sprout", () -> new SproutItem(FWEntityTypes.LATENT_SPROUT));
    public static final RegistryObject<Item> SHROOM_SPROUT = ITEM.register("shroom_sprout", () -> new SproutItem(FWEntityTypes.SHROOM_SPROUT));

    public static final RegistryObject<Item> SPROUTENTIAL = ITEM.register("sproutential", () -> new Item(new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> SUN_BOMB = ITEM.register("sun_bomb", () -> new SunBombItem(0));
    public static final RegistryObject<Item> ICY_SUN_BOMB = ITEM.register("icy_sun_bomb", () -> new SunBombItem(1));

    public static class PlantSeedPackets {
        public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);
        public static final RegistryObject<Item> PEASHOOTER_SEED_PACKET = registerPacket("peashooter_seed_packet", FWEntityTypes.PEASHOOTER, fastRecharge);
        public static final RegistryObject<Item> SUNFLOWER_SEED_PACKET = registerPacket("sunflower_seed_packet", FWEntityTypes.SUNFLOWER, fastRecharge);
        //    public static final RegistryObject<Item> SUNFLOWER_SEED_PACKET = ITEM.register("sunflower_seed_packet",
    //        () -> new SeedPacketItem(FWEntityTypes.SUNFLOWER, Config.sunflowerCost, () -> fastRecharge, new Item.Properties()));
        public static final RegistryObject<Item> CHERRY_BOMB_SEED_PACKET = registerPacket("cherry_bomb_seed_packet", FWEntityTypes.CHERRY_BOMB, verySlowRecharge);
        public static final RegistryObject<Item> WALL_NUT_SEED_PACKET = registerPacket("wall_nut_seed_packet", FWEntityTypes.WALL_NUT, slowRecharge);
        public static final RegistryObject<Item> POTATO_MINE_SEED_PACKET = registerPacket("potato_mine_seed_packet", FWEntityTypes.POTATO_MINE, slowRecharge);
        public static final RegistryObject<Item> SNOWPEA_SEED_PACKET = registerPacket("snowpea_seed_packet", FWEntityTypes.SNOWPEA, fastRecharge);
        public static final RegistryObject<Item> CHOMPER_SEED_PACKET = registerPacket("chomper_seed_packet", FWEntityTypes.CHOMPER, fastRecharge);
        public static final RegistryObject<Item> REPEATER_SEED_PACKET = registerPacket("repeater_seed_packet", FWEntityTypes.REPEATER, fastRecharge);

        public static final RegistryObject<Item> PUFF_SHROOM_SEED_PACKET = registerPacket("puff_shroom_seed_packet", FWEntityTypes.PUFF_SHROOM, fastRecharge);
        public static final RegistryObject<Item> SUN_SHROOM_SEED_PACKET = registerPacket("sun_shroom_seed_packet", FWEntityTypes.SUN_SHROOM, fastRecharge);
        public static final RegistryObject<Item> FUME_SHROOM_SEED_PACKET = registerPacket("fume_shroom_seed_packet", FWEntityTypes.FUME_SHROOM, fastRecharge);
//        public static final RegistryObject<Item> GRAVE_BUSTER_SEED_PACKET = registerPacket("grave_shroom_seed_packet", FWEntityTypes.GRAVE_BUTSTER, slowRecharge);
//        public static final RegistryObject<Item> HYPNO_SHROOM_SEED_PACKET = registerPacket("hypno_shroom_seed_packet", FWEntityTypes.HYPNO_SHROOM, slowRecharge);
        public static final RegistryObject<Item> SCAREDY_SHROOM_SEED_PACKET = registerPacket("scaredy_shroom_seed_packet", FWEntityTypes.SCAREDY_SHROOM, fastRecharge);
        public static final RegistryObject<Item> ICE_SHROOM_SEED_PACKET = registerPacket("ice_shroom_seed_packet", FWEntityTypes.ICE_SHROOM, verySlowRecharge);
        public static final RegistryObject<Item> DOOM_SHROOM_SEED_PACKET = registerPacket("doom_shroom_seed_packet", FWEntityTypes.DOOM_SHROOM, verySlowRecharge);

        public static final RegistryObject<Item> LILY_PAD_SEED_PACKET = registerPacket("lily_pad_seed_packet", FWEntityTypes.LILY_PAD, fastRecharge);
//        public static final RegistryObject<Item> SQUASH_SEED_PACKET = registerPacket("squash_seed_packet", FWEntityTypes.SQUASH, PlantSunCost.squash, slowRecharge);
        public static final RegistryObject<Item> THREEPEATER_SEED_PACKET = registerPacket("threepeater_seed_packet", FWEntityTypes.THREEPEATER, fastRecharge);
//        public static final RegistryObject<Item> TANGLE_KELP_SEED_PACKET = registerPacket("tangle_kelp_seed_packet", FWEntityTypes.TANGLE_KELP, slowRecharge);
//        public static final RegistryObject<Item> JALAPENO_SEED_PACKET = registerPacket("jalapeno_seed_packet", FWEntityTypes.JALAPENO, verySlowRecharge);
//        public static final RegistryObject<Item> SPIKEWEED_SEED_PACKET = registerPacket("spikdeweed_seed_packet", FWEntityTypes.SPIKEWEED, fastRecharge);
//        public static final RegistryObject<Item> TORCHWOOD_SEED_PACKET = registerPacket("torchwood_seed_packet", FWEntityTypes.TORCHWOOD, fastRecharge);
        public static final RegistryObject<Item> TALL_NUT_SEED_PACKET = registerPacket("tall_nut_seed_packet", FWEntityTypes.TALL_NUT, slowRecharge);

//        public static final RegistryObject<Item> SEA_SHROOM_SEED_PACKET = registerPacket("sea_shroom_seed_packet", FWEntityTypes.SEA_SHROOM, slowRecharge);
        public static final RegistryObject<Item> PLANTERN_SEED_PACKET = registerPacket("plantern_seed_packet", FWEntityTypes.PLANTERN, slowRecharge);
//        public static final RegistryObject<Item> CACTUS_SEED_PACKET = registerPacket("cactus_seed_packet", FWEntityTypes.CACTUS, fastRecharge);
//        public static final RegistryObject<Item> BLOVER_SEED_PACKET = registerPacket("blover_seed_packet", FWEntityTypes.BLOVER, fastRecharge);
        public static final RegistryObject<Item> SPLIT_PEA_SEED_PACKET = registerPacket("split_pea_seed_packet", FWEntityTypes.SPLIT_PEA, fastRecharge);
//        public static final RegistryObject<Item> STARFRUIT_SEED_PACKET = registerPacket("starfruit_seed_packet", FWEntityTypes.STARFRUIT, fastRecharge);
        public static final RegistryObject<Item> PUMPKIN_SEED_PACKET = registerPacket("pumpkin_seed_packet", FWEntityTypes.PUMPKIN, slowRecharge);
        //        public static final RegistryObject<Item> MAGNET_SHROOM_SEED_PACKET = registerPacket("magnet_shroom_seed_packet", FWEntityTypes.MAGNET_SHROOM, PlantSunCost.magnetShroom, fastRecharge);

        public static final RegistryObject<Item> CABBAGE_PULT_SEED_PACKET = registerPacket("cabbage_pult_seed_packet", FWEntityTypes.CABBAGE_PULT, fastRecharge);
        //        public static final RegistryObject<Item> FLOWER_POT_SEED_PACKET = registerPacket("flower_pot_seed_packet", FWEntityTypes.FLOWER_POT, fastRecharge);
//        public static final RegistryObject<Item> KERNEL_PULT_SEED_PACKET = registerPacket("kernel_pult_seed_packet", FWEntityTypes.KERNEL_PULT, fastRecharge);
//        public static final RegistryObject<Item> COFFEE_BEAN_SEED_PACKET = registerPacket("coffee_bean_seed_packet", FWEntityType.COFFEE_BEAN, fastCooldown);
//        public static final RegistryObject<Item> GARLIC_SEED_PACKET = registerPacket("garlic_seed_packet", FWEntityType.GARLIC, fastCooldown);
//        public static final RegistryObject<Item> UMBRELLA_LEAF_SEED_PACKET = registerPacket("umbrella_seed_packet", FWEntityType.UMBRELLA_LEAF, fastCooldown);
//        public static final RegistryObject<Item> MARIGOLD_SEED_PACKET = registerPacket("marigold_seed_packet", FWEntityType.MARIGOLD, slowCooldown);
//        public static final RegistryObject<Item> MELON_PULT_SEED_PACKET = registerPacket("melon_pult_seed_packet", FWEntityTypes.MELON_PULT, fastRecharge);

        public static final RegistryObject<Item> GATLING_PEA_SEED_PACKET = registerPacket("gatling_pea_seed_packet", FWEntityTypes.GATLING_PEA, verySlowRecharge);
//        public static final RegistryObject<Item> TWIN_SUNFLOWER_SEED_PACKET = registerPacket("twin_sunflower_seed_packet", FWEntityType.TWIN_SUNFLOWER, verySlowCooldown);
//        public static final RegistryObject<Item> GLOOM_SHROOM_SEED_PACKET = registerPacket("gloom_shroom_seed_packet", FWEntityType.GLOOM_SHROOM, verySlowCooldown);
        public static final RegistryObject<Item> CATTAIL_SEED_PACKET = registerPacket("cattail_seed_packet", FWEntityTypes.CATTAIL, verySlowRecharge);
//        public static final RegistryObject<Item> WINTER_MELON_SEED_PACKET = registerPacket("winter_melon_seed_packet", FWEntityType.WINTER_MELON, verySlowCooldown);
//        public static final RegistryObject<Item> GOLD_MAGNET_SEED_PACKET = registerPacket("gold_magnet_seed_packet", FWEntityType.GOLD_MAGNET, verySlowCooldown);
//        public static final RegistryObject<Item> SPIKEROCK_SEED_PACKET = registerPacket("spikerock_seed_packet", FWEntityType.SPIKEROCK, verySlowCooldown);
//        public static final RegistryObject<Item> COB_CANNON_SEED_PACKET = registerPacket("cob_cannon_seed_packet", FWEntityType.COB_CANNON, verySlowCooldown);

        public static final RegistryObject<Item> EXPLODE_O_NUT_SEED_PACKET = registerPacket("explode_o_nut_seed_packet", FWEntityTypes.EXPLODE_O_NUT, verySlowRecharge);

        public static final RegistryObject<Item> FIRE_PEA_SEED_PACKET = registerPacket("firepea_seed_packet", FWEntityTypes.FIRE_PEA, fastRecharge);
        public static final RegistryObject<Item> ELECTRO_PEA_SEED_PACKET = registerPacket("electro_pea_seed_packet", FWEntityTypes.ELECTRO_PEA, fastRecharge);
        public static final RegistryObject<Item> SCATTER_TAIL_SEED_PACKET = registerPacket("scatter_tail_seed_packet", FWEntityTypes.SCATTER_TAIL, fastRecharge);
        public static final RegistryObject<Item> CURENDULA_SEED_PACKET = registerPacket("curendula_seed_packet", FWEntityTypes.CURENDULA, slowRecharge);
        public static final RegistryObject<Item> FROST_PEA_SEED_PACKET = registerPacket("frost_pea_seed_packet", FWEntityTypes.FROST_PEA, slowRecharge);
        // DLC
        public static final RegistryObject<Item> AMPLIFLOWER_SEED_PACKET = registerPacket("ampliflower_seed_packet", FWEntityTypes.AMPLIFLOWER, slowRecharge);
    }

    public static class ZombieItems {
        public static final DeferredRegister<Item> ZOMBIE_ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);

        public static final RegistryObject<Item> BRAIN_FLAG = ZOMBIE_ITEM.register("brain_flag", BrainFlagItem::new);

        public static final RegistryObject<Item> SAFETY_CONE = ZOMBIE_ITEM.register("cone_basic",
                () -> new ZombieArmorItem(30, EquipmentSlot.HEAD, new Item.Properties()));
        //    10, 10, 10
        public static final RegistryObject<Item> STAINED_BUCKET = ZOMBIE_ITEM.register("bucket_basic",
                () -> new ZombieArmorItem(73, EquipmentSlot.HEAD, new Item.Properties()));
        //    24, 48, 73

        public static final RegistryObject<Item> MONUMENTAL_CONE = ZOMBIE_ITEM.register("cone_ancient_egypt",
                () -> new ZombieArmorItem(30, EquipmentSlot.HEAD, new Item.Properties()));
        public static final RegistryObject<Item> SACRED_BUCKET = ZOMBIE_ITEM.register("bucket_ancient_egypt",
                () -> new ZombieArmorItem(73, EquipmentSlot.HEAD, new Item.Properties()));

        public static final RegistryObject<Item> PIRATE_CONE = ZOMBIE_ITEM.register("cone_pirate_seas",
                () -> new ZombieArmorItem(30, EquipmentSlot.HEAD, new Item.Properties()));
        public static final RegistryObject<Item> PIRATE_BUCKET = ZOMBIE_ITEM.register("bucket_pirate_seas",
                () -> new ZombieArmorItem(73, EquipmentSlot.HEAD, new Item.Properties()));

        public static final RegistryObject<Item> ROWDY_CONE = ZOMBIE_ITEM.register("cone_wild_west",
                () -> new ZombieArmorItem(30, EquipmentSlot.HEAD, new Item.Properties()));
        public static final RegistryObject<Item> TOUGH_BUCKET = ZOMBIE_ITEM.register("bucket_wild_west",
                () -> new ZombieArmorItem(73, EquipmentSlot.HEAD, new Item.Properties()));

    }

    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends BasePlant>> plantType) {
        return registerPacket(id, plantType, new Item.Properties());
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends BasePlant>> plantType, int cooldown) {
        return registerPacket(id, plantType, cooldown, new Item.Properties());
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends BasePlant>> plantType, Item.Properties properties) {
        return registerPacket(id, plantType, 0, properties);
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends BasePlant>> plantType, int cooldown, Item.Properties properties) {
        return ITEM.register(id, () -> new SeedPacketItem(plantType, cooldown, properties));
    }

    public static void register(IEventBus eventBus) {
        ITEM.register(eventBus);
        PlantSeedPackets.ITEM.register(eventBus);
        ZombieItems.ZOMBIE_ITEM.register(eventBus);
    }
}

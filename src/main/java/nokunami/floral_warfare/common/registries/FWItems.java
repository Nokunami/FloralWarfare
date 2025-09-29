package nokunami.floral_warfare.common.registries;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.PlantSunCost;
import nokunami.floral_warfare.common.entity.living.plants.AbstractPlant;
import nokunami.floral_warfare.common.item.BrainFlagItem;
import nokunami.floral_warfare.common.item.GardeningShovelItem;
import nokunami.floral_warfare.common.item.SeedPacketItem;
import nokunami.floral_warfare.common.item.ZombieArmorItem;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWItems {
    public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);
    public static int veryFastRecharge = 30;
    public static int fastRecharge = 150;
    public static int slowRecharge = 600;
    public static int verySlowRecharge = 1000;

    public static final RegistryObject<Item> PEA_SEED = ITEM.register("pea_seed",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SPORE = ITEM.register("spore",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FROSTED_PEA_SEED = ITEM.register("frosted_pea_seed",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CHARRED_PEA_SEED = ITEM.register("charred_pea_seed",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BLAZING_PEA_SEED = ITEM.register("blazing_pea_seed",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SUN = ITEM.register("sun",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RADIANT_SUN = ITEM.register("radiant_sun",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GARDENING_SHOVEL = ITEM.register("gardening_shovel", GardeningShovelItem::new);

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

    public static final RegistryObject<Item> SEED_PACKET = registerPacket("seed_packet", null);

    public static final RegistryObject<Item> PEASHOOTER_SEED_PACKET = registerPacket("peashooter_seed_packet", FWEntityTypes.PEASHOOTER, PlantSunCost.peashooter, fastRecharge);
    public static final RegistryObject<Item> SUNFLOWER_SEED_PACKET = registerPacket("sunflower_seed_packet", FWEntityTypes.SUNFLOWER, PlantSunCost.sunflower, fastRecharge);
    public static final RegistryObject<Item> CHERRY_BOMB_SEED_PACKET = registerPacket("cherry_bomb_seed_packet", FWEntityTypes.CHERRY_BOMB, PlantSunCost.cherryBomb, verySlowRecharge);
    public static final RegistryObject<Item> WALL_NUT_SEED_PACKET = registerPacket("wall_nut_seed_packet", FWEntityTypes.WALL_NUT, PlantSunCost.wallNut, slowRecharge);
    public static final RegistryObject<Item> POTATO_MINE_SEED_PACKET = registerPacket("potato_mine_seed_packet", FWEntityTypes.POTATO_MINE, PlantSunCost.potatoMine, slowRecharge);
    public static final RegistryObject<Item> SNOWPEA_SEED_PACKET = registerPacket("snowpea_seed_packet", FWEntityTypes.SNOWPEA, PlantSunCost.snowPea, fastRecharge);
    public static final RegistryObject<Item> CHOMPER_SEED_PACKET = registerPacket("chomper_seed_packet", FWEntityTypes.CHOMPER, PlantSunCost.chomper, fastRecharge);
    public static final RegistryObject<Item> REPEATER_SEED_PACKET = registerPacket("repeater_seed_packet", FWEntityTypes.REPEATER, PlantSunCost.repeater, fastRecharge);

    public static final RegistryObject<Item> PUFF_SHROOM_SEED_PACKET = registerPacket("puff_shroom_seed_packet", FWEntityTypes.PUFF_SHROOM, PlantSunCost.puffShroom, fastRecharge);
    public static final RegistryObject<Item> SUN_SHROOM_SEED_PACKET = registerPacket("sun_shroom_seed_packet", FWEntityTypes.SUN_SHROOM, PlantSunCost.sunShroom, fastRecharge);
    public static final RegistryObject<Item> FUME_SHROOM_SEED_PACKET = registerPacket("fume_shroom_seed_packet", FWEntityTypes.FUME_SHROOM, PlantSunCost.fumeShroom, fastRecharge);
    public static final RegistryObject<Item> GRAVE_BUSTER_SEED_PACKET = registerPacket("grave_shroom_seed_packet", FWEntityTypes.GRAVE_BUTSTER, PlantSunCost.graveBuster, slowRecharge);
    public static final RegistryObject<Item> HYPNO_SHROOM_SEED_PACKET = registerPacket("hypno_shroom_seed_packet", FWEntityTypes.HYPNO_SHROOM, PlantSunCost.hypnoShroom, slowRecharge);
    public static final RegistryObject<Item> SCAREDY_SHROOM_SEED_PACKET = registerPacket("scaredy_shroom_seed_packet", FWEntityTypes.SCAREDY_SHROOM, PlantSunCost.scaredyShroom, fastRecharge);
    public static final RegistryObject<Item> ICE_SHROOM_SEED_PACKET = registerPacket("ice_shroom_seed_packet", FWEntityTypes.ICE_SHROOM, PlantSunCost.iceShroom, verySlowRecharge);
    public static final RegistryObject<Item> DOOM_SHROOM_SEED_PACKET = registerPacket("doom_shroom_seed_packet", FWEntityTypes.DOOM_SHROOM, PlantSunCost.doomShroom, verySlowRecharge);

    public static final RegistryObject<Item> LILY_PAD_SEED_PACKET = registerPacket("lily_pad_seed_packet", FWEntityTypes.LILY_PAD, PlantSunCost.lilyPad, fastRecharge);
    public static final RegistryObject<Item> SQUASH_SEED_PACKET = registerPacket("squash_seed_packet", FWEntityTypes.SQUASH, PlantSunCost.squash, slowRecharge);
    public static final RegistryObject<Item> THREEPEATER_SEED_PACKET = registerPacket("threepeater_seed_packet", FWEntityTypes.THREEPEATER, PlantSunCost.threepeater, fastRecharge);
    public static final RegistryObject<Item> TANGLE_KELP_SEED_PACKET = registerPacket("tangle_kelp_seed_packet", FWEntityTypes.TANGLE_KELP, PlantSunCost.tangleKelp, slowRecharge);
    public static final RegistryObject<Item> JALAPENO_SEED_PACKET = registerPacket("jalapeno_seed_packet", FWEntityTypes.JALAPENO, PlantSunCost.jalapeno, verySlowRecharge);
    public static final RegistryObject<Item> SPIKEWEED_SEED_PACKET = registerPacket("spikdeweed_seed_packet", FWEntityTypes.SPIKEWEED, PlantSunCost.spikeweed, fastRecharge);
    public static final RegistryObject<Item> TORCHWOOD_SEED_PACKET = registerPacket("torchwood_seed_packet", FWEntityTypes.TORCHWOOD, PlantSunCost.torchwood, fastRecharge);
    public static final RegistryObject<Item> TALL_NUT_SEED_PACKET = registerPacket("tall_nut_seed_packet", FWEntityTypes.TALL_NUT, PlantSunCost.tallNut, slowRecharge);

    public static final RegistryObject<Item> SEA_SHROOM_SEED_PACKET = registerPacket("sea_shroom_seed_packet", FWEntityTypes.SEA_SHROOM, PlantSunCost.seaShroom, slowRecharge);
    public static final RegistryObject<Item> PLANTERN_SEED_PACKET = registerPacket("plantern_seed_packet", FWEntityTypes.PLANTERN, PlantSunCost.plantern, slowRecharge);
    public static final RegistryObject<Item> CACTUS_SEED_PACKET = registerPacket("cactus_seed_packet", FWEntityTypes.CACTUS, PlantSunCost.cactus, fastRecharge);
    public static final RegistryObject<Item> BLOVER_SEED_PACKET = registerPacket("blover_seed_packet", FWEntityTypes.BLOVER, PlantSunCost.blover, fastRecharge);
    public static final RegistryObject<Item> SPLIT_PEA_SEED_PACKET = registerPacket("split_pea_seed_packet", FWEntityTypes.SPLIT_PEA, PlantSunCost.splitPea, fastRecharge);
    public static final RegistryObject<Item> STARFRUIT_SEED_PACKET = registerPacket("starfruit_seed_packet", FWEntityTypes.STARFRUIT, PlantSunCost.starfruit, fastRecharge);
    public static final RegistryObject<Item> PUMPKIN_SEED_PACKET = registerPacket("pumpkin_seed_packet", FWEntityTypes.PUMPKIN, PlantSunCost.pumpkin, slowRecharge);
    public static final RegistryObject<Item> MAGNET_SHROOM_SEED_PACKET = registerPacket("magnet_shroom_seed_packet", FWEntityTypes.MAGNET_SHROOM, PlantSunCost.magnetShroom, fastRecharge);

    public static final RegistryObject<Item> CABBAGE_PULT_SEED_PACKET = registerPacket("cabbage_pult_seed_packet", FWEntityTypes.CABBAGE_PULT, PlantSunCost.cabbagePult, fastRecharge);
        public static final RegistryObject<Item> FLOWER_POT_SEED_PACKET = registerPacket("flower_pot_seed_packet", FWEntityTypes.FLOWER_POT, 1, fastRecharge);
    public static final RegistryObject<Item> KERNEL_PULT_SEED_PACKET = registerPacket("kernel_pult_seed_packet", FWEntityTypes.KERNEL_PULT, PlantSunCost.kernelPult, fastRecharge);
    //    public static final RegistryObject<Item> COFFEE_BEAN_SEED_PACKET = registerPacket("coffee_bean_seed_packet", FWEntityType.COFFEE_BEAN, 3, fastCooldown);
//    public static final RegistryObject<Item> GARLIC_SEED_PACKET = registerPacket("garlic_seed_packet", FWEntityType.GARLIC, 2, fastCooldown);
//    public static final RegistryObject<Item> UMBRELLA_LEAF_SEED_PACKET = registerPacket("umbrella_seed_packet", FWEntityType.UMBRELLA_LEAF, 4, fastCooldown);
//    public static final RegistryObject<Item> MARIGOLD_SEED_PACKET = registerPacket("marigold_seed_packet", FWEntityType.MARIGOLD, 2, slowCooldown);
    public static final RegistryObject<Item> MELON_PULT_SEED_PACKET = registerPacket("melon_pult_seed_packet", FWEntityTypes.MELON_PULT, PlantSunCost.melonPult, fastRecharge);

    public static final RegistryObject<Item> GATLING_PEA_SEED_PACKET = registerPacket("gatling_pea_seed_packet", FWEntityTypes.GATLING_PEA, PlantSunCost.gatlingPea, verySlowRecharge);
    //    public static final RegistryObject<Item> TWIN_SUNFLOWER_SEED_PACKET = registerPacket("twin_sunflower_seed_packet", FWEntityType.TWIN_SUNFLOWER, 8, verySlowCooldown);
//    public static final RegistryObject<Item> GLOOM_SHROOM_SEED_PACKET = registerPacket("gloom_shroom_seed_packet", FWEntityType.GLOOM_SHROOM, 9, verySlowCooldown);
    public static final RegistryObject<Item> CATTAIL_SEED_PACKET = registerPacket("cattail_seed_packet", FWEntityTypes.CATTAIL, PlantSunCost.cattail, verySlowRecharge);
//    public static final RegistryObject<Item> WINTER_MELON_SEED_PACKET = registerPacket("winter_melon_seed_packet", FWEntityType.WINTER_MELON, 20, verySlowCooldown);
//    public static final RegistryObject<Item> GOLD_MAGNET_SEED_PACKET = registerPacket("gold_magnet_seed_packet", FWEntityType.GOLD_MAGNET, 6, verySlowCooldown);
//    public static final RegistryObject<Item> SPIKEROCK_SEED_PACKET = registerPacket("spikerock_seed_packet", FWEntityType.SPIKEROCK, 13, verySlowCooldown);
//    public static final RegistryObject<Item> COB_CANNON_SEED_PACKET = registerPacket("cob_cannon_seed_packet", FWEntityType.COB_CANNON, 28, verySlowCooldown);

    public static final RegistryObject<Item> EXPLODE_O_NUT_SEED_PACKET = registerPacket("explode_o_nut_seed_packet", FWEntityTypes.EXPLODE_O_NUT, PlantSunCost.explodeONut, verySlowRecharge);

    public static final RegistryObject<Item> FIRE_PEA_SEED_PACKET = registerPacket("firepea_seed_packet", FWEntityTypes.FIRE_PEA, PlantSunCost.firePea, fastRecharge);
    public static final RegistryObject<Item> ELECTRO_PEA_SEED_PACKET = registerPacket("electro_pea_seed_packet", FWEntityTypes.ELECTRO_PEA, PlantSunCost.electroPea, fastRecharge);

    public static final RegistryObject<Item> PUMP_CATTAIL_SEED_PACKET = registerPacket("pump_cattail", FWEntityTypes.PUMP_CATTAIL, PlantSunCost.electroPea, fastRecharge);

    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractPlant>> plantType) {
        return registerPacket(id, plantType, 0, new Item.Properties());
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractPlant>> plantType, int sunCost) {
        return registerPacket(id, plantType, sunCost, new Item.Properties());
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractPlant>> plantType, int sunCost, int cooldown) {
        return registerPacket(id, plantType, sunCost, cooldown, new Item.Properties());
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractPlant>> plantType, int sunCost, Item.Properties properties) {
        return registerPacket(id, plantType, sunCost, 0, properties);
    }
    private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractPlant>> plantType, int sunCost, int cooldown, Item.Properties properties) {
        return ITEM.register(id, () -> new SeedPacketItem(plantType, sunCost, cooldown, properties));
    }

    public static void register(IEventBus eventBus) {
        ITEM.register(eventBus);
        ZombieItems.ZOMBIE_ITEM.register(eventBus);
    }
}

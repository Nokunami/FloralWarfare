package nokunami.floral_warfare.common.registries;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.plants.BasePlant;
import nokunami.floral_warfare.common.item.*;

import java.util.function.Supplier;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.*;

public class FWItems {
    public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);

    public static final RegistryObject<Item> TEST_PARTICLE_ITEM = ITEM.register("test_item", TestItem::new);

    public static final RegistryObject<Item> PEA_SEED = ITEM.register("pea_seed", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPORE = ITEM.register("spore", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHILLED_PEA_SEED = ITEM.register("chilled_pea_seed", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHARRED_PEA_SEED = ITEM.register("charred_pea_seed", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BLAZING_PEA_SEED = ITEM.register("blazing_pea_seed", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SUN = ITEM.register("sun", SunItem::new);
    public static final RegistryObject<Item> RADIANT_SUN = ITEM.register("radiant_sun", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> GARDENING_SHOVEL = ITEM.register("gardening_shovel", GardeningShovelItem::new);
    public static final RegistryObject<Item> WATERING_CAN = ITEM.register("watering_can", () -> new WateringCanItem(16));
    public static final RegistryObject<Item> GOLDEN_WATERING_CAN = ITEM.register("golden_watering_can", () -> new WateringCanItem(32));
    public static final RegistryObject<Item> SUN_POUCH = ITEM.register("sun_pouch", SunPouchItem::new);
    public static final RegistryObject<Item> MALLET_ITEM = ITEM.register("mallet", () -> new MalletItem(Tiers.WOOD, 6, 40, -3.1F, new Item.Properties()));

    public static final RegistryObject<Item> GARDEN_POT = ITEM.register("garden_pot",
            () -> new BlockItem(FWBlocks.GARDEN_POT.get(), new Item.Properties()));

    public static final RegistryObject<Item> ZEN_BEACON = ITEM.register("zen_beacon", () -> new FWBlockItem(FWBlocks.ZEN_BEACON.get(), new Item.Properties()));

//    public static final RegistryObject<Item> SEED_PACKET = PlantSeedPackets.packet("seed_packet", null);

    public static final RegistryObject<Item> SPROUT = ITEM.register("sprout", () -> new SproutItem(FWEntityTypes.Plants.SPROUT));
    public static final RegistryObject<Item> PEA_SPROUT = ITEM.register("pea_sprout", () -> new SproutItem(FWEntityTypes.Plants.PEA_SPROUT));
//    public static final RegistryObject<Item> SUN_SPROUT = ITEM.register("sun_sprout", () -> new SproutItem(FWEntityTypes.Plants.SUN_SPROUT));
//    public static final RegistryObject<Item> LATENT_SPROUT = ITEM.register("latent_sprout", () -> new SproutItem(FWEntityTypes.Plants.LATENT_SPROUT));
    public static final RegistryObject<Item> SHROOM_SPROUT = ITEM.register("shroom_sprout", () -> new SproutItem(FWEntityTypes.Plants.SHROOM_SPROUT));

//    public static final RegistryObject<Item> SPROUTENTIAL = ITEM.register("sproutential", () -> new Item(new Item.TargetGoalConfig().fireResistant()));

    public static final RegistryObject<Item> SUN_BOMB = ITEM.register("sun_bomb", () -> new SunBombItem(FWEntityTypes.Projectiles.SUN_BOMB));
    public static final RegistryObject<Item> ICY_SUN_BOMB = ITEM.register("icy_sun_bomb", () -> new SunBombItem(FWEntityTypes.Projectiles.ICY_SUN_BOMB));
    public static final RegistryObject<Item> ZAPPY_SUN_BOMB = ITEM.register("zappy_sun_bomb", () -> new SunBombItem(FWEntityTypes.Projectiles.ZAPPY_SUN_BOMB));

    public static final RegistryObject<Item> PLANT_MEGAPHONE = ITEM.register("plant_megaphone", () -> new PlantMegaphoneItem(new Item.Properties()));

    public static final RegistryObject<Item> SUNFLOWER_SEED_COOKIE = ITEM.register("sunflower_seed_cookie",
            () -> new Item(new Item.Properties().food(FWFoods.SUNFLOWER_SEED_COOKIE)));

    public static final RegistryObject<Item> PEA_SOUP = ITEM.register("pea_soup",
            () -> new BowlFoodItem(new Item.Properties().food(FWFoods.PEA_SOUP)));

    public static final RegistryObject<Item> POP_OTATO_CHIP = ITEM.register("pop_otato_chip",
            () -> new Item(new Item.Properties().food(FWFoods.POP_OTATO_CHIP)));

    public static final RegistryObject<Item> FERTILIZER = ITEM.register("fertilizer", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ALMANAC = ITEM.register("almanac", AlmanacItem::new);

    public static final RegistryObject<Item> SILVER_COIN = ITEM.register("silver_coin", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GOLD_COIN = ITEM.register("gold_coin", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> AGED_BRICKS = ITEM.register("aged_bricks", () -> new BlockItem(FWBlocks.AGED_BRICKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> AGED_BRICK_STAIRS = ITEM.register("aged_brick_stairs", () -> new BlockItem(FWBlocks.AGED_BRICK_STAIRS.get(), new Item.Properties()));
    public static final RegistryObject<Item> AGED_BRICK_SLAB = ITEM.register("aged_brick_slab", () -> new BlockItem(FWBlocks.AGED_BRICK_SLAB.get(), new Item.Properties()));

    public static final RegistryObject<Item> MITO_FLORA = ITEM.register("mito_flora", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> MITO_SEED = ITEM.register("mito_seed", () -> new ItemNameBlockItem(FWBlocks.MITO_FLORA.get(), new Item.Properties()));

    public static final RegistryObject<Item> TEST_ENTITY_SPAWNER = ITEM.register("test_entity_spawner", () -> new SeedPacketItem(FWEntityTypes.Misc.TEST_LIVING_ENTITY, new Item.Properties()));

    public static final RegistryObject<Item> INV_TP = ITEM.register("inv_tp", InvItem::new);

    public static class PlantCosmetics {
        public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);

//        public static final RegistryObject<Item> TEST_FLOWER_HEAD_COSMETIC = ITEM.register("test_cosmetic", () -> new PlantCosmeticItem(FWEntityTypes.Plants.SUNFLOWER));
//        public static final RegistryObject<Item> GIFT_RIBBON_COSMETIC = ITEM.register("gift_ribbon_cosmetic", () -> new PlantCosmeticItem(FWEntityTypes.Plants.SUNFLOWER));
//        public static final RegistryObject<Item> RED_SHADES_COSMETIC = ITEM.register("red_shades_cosmetic", () -> new PlantCosmeticItem(FWEntityTypes.Plants.SUNFLOWER));
//        public static final RegistryObject<Item> BLUE_SHADES_COSMETIC = ITEM.register("blue_shades_cosmetic", () -> new PlantCosmeticItem(FWEntityTypes.Plants.SUNFLOWER));

        public static final RegistryObject<Item> TEST_FLOWER_HEAD_COSMETIC = registerCosmetic("test_cosmetic", SUNFLOWER);
        public static final RegistryObject<Item> GIFT_RIBBON_COSMETIC = registerCosmetic("gift_ribbon_sunflower_cosmetic", SUNFLOWER);
        public static final RegistryObject<Item> RED_SHADES_COSMETIC = registerCosmetic("red_shades_sunflower_cosmetic", SUNFLOWER);
        public static final RegistryObject<Item> BLUE_SHADES_COSMETIC = registerCosmetic("blue_shades_sunflower_cosmetic", SUNFLOWER);
        public static final RegistryObject<Item> LINED_SHADES_COSMETIC = registerCosmetic("lined_shades_sunflower_cosmetic", SUNFLOWER);
        public static final RegistryObject<Item> TOP_HAT_SUNFLOWER_COSMETIC = registerDyeableCosmetic("top_hat_sunflower_cosmetic", 16761035, SUNFLOWER);
        public static final RegistryObject<Item> TOP_HAT_PEA_COSMETIC = registerDyeableCosmetic("top_hat_peashooter_cosmetic", 0, PEASHOOTER);
        public static final RegistryObject<Item> CROWN_PEA_COSMETIC = registerDyeableCosmetic("crown_peashooter_cosmetic", 16733525, PEASHOOTER);
        public static final RegistryObject<Item> LEPRECHAUN_PEA_COSMETIC = registerCosmetic("leprechaun_peashooter_cosmetic", PEASHOOTER);

        public static RegistryObject<Item> registerDyeableCosmetic(String id, int defaultColor, Supplier<? extends EntityType<?>>/*...*/ cosmeticType) {
            return registerDyeableCosmetic(id, defaultColor, EquipmentSlot.HEAD, new Item.Properties(), cosmeticType);
        }
        public static RegistryObject<Item> registerDyeableCosmetic(String id, int defaultColor, Item.Properties properties, Supplier<? extends EntityType<?>>/*...*/ cosmeticType) {
            return registerDyeableCosmetic(id, defaultColor, EquipmentSlot.HEAD, properties, cosmeticType);
        }
        public static RegistryObject<Item> registerDyeableCosmetic(String id, int defaultColor, EquipmentSlot slot, Item.Properties properties, Supplier<? extends EntityType<?>>/*...*/ cosmeticType) {
            return ITEM.register(id, () -> new DyeablePlantCosmeticItem(defaultColor, slot, properties, cosmeticType));
        }
//        @SafeVarargs
        public static RegistryObject<Item> registerCosmetic(String id, Supplier<? extends EntityType<?>>/*...*/ cosmeticType) {
            return registerCosmetic(id, EquipmentSlot.HEAD, new Item.Properties(), cosmeticType);
        }
//        @SafeVarargs
        public static RegistryObject<Item> registerCosmetic(String id, Item.Properties properties, Supplier<? extends EntityType<?>>/*...*/ cosmeticType) {
            return registerCosmetic(id, EquipmentSlot.HEAD, properties, cosmeticType);
        }
//        @SafeVarargs
        public static RegistryObject<Item> registerCosmetic(String id, EquipmentSlot slot, Item.Properties properties, Supplier<? extends EntityType<?>>/*...*/ cosmeticType) {
            return ITEM.register(id, () -> new PlantCosmeticItem(slot, properties, cosmeticType));
        }
    }

    public static class PlantSeedPackets {
        public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);

        public static final RegistryObject<Item> PEASHOOTER_SEED_PACKET = packet("peashooter", PEASHOOTER);
        public static final RegistryObject<Item> SUNFLOWER_SEED_PACKET = packet("sunflower", SUNFLOWER);
        public static final RegistryObject<Item> CHERRY_BOMB_SEED_PACKET = packet("cherry_bomb", CHERRY_BOMB);
        public static final RegistryObject<Item> WALL_NUT_SEED_PACKET = packet("wall_nut", WALL_NUT);
        public static final RegistryObject<Item> POTATO_MINE_SEED_PACKET = packet("potato_mine", POTATO_MINE);
        public static final RegistryObject<Item> SNOW_PEA_SEED_PACKET = packet("snow_pea", SNOW_PEA);
        public static final RegistryObject<Item> CHOMPER_SEED_PACKET = packet("chomper", CHOMPER);
        public static final RegistryObject<Item> REPEATER_SEED_PACKET = packet("repeater", REPEATER);

        public static final RegistryObject<Item> PUFF_SHROOM_SEED_PACKET = packet("puff_shroom", PUFF_SHROOM);
        public static final RegistryObject<Item> SUN_SHROOM_SEED_PACKET = packet("sun_shroom", SUN_SHROOM);
        public static final RegistryObject<Item> FUME_SHROOM_SEED_PACKET = packet("fume_shroom", FUME_SHROOM);
//        public static final RegistryObject<Item> GRAVE_BUSTER_SEED_PACKET = registerPacket("grave_shroom", FWEntityTypes.GRAVE_BUTSTER);
//        public static final RegistryObject<Item> HYPNO_SHROOM_SEED_PACKET = registerPacket("hypno_shroom", FWEntityTypes.HYPNO_SHROOM);
        public static final RegistryObject<Item> SCAREDY_SHROOM_SEED_PACKET = packet("scaredy_shroom", SCAREDY_SHROOM);
        public static final RegistryObject<Item> ICE_SHROOM_SEED_PACKET = packet("ice_shroom", ICE_SHROOM);
        public static final RegistryObject<Item> DOOM_SHROOM_SEED_PACKET = packet("doom_shroom", DOOM_SHROOM);

        public static final RegistryObject<Item> LILY_PAD_SEED_PACKET = packet("lily_pad", LILY_PAD);
//        public static final RegistryObject<Item> SQUASH_SEED_PACKET = registerPacket("squash", FWEntityTypes.SQUASH, PlantSunCost.squash);
        public static final RegistryObject<Item> THREEPEATER_SEED_PACKET = packet("threepeater", THREEPEATER);
//        public static final RegistryObject<Item> TANGLE_KELP_SEED_PACKET = registerPacket("tangle_kelp", FWEntityTypes.TANGLE_KELP);
//        public static final RegistryObject<Item> JALAPENO_SEED_PACKET = registerPacket("jalapeno", FWEntityTypes.JALAPENO);
//        public static final RegistryObject<Item> SPIKEWEED_SEED_PACKET = registerPacket("spikdeweed", FWEntityTypes.SPIKEWEED);
//        public static final RegistryObject<Item> TORCHWOOD_SEED_PACKET = registerPacket("torchwood", FWEntityTypes.TORCHWOOD);
        public static final RegistryObject<Item> TALL_NUT_SEED_PACKET = packet("tall_nut", TALL_NUT);

//        public static final RegistryObject<Item> SEA_SHROOM_SEED_PACKET = registerPacket("sea_shroom", FWEntityTypes.SEA_SHROOM);
        public static final RegistryObject<Item> PLANTERN_SEED_PACKET = packet("plantern", PLANTERN);
        public static final RegistryObject<Item> CACTUS_SEED_PACKET = packet("cactus", CACTUS);
//        public static final RegistryObject<Item> BLOVER_SEED_PACKET = registerPacket("blover", FWEntityTypes.BLOVER);
        public static final RegistryObject<Item> SPLIT_PEA_SEED_PACKET = packet("split_pea", SPLIT_PEA);
//        public static final RegistryObject<Item> STARFRUIT_SEED_PACKET = registerPacket("starfruit", FWEntityTypes.STARFRUIT);
        public static final RegistryObject<Item> PUMPKIN_SEED_PACKET = packet("pumpkin", PUMPKIN);
        //        public static final RegistryObject<Item> MAGNET_SHROOM_SEED_PACKET = registerPacket("magnet_shroom", FWEntityTypes.MAGNET_SHROOM, PlantSunCost.magnetShroom);

        public static final RegistryObject<Item> CABBAGE_PULT_SEED_PACKET = packet("cabbage_pult", CABBAGE_PULT);
        //        public static final RegistryObject<Item> FLOWER_POT_SEED_PACKET = registerPacket("flower_pot", FWEntityTypes.FLOWER_POT);
        public static final RegistryObject<Item> KERNEL_PULT_SEED_PACKET = packet("kernel_pult", KERNEL_PULT);
//        public static final RegistryObject<Item> COFFEE_BEAN_SEED_PACKET = registerPacket("coffee_bean", FWEntityType.COFFEE_BEAN, fastCooldown);
//        public static final RegistryObject<Item> GARLIC_SEED_PACKET = registerPacket("garlic", FWEntityType.GARLIC, fastCooldown);
//        public static final RegistryObject<Item> UMBRELLA_LEAF_SEED_PACKET = registerPacket("umbrella", FWEntityType.UMBRELLA_LEAF, fastCooldown);
        public static final RegistryObject<Item> MARIGOLD_SEED_PACKET = packet("marigold", MARIGOLD);
        public static final RegistryObject<Item> MELON_PULT_SEED_PACKET = packet("melon_pult", MELON_PULT);

        public static final RegistryObject<Item> GATLING_PEA_SEED_PACKET = packet("gatling_pea", GATLING_PEA);
        public static final RegistryObject<Item> TWIN_SUNFLOWER_SEED_PACKET = packet("twin_sunflower", TWIN_SUNFLOWER);
        public static final RegistryObject<Item> GLOOM_SHROOM_SEED_PACKET = packet("gloom_shroom", GLOOM_SHROOM);
        public static final RegistryObject<Item> CATTAIL_SEED_PACKET = packet("cattail", CATTAIL);
        public static final RegistryObject<Item> WINTER_MELON_SEED_PACKET = packet("winter_melon", WINTER_MELON);
//        public static final RegistryObject<Item> GOLD_MAGNET_SEED_PACKET = packet("gold_magnet", FWEntityType.GOLD_MAGNET, verySlowCooldown);
//        public static final RegistryObject<Item> SPIKEROCK_SEED_PACKET = packet("spikerock", FWEntityType.SPIKEROCK, verySlowCooldown);
//        public static final RegistryObject<Item> COB_CANNON_SEED_PACKET = packet("cob_cannon", FWEntityType.COB_CANNON, verySlowCooldown);

        public static final RegistryObject<Item> EXPLODE_O_NUT_SEED_PACKET = packet("explode_o_nut", EXPLODE_O_NUT);

        public static final RegistryObject<Item> FIRE_PEA_SEED_PACKET = packet("fire_pea", FIRE_PEA);
        public static final RegistryObject<Item> ELECTRO_PEA_SEED_PACKET = packet("electro_pea", ELECTRO_PEA);
        public static final RegistryObject<Item> SCATTER_TAIL_SEED_PACKET = packet("scatter_tail", SCATTER_TAIL);
        public static final RegistryObject<Item> CURENDULA_SEED_PACKET = packet("curendula", CURENDULA);
        public static final RegistryObject<Item> FROST_PEA_SEED_PACKET = packet("frost_pea", FROST_PEA);
        public static final RegistryObject<Item> GHOST_PEPPER_SEED_PACKET = packet("ghost_pepper", GHOST_PEPPER);
        public static final RegistryObject<Item> SNAPDRAGON_SEED_PACKET = packet("snapdragon", SNAPDRAGON);
        public static final RegistryObject<Item> SHADOW_PEA_SEED_PACKET = packet("shadow_pea", SHADOW_PEA);
        public static final RegistryObject<Item> LIGHTNING_REED_SEED_PACKET = packet("lightning_reed", LIGHTNING_REED);
        public static final RegistryObject<Item> COLD_SNAPDRAGON_SEED_PACKET = packet("cold_snapdragon", COLD_SNAPDRAGON);
        public static final RegistryObject<Item> MOONFLOWER_SEED_PACKET = packet("moonflower", MOONFLOWER);
        // DLC
        public static final RegistryObject<Item> AMPLIFLOWER_SEED_PACKET = packet("ampliflower", AMPLIFLOWER);

        public static final RegistryObject<Item> SOLAR_PEA_SEED_PACKET = packet("solar_pea", SOLAR_PEA);

        public static RegistryObject<Item> packet(String id, Supplier<? extends EntityType<? extends BasePlant>> plantType) {
            return packet(id, plantType, new Item.Properties());
        }
        public static RegistryObject<Item> packet(String id, Supplier<? extends EntityType<? extends BasePlant>> plantType, Item.Properties properties) {
            return ITEM.register(id + "_seed_packet", () -> new SeedPacketItem(plantType, properties));
        }
    }

    public static class ZombieItems {
        public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);
        static int coneHealth = 36;
        static int bucketHealth = 120;

        public static final RegistryObject<Item> BRAIN_FLAG = ITEM.register("brain_flag", BrainFlagItem::new);

        public static final RegistryObject<Item> SAFETY_CONE = cone("cone_basic");
        //    10, 10, 10
        public static final RegistryObject<Item> STAINED_BUCKET = bucket("bucket_basic");
        //    24, 48, 73

//        public static final RegistryObject<Item> MONUMENTAL_CONE = cone("cone_ancient_egypt");
//        public static final RegistryObject<Item> SACRED_BUCKET = bucket("bucket_ancient_egypt");
//
//        public static final RegistryObject<Item> PIRATE_CONE = cone("cone_pirate_seas");
//        public static final RegistryObject<Item> PIRATE_BUCKET = bucket("bucket_pirate_seas");
//
//        public static final RegistryObject<Item> ROWDY_CONE = cone("cone_wild_west");
//        public static final RegistryObject<Item> TOUGH_BUCKET = bucket("bucket_wild_west");


        private static RegistryObject<Item> cone(String id) { return cone(id, new Item.Properties()); }
        private static RegistryObject<Item> cone(String id, Item.Properties properties) {
            return zombieArmor(id, coneHealth, EquipmentSlot.HEAD, properties);
        }
        private static RegistryObject<Item> bucket(String id) { return bucket(id, new Item.Properties()); }
        private static RegistryObject<Item> bucket(String id, Item.Properties properties) {
            return zombieArmor(id, bucketHealth, EquipmentSlot.HEAD, properties);
        }
        private static RegistryObject<Item> zombieArmor(String id, int durability, EquipmentSlot slot, Item.Properties properties) {
            return ITEM.register(id, () -> new ZombieArmorItem(durability, slot, properties));
        }

//        private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie) {
//            return ITEM.register(id, () -> new LegacyGravePacketItem(zombie, 0, new Item.TargetGoalConfig()));
//        }
//        private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, ItemHolder stack) {
//            return registerPacket(id, zombie, stack, new Item.TargetGoalConfig());
//        }
//        private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, ItemHolder stack, int cooldown) {
//            return registerPacket(id, zombie, stack, cooldown, new Item.TargetGoalConfig());
//        }
//        private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, ItemHolder stack, Item.TargetGoalConfig properties) {
//            return registerPacket(id, zombie, stack, 0, properties);
//        }
//        private static RegistryObject<Item> registerPacket(String id, Supplier<? extends EntityType<? extends AbstractBrainMuncher>> zombie, ItemHolder stack, int cooldown, Item.TargetGoalConfig properties) {
//            return ITEM.register(id, () -> new LegacyGravePacketItem(zombie, stack, cooldown, properties));
//        }
    }

    public static class ZombiePackets {
        public static final DeferredRegister<Item> ITEM = DeferredRegister.create(ForgeRegistries.ITEMS, FWID);

//        public static final RegistryObject<Item> BROWNCOAT_GRAVE_PACKET = ITEM.register("browncoat_grave_packet", () -> new LegacyGravePacketItem(FWEntityTypes.Zombies.BROWN_COAT));
//        public static final RegistryObject<Item> CONEHEAD_GRAVE_PACKET = ITEM.register("conehead_grave_packet", () -> new LegacyGravePacketItem(FWEntityTypes.Zombies.BROWN_COAT, new ItemHolder(ZombieItems.SAFETY_CONE)));
//        public static final RegistryObject<Item> BUCKETHEAD_GRAVE_PACKET = ITEM.register("buckethead_grave_packet", () -> new LegacyGravePacketItem(FWEntityTypes.Zombies.BROWN_COAT, new ItemHolder(ZombieItems.STAINED_BUCKET)));
//        public static final RegistryObject<Item> SHIELDED_GRAVE_PACKET = ITEM.register("test_shield_grave_packet", () -> new LegacyGravePacketItem(FWEntityTypes.Zombies.BROWN_COAT, new ItemHolder(Items.SHIELD)));

//        public static final RegistryObject<Item> IMP_GRAVE_PACKET = ITEM.register("imp_grave_packet", () -> new LegacyGravePacketItem(FWEntityTypes.Zombies.IMP));

        public static final RegistryObject<Item> BROWNCOAT_GRAVE_PACKET = ITEM.register("browncoat_grave_packet", () -> new GravePacketItem(ZombieVariants.browncoat));
        public static final RegistryObject<Item> CONEHEAD_GRAVE_PACKET = ITEM.register("conehead_grave_packet", () -> new GravePacketItem(ZombieVariants.coneHead));
        public static final RegistryObject<Item> BUCKETHEAD_GRAVE_PACKET = ITEM.register("buckethead_grave_packet", () -> new GravePacketItem(ZombieVariants.bucketHead));
        public static final RegistryObject<Item> SHIELDED_GRAVE_PACKET = ITEM.register("test_shield_grave_packet", () -> new GravePacketItem(ZombieVariants.testShield));

        public static final RegistryObject<Item> IMP_GRAVE_PACKET = ITEM.register("imp_grave_packet", () -> new GravePacketItem(ZombieVariants.imp));

        public static final RegistryObject<Item> BROWNCOAT_PEASHOOTER_GRAVE_PACKET = ITEM.register("browncoat_peashooter_grave_packet", () -> new GravePacketItem(ZombieVariants.browncoatPeashooter));
    }

    public static void register(IEventBus eventBus) {
        ITEM.register(eventBus);
        PlantCosmetics.ITEM.register(eventBus);
        PlantSeedPackets.ITEM.register(eventBus);
        ZombieItems.ITEM.register(eventBus);
        ZombiePackets.ITEM.register(eventBus);
    }
}

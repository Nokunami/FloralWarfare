package nokunami.floral_warfare.client.model.geom;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import nokunami.floral_warfare.client.model.FWModelType;
import nokunami.floral_warfare.client.model.SunOrbModel;
import nokunami.floral_warfare.client.model.blocks.ZenBeaconModel;
import nokunami.floral_warfare.client.model.buffStatus.FrozenIciclesModel;
import nokunami.floral_warfare.client.model.items.MalletModel;
import nokunami.floral_warfare.client.model.items.WateringCanModel;
import nokunami.floral_warfare.client.model.misc.ButteredModel;
import nokunami.floral_warfare.client.model.misc.TestLivingEntityModel;
import nokunami.floral_warfare.client.model.plants.basic.*;
import nokunami.floral_warfare.client.model.plants.basic.baby.*;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.FlowerHeadGiftRibbonCosmetic;
import nokunami.floral_warfare.client.model.plants.cosmetic.flowerHead.TestFlowerHeadCosmetic;
import nokunami.floral_warfare.client.model.plants.cosmetic.peashooter.CrownPeaHeadCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.peashooter.LeprechaunPeaHeadCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.peashooter.TopHatPeaHeadCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.sunflower.SunflowerShadesCosmeticModel;
import nokunami.floral_warfare.client.model.plants.cosmetic.sunflower.TopHatSunflowerCosmeticModel;
import nokunami.floral_warfare.client.model.plants.warfare.WarfareSunflowerModel;
import nokunami.floral_warfare.client.model.projectile.*;
import nokunami.floral_warfare.client.model.zombies.AbstractBaseImpModel;
import nokunami.floral_warfare.client.model.zombies.BrowncoatZombieModel;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

@OnlyIn(Dist.CLIENT)
public class FWModelLayers {
    // ITEMS
    public static final ModelLayerLocation FROZEN_ICICLES = createLocation("frozen_icicles");

    // ITEMS
    public static final ModelLayerLocation WATERING_CAN = createLocation("watering_can");
    public static final ModelLayerLocation WATERING_CAN_WATER = createLocation("watering_can_water");
    public static final ModelLayerLocation MALLET = createLocation("mallet");

    // BLOCKS
    public static final ModelLayerLocation ZEN_BEACON = createLocation("zen_beacon");

    // MISC
    public static final ModelLayerLocation BUTTERED = createLocation("buttered");
    public static final ModelLayerLocation TEST_LIVING_ENTITY = createLocation("test_living_entity");

    // PROJECTILE
    public static final ModelLayerLocation SUN_ORB = createLocation("sun_orb");
    public static final ModelLayerLocation CABBAGE_PROJECTILE = createLocation("cabbage_projectile");
    public static final ModelLayerLocation KERNEL_PROJECTILE = createLocation("kernel_projectile");
    public static final ModelLayerLocation MELON_PROJECTILE = createLocation("melon_projectile");
    public static final ModelLayerLocation PEA_PROJECTILE = createLocation("pea_projectile");
    public static final ModelLayerLocation PEA_PROJECTILE_OUTLINE = createLocation("pea_projectile_outline");
    public static final ModelLayerLocation ELECTRO_PEA_PROJECTILE = createLocation("electro_pea_projectile");
    public static final ModelLayerLocation SOLAR_PEA_PROJECTILE = createLocation("solar_pea_projectile");
    public static final ModelLayerLocation STINGER_PROJECTILE = createLocation("stinger_projectile");
    public static final ModelLayerLocation PUMPKAT_PROJECTILE = createLocation("pumpkat_projectile");
    public static final ModelLayerLocation PUMPKAT_SEED_PROJECTILE = createLocation("pumpkat_seed_projectile");
    public static final ModelLayerLocation WATER_DROPLET = createLocation("water_droplet");
    public static final ModelLayerLocation BOMBKIN_PROJECTILE = createLocation("bombkin_projectile");
    public static final ModelLayerLocation BOMBKIN_SEED_PROJECTILE = createLocation("bombkin_seed_projectile");

    // PLANTS
    public static final ModelLayerLocation SPROUT = createLocation("sprout");
    public static final ModelLayerLocation SHROOM_SPROUT = createLocation("shroom_sprout");
    public static final ModelLayerLocation TEST_FLOWER_HEAD_COSMETIC = createLocation("testflowerheadcosmetic");

    public static final ModelLayerLocation PEASHOOTER = createLocation("peashooter");
    public static final ModelLayerLocation PEASHOOTER_BABY = createLocation("peashooter_baby");
    public static final ModelLayerLocation SUNFLOWER = createLocation("sunflower");
    public static final ModelLayerLocation SUNFLOWER_BABY = createLocation("sunflower_baby");
    public static final ModelLayerLocation CHERRY_BOMB = createLocation("cherry_bomb");
    public static final ModelLayerLocation CHERRY_BOMB_BABY = createLocation("cherry_bomb_baby");
    public static final ModelLayerLocation WALL_NUT = createLocation("wall_nut");
    public static final ModelLayerLocation WALL_NUT_BABY = createLocation("wall_nut_baby");
    public static final ModelLayerLocation POTATO_MINE = createLocation("potato_mine");
    public static final ModelLayerLocation POTATO_MINE_BABY = createLocation("potato_mine_baby");
    public static final ModelLayerLocation SNOW_PEA = createLocation("snow_pea");
    public static final ModelLayerLocation SNOW_PEA_BABY = createLocation("snow_pea_baby");
    public static final ModelLayerLocation CHOMPER = createLocation("chomper");
    public static final ModelLayerLocation CHOMPER_BABY = createLocation("chomper_baby");
    public static final ModelLayerLocation REPEATER = createLocation("repeater");
    public static final ModelLayerLocation REPEATER_BABY = createLocation("repeater_baby");

    public static final ModelLayerLocation PUFF_SHROOM = createLocation("puff_shroom");
    public static final ModelLayerLocation PUFF_SHROOM_BABY = createLocation("puff_shroom_baby");
    public static final ModelLayerLocation SUN_SHROOM = createLocation("sun_shroom");
    public static final ModelLayerLocation SUN_SHROOM_BABY = createLocation("sun_shroom_baby");
    public static final ModelLayerLocation FUME_SHROOM = createLocation("fume_shroom");
    public static final ModelLayerLocation FUME_SHROOM_BABY = createLocation("fume_shroom_baby");
    public static final ModelLayerLocation GRAVE_BUSTER = createLocation("grave_buster");
    public static final ModelLayerLocation HYPNO_SHROOM = createLocation("hypno_shroom");
    public static final ModelLayerLocation SCAREDY_SHROOM = createLocation("scaredy_shroom");
    public static final ModelLayerLocation SCAREDY_SHROOM_BABY = createLocation("scaredy_shroom_baby");
    public static final ModelLayerLocation ICE_SHROOM = createLocation("ice_shroom");
    public static final ModelLayerLocation ICE_SHROOM_BABY = createLocation("ice_shroom_baby");
    public static final ModelLayerLocation DOOM_SHROOM = createLocation("doom_shroom");
    public static final ModelLayerLocation DOOM_SHROOM_BABY = createLocation("doom_shroom_baby");

    public static final ModelLayerLocation LILY_PAD = createLocation("lily_pad");
    public static final ModelLayerLocation SQUASH = createLocation("squash");
    public static final ModelLayerLocation THREEPEATER = createLocation("threepeater");
    public static final ModelLayerLocation THREEPEATER_BABY = createLocation("threepeater_baby");
    public static final ModelLayerLocation TANGLE_KELP = createLocation("tangle_kelp");
    public static final ModelLayerLocation JALAPENO = createLocation("jalapeno");
    public static final ModelLayerLocation SPIKEWEED = createLocation("spikeweed");
    public static final ModelLayerLocation TORCHWWOOD = createLocation("torchwood");
    public static final ModelLayerLocation TALL_NUT = createLocation("tall_nut");

    public static final ModelLayerLocation SEA_SHROOM = createLocation("sea_shroom");
    public static final ModelLayerLocation PLANTERN = createLocation("plantern");
    public static final ModelLayerLocation PLANTERN_INVERT = createLocation("plantern_invert");
    public static final ModelLayerLocation CACTUS = createLocation("cactus");
    public static final ModelLayerLocation CACTUS_SPIKE = createLocation("cactus_spikes");
    public static final ModelLayerLocation BLOVER = createLocation("blover");
    public static final ModelLayerLocation SPLIT_PEA = createLocation("split_pea");
    public static final ModelLayerLocation SPLIT_PEA_BABY = createLocation("split_pea_baby");
    public static final ModelLayerLocation STARFRUIT = createLocation("starfruit");
    public static final ModelLayerLocation PUMPKIN = createLocation("pumpkin");
    public static final ModelLayerLocation PUMPKIN_OUTLINE = createLocation("pumpkin_outline");
//    public static final ModelLayerLocation PUMPKIN_JACKENSTEIN = createLocation("pumpkin_jackenstein");
//    public static final ModelLayerLocation PUMPKIN_JACKENSTEIN_OUTLINE = createLocation("pumpkin_jackenstein_outline");
    public static final ModelLayerLocation MAGNET_SHROOM = createLocation("magnet_shroom");

    public static final ModelLayerLocation CABBAGE_PULT = createLocation("cabbage_pult");
    public static final ModelLayerLocation CABBAGE_PULT_BABY = createLocation("cabbage_pult_baby");
    public static final ModelLayerLocation FLOWER_POT = createLocation("flower_pot");
    public static final ModelLayerLocation KERNEL_PULT = createLocation("kernel_pult");
    public static final ModelLayerLocation KERNEL_PULT_BABY = createLocation("kernel_pult_baby");
    public static final ModelLayerLocation COFFEE_BEAN = createLocation("coffee_bean");
    public static final ModelLayerLocation GARLIC = createLocation("garlic");
    public static final ModelLayerLocation UMBRELLA_LEAF = createLocation("umbrella_leaf");
    public static final ModelLayerLocation MARIGOLD = createLocation("marigold");
    public static final ModelLayerLocation MARIGOLD_BABY = createLocation("marigold_baby");
    public static final ModelLayerLocation MELON_PULT = createLocation("melon_pult");
    public static final ModelLayerLocation MELON_PULT_BABY = createLocation("melon_pult_baby");

    public static final ModelLayerLocation GATLING_PEA = createLocation("gatling_pea");
    public static final ModelLayerLocation TWIN_SUNFLOWER = createLocation("twin_sunflower");
    public static final ModelLayerLocation GLOOM_SHROOM = createLocation("gloom_shroom");
    public static final ModelLayerLocation CATTAIL = createLocation("cattail");
    public static final ModelLayerLocation WINTER_MELON = createLocation("winter_melon");
    public static final ModelLayerLocation GOLD_MAGNET = createLocation("gold_magnet");
    public static final ModelLayerLocation SPIKEROCK = createLocation("spikerock");
    public static final ModelLayerLocation COB_CANNON = createLocation("cob_cannon");

    public static final ModelLayerLocation EXPLODE_O_NUT = createLocation("explode_o_nut");

    //SPECIAL
    public static final ModelLayerLocation CURENDULA = createLocation("curendula");
    public static final ModelLayerLocation CURENDULA_BABY = createLocation("curendula_baby");

    public static final ModelLayerLocation FROST_PEA = createLocation("frost_pea");

    public static final ModelLayerLocation SCATTER_TAIL = createLocation("scatter_tail");

    //DLC
    public static final ModelLayerLocation AMPLIFLOWER = createLocation("ampliflower");
    public static final ModelLayerLocation AMPLIFLOWER_BABY = createLocation("ampliflower_baby");

    public static final ModelLayerLocation SOLAR_PEA = createLocation("solar_pea");

    //PVZ 2
    public static final ModelLayerLocation FIRE_PEA = createLocation("fire_pea");
    public static final ModelLayerLocation FIRE_PEA_INVERT = createLocation("fire_pea_invert");
    public static final ModelLayerLocation FIRE_PEA_BABY = createLocation("fire_pea_baby");
    public static final ModelLayerLocation FIRE_PEA_BABY_INVERT = createLocation("fire_pea_baby_invert");

    public static final ModelLayerLocation ELECTRO_PEA = createLocation("electro_pea");
    public static final ModelLayerLocation ELECTRO_PEA_OUTLINE = createLocation("electro_pea_outline");
    public static final ModelLayerLocation ELECTRO_PEA_BABY = createLocation("electro_pea_baby");
    public static final ModelLayerLocation ELECTRO_PEA_BABY_OUTLINE = createLocation("electro_pea_baby_outline");

    public static final ModelLayerLocation LIGHTNING_REED = createLocation("lightning_reed");
    public static final ModelLayerLocation LIGHTNING_REED_BABY = createLocation("lightning_reed_baby");
//    public static final ModelLayerLocation LIGHTNING_REED_OUTLINE = createLocation("lightning_reed_outline");

    public static final ModelLayerLocation GHOST_PEPPER = createLocation("ghost_pepper");
    public static final ModelLayerLocation GHOST_PEPPER_SCARE = createLocation("ghost_pepper_scare");
    public static final ModelLayerLocation GHOST_PEPPER_BABY = createLocation("ghost_pepper_baby");

    public static final ModelLayerLocation SNAPDRAGON = createLocation("snapdragon");
    public static final ModelLayerLocation SNAPDRAGON_BABY = createLocation("snapdragon_baby");

    public static final ModelLayerLocation SHADOW_PEA = createLocation("shadow_pea");
//    public static final ModelLayerLocation SHADOW_PEA_FLAME = createLocation("shadow_pea_flame");
    public static final ModelLayerLocation SHADOW_PEA_BABY = createLocation("shadow_pea_baby");

    public static final ModelLayerLocation COLD_SNAPDRAGON = createLocation("cold_snapdragon");

    public static final ModelLayerLocation MOONFLOWER = createLocation("moonflower");
    public static final ModelLayerLocation MOONFLOWER_BABY = createLocation("moonflower_baby");

    // EVOLVED | WARFARE
    public static final ModelLayerLocation WARFARE_SUNFLOWER = createLocation("warfare_sunflower");

    // COSMETICS
    public static final ModelLayerLocation GIFT_RIBBON_COSMETIC = createLocation("gift_ribbon_cosmetic");
    public static final ModelLayerLocation SHADES_COSMETIC = createLocation("shades_cosmetic");
    public static final ModelLayerLocation TOP_HAT_SUNFLOWER_COSMETIC = createLocation("top_hat_sunflower_cosmetic");
    public static final ModelLayerLocation TOP_HAT_PEA_COSMETIC = createLocation("top_hat_pea_cosmetic");
    public static final ModelLayerLocation CROWN_PEA_COSMETIC = createLocation("crown_pea_cosmetic");
    public static final ModelLayerLocation LEPRECHAUN_PEA_COSMETIC = createLocation("leprechaun_pea_cosmetic");

    public static void buffStatusLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FROZEN_ICICLES, FrozenIciclesModel::createLayer);
    }
    public static void itemLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WATERING_CAN, WateringCanModel::createLayer);
        event.registerLayerDefinition(WATERING_CAN_WATER, WateringCanModel::createWaterLayer);
        event.registerLayerDefinition(MALLET, MalletModel::createLayer);
    }
    public static void blockLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ZEN_BEACON, ZenBeaconModel::createBodyLayer);
    }
    public static void miscLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BUTTERED, ButteredModel::createBodyLayer);
        event.registerLayerDefinition(TEST_LIVING_ENTITY, TestLivingEntityModel::createBodyLayer);
    }
    public static void plantLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SUN_ORB, SunOrbModel::createBodyLayer);
//        event.registerLayerDefinition(SUN_ORB_EMISSIVE, SunOrbModel::createEmissiveLayer);
        event.registerLayerDefinition(CABBAGE_PROJECTILE, CabbageProjectileModel::createBodyLayer);
        event.registerLayerDefinition(KERNEL_PROJECTILE, KernelProjectileModel::createBodyLayer);
        event.registerLayerDefinition(MELON_PROJECTILE, MelonProjectileModel::createBodyLayer);
        event.registerLayerDefinition(PEA_PROJECTILE, PeaProjectileModel::createBodyLayer);
        event.registerLayerDefinition(PEA_PROJECTILE_OUTLINE, PeaOutlineProjectileModel::createOutlineLayer);
        event.registerLayerDefinition(ELECTRO_PEA_PROJECTILE, ElectricPeaProjectileModel::createBodyLayer);
        event.registerLayerDefinition(SOLAR_PEA_PROJECTILE, SolarPeaProjectileModel::createBodyLayer);
        event.registerLayerDefinition(STINGER_PROJECTILE, StingerProjectileModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKAT_PROJECTILE, ScatterPumpkinProjectileModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKAT_SEED_PROJECTILE, ScatterPumpkinSeedProjectileModel::createBodyLayer);
        event.registerLayerDefinition(WATER_DROPLET, WaterDropletModel::createBodyLayer);
        event.registerLayerDefinition(BOMBKIN_PROJECTILE, BombkinProjectileModel::createBodyLayer);
        event.registerLayerDefinition(BOMBKIN_SEED_PROJECTILE, BombkinSeedProjectileModel::createBodyLayer);

        event.registerLayerDefinition(SPROUT, SproutModel::createBodyLayer);
        event.registerLayerDefinition(SHROOM_SPROUT, ShroomSproutModel::createBodyLayer);
        event.registerLayerDefinition(TEST_FLOWER_HEAD_COSMETIC, TestFlowerHeadCosmetic::createBodyLayer);

        event.registerLayerDefinition(GIFT_RIBBON_COSMETIC, FlowerHeadGiftRibbonCosmetic::createBodyLayer);
        event.registerLayerDefinition(SHADES_COSMETIC, SunflowerShadesCosmeticModel::createBodyLayer);
        event.registerLayerDefinition(TOP_HAT_SUNFLOWER_COSMETIC, TopHatSunflowerCosmeticModel::createBodyLayer);
        event.registerLayerDefinition(TOP_HAT_PEA_COSMETIC, TopHatPeaHeadCosmeticModel::createBodyLayer);
        event.registerLayerDefinition(CROWN_PEA_COSMETIC, CrownPeaHeadCosmeticModel::createBodyLayer);
        event.registerLayerDefinition(LEPRECHAUN_PEA_COSMETIC, LeprechaunPeaHeadCosmeticModel::createBodyLayer);

        event.registerLayerDefinition(PEASHOOTER, PeashooterModel::createBodyLayer);
        event.registerLayerDefinition(PEASHOOTER_BABY, BabyPeashooterModel::createBodyLayer);
        event.registerLayerDefinition(SUNFLOWER, SunflowerModel::createBodyLayer);
        event.registerLayerDefinition(SUNFLOWER_BABY, BabySunflowerModel::createBodyLayer);
        event.registerLayerDefinition(CHERRY_BOMB, CherryBombModel::createBodyLayer);
        event.registerLayerDefinition(CHERRY_BOMB_BABY, BabyCherryBombModel::createBodyLayer);
        event.registerLayerDefinition(WALL_NUT, WallNutModel::createBodyLayer);
        event.registerLayerDefinition(WALL_NUT_BABY, BabyWallNutModel::createBodyLayer);
        event.registerLayerDefinition(POTATO_MINE, PotatoMineModel::createBodyLayer);
        event.registerLayerDefinition(POTATO_MINE_BABY, BabyPotatoMineModel::createBodyLayer);
        event.registerLayerDefinition(SNOW_PEA, SnowPeaModel::createBodyLayer);
        event.registerLayerDefinition(SNOW_PEA_BABY, BabySnowPeaModel::createBodyLayer);
        event.registerLayerDefinition(CHOMPER, ChomperModel::createBodyLayer);
        event.registerLayerDefinition(CHOMPER_BABY, BabyChomperModel::createBodyLayer);
        event.registerLayerDefinition(REPEATER, RepeaterModel::createBodyLayer);
        event.registerLayerDefinition(REPEATER_BABY, BabyRepeaterModel::createBodyLayer);

        event.registerLayerDefinition(PUFF_SHROOM, PuffShroomModel::createBodyLayer);
        event.registerLayerDefinition(PUFF_SHROOM_BABY, BabyPuffShroomModel::createBodyLayer);
        event.registerLayerDefinition(SUN_SHROOM, SunShroomModel::createBodyLayer);
        event.registerLayerDefinition(SUN_SHROOM_BABY, BabySunShroomModel::createBodyLayer);
        event.registerLayerDefinition(FUME_SHROOM, FumeShroomModel::createBodyLayer);
        event.registerLayerDefinition(FUME_SHROOM_BABY, BabyFumeShroomModel::createBodyLayer);
//        event.registerLayerDefinition(GRAVE_BUSTER, GraveBusterModel::createBodyLayer);
//        event.registerLayerDefinition(HYPNO_SHROOM, HypnoShroomModel::createBodyLayer);
        event.registerLayerDefinition(SCAREDY_SHROOM, ScaredyShroomModel::createBodyLayer);
        event.registerLayerDefinition(SCAREDY_SHROOM_BABY, BabyScaredyShroomModel::createBodyLayer);
        event.registerLayerDefinition(ICE_SHROOM, IceShroomModel::createBodyLayer);
        event.registerLayerDefinition(ICE_SHROOM_BABY, BabyIceShroomModel::createBodyLayer);
        event.registerLayerDefinition(DOOM_SHROOM, DoomShroomModel::createBodyLayer);
        event.registerLayerDefinition(DOOM_SHROOM_BABY, BabyDoomShroomModel::createBodyLayer);

        event.registerLayerDefinition(LILY_PAD, LilyPadModel::createBodyLayer);
//        event.registerLayerDefinition(SQUASH, SquashModel::createBodyLayer);
        event.registerLayerDefinition(THREEPEATER, ThreepeaterModel::createBodyLayer);
        event.registerLayerDefinition(THREEPEATER_BABY, BabyThreepeaterModel::createBodyLayer);
//        event.registerLayerDefinition(TANGLE_KELP, TangleKelpModel::createBodyLayer);
//        event.registerLayerDefinition(JALAPENO, JalapenoModel::createBodyLayer);
//        event.registerLayerDefinition(SPIKEWEED, SpikeweedModel::createBodyLayer);
//        event.registerLayerDefinition(TORCHWWOOD, TorchwoodModel::createBodyLayer);
        event.registerLayerDefinition(TALL_NUT, TallNutModel::createBodyLayer);

//        event.registerLayerDefinition(SEA_SHROOM, SeaShroomModel::createBodyLayer);
        event.registerLayerDefinition(PLANTERN, PlanternModel::createBodyLayer);
        event.registerLayerDefinition(PLANTERN_INVERT, PlanternModel::createInvertLayer);
        event.registerLayerDefinition(CACTUS, CactusModel::createBodyLayer);
//        event.registerLayerDefinition(BLOVER, BloverModel::createBodyLayer);
        event.registerLayerDefinition(SPLIT_PEA, SplitPeaModel::createBodyLayer);
        event.registerLayerDefinition(SPLIT_PEA_BABY, BabySplitPeaModel::createBodyLayer);
//        event.registerLayerDefinition(STARFRUIT, StarfruitModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKIN, PumpkinModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKIN_OUTLINE, PumpkinModel::createOutlineLayer);
//        event.registerLayerDefinition(PUMPKIN_JACKENSTEIN, PumpkinOutlineModel::createBodyLayer);
//        event.registerLayerDefinition(PUMPKIN_JACKENSTEIN_OUTLINE, PumpkinOutlineModel::createOutlineLayer);
//        event.registerLayerDefinition(MAGNET_SHROOM, MagnetShroomModel::createBodyLayer);

        event.registerLayerDefinition(CABBAGE_PULT, CabbagePultModel::createBodyLayer);
        event.registerLayerDefinition(CABBAGE_PULT_BABY, BabyCabbagePultModel::createBodyLayer);
//        event.registerLayerDefinition(FLOWER_POT, FlowerPotModel::createBodyLayer);
        event.registerLayerDefinition(KERNEL_PULT, KernelPultModel::createBodyLayer);
        event.registerLayerDefinition(KERNEL_PULT_BABY, BabyKernelPultModel::createBodyLayer);
//        event.registerLayerDefinition(COFFEE_BEAN, CoffeeBeanModel::createBodyLayer);
//        event.registerLayerDefinition(GARLIC, GarlicModel::createBodyLayer);
//        event.registerLayerDefinition(UMBRELLA_LEAF, UmbrellaLeafModel::createBodyLayer);
        event.registerLayerDefinition(MARIGOLD, MarigoldModel::createBodyLayer);
        event.registerLayerDefinition(MARIGOLD_BABY, BabyMarigoldModel::createBodyLayer);
        event.registerLayerDefinition(MELON_PULT, MelonPultModel::createBodyLayer);
        event.registerLayerDefinition(MELON_PULT_BABY, BabyMelonPultModel::createBodyLayer);

        event.registerLayerDefinition(GATLING_PEA, GatlingPeaModel::createBodyLayer);
        event.registerLayerDefinition(TWIN_SUNFLOWER, TwinSunflowerModel::createBodyLayer);
        event.registerLayerDefinition(GLOOM_SHROOM, GloomShroomModel::createBodyLayer);
        event.registerLayerDefinition(CATTAIL, CattailModel::createBodyLayer);
        event.registerLayerDefinition(WINTER_MELON, WinterMelonModel::createBodyLayer);
//        event.registerLayerDefinition(GOLD_MAGNET, GoldMagnetModel::createBodyLayer);
//        event.registerLayerDefinition(SPIKEROCK, SpikerockModel::createBodyLayer);
//        event.registerLayerDefinition(COB_CANNON, CobCannonModel::createBodyLayer);

//        event.registerLayerDefinition(EXPLODE_O_NUT, ExplodeONutModel::createBodyLayer);

        event.registerLayerDefinition(FIRE_PEA, FirePeaModel.createBodyLayer(FWModelType.DEFAULT));
        event.registerLayerDefinition(FIRE_PEA_INVERT, FirePeaModel.createBodyLayer(FWModelType.JUST_FEATURES));
        event.registerLayerDefinition(FIRE_PEA_BABY, BabyFirePeaModel.createBodyLayer(FWModelType.DEFAULT));
        event.registerLayerDefinition(FIRE_PEA_BABY_INVERT, BabyFirePeaModel.createBodyLayer(FWModelType.JUST_FEATURES));
        event.registerLayerDefinition(ELECTRO_PEA, ElectroPeaModel.createBodyLayer(FWModelType.DEFAULT));
        event.registerLayerDefinition(ELECTRO_PEA_OUTLINE, ElectroPeaModel.createBodyLayer(FWModelType.JUST_FEATURES));
        event.registerLayerDefinition(ELECTRO_PEA_BABY, BabyElectroPeaModel.createBodyLayer(FWModelType.DEFAULT));
        event.registerLayerDefinition(ELECTRO_PEA_BABY_OUTLINE, BabyElectroPeaModel.createBodyLayer(FWModelType.JUST_FEATURES));

        event.registerLayerDefinition(CURENDULA, CurendulaModel::createBodyLayer);
        event.registerLayerDefinition(CURENDULA_BABY, BabyCurendulaModel::createBodyLayer);

        event.registerLayerDefinition(FROST_PEA, FrostPeaModel::createBodyLayer);

        event.registerLayerDefinition(SCATTER_TAIL, ScatterTailModel::createBodyLayer);

        event.registerLayerDefinition(AMPLIFLOWER, AmpliflowerModel::createBodyLayer);
        event.registerLayerDefinition(AMPLIFLOWER_BABY, BabyAmpliflowerModel::createBodyLayer);

        event.registerLayerDefinition(SOLAR_PEA, SolarPeaModel::createBodyLayer);

        event.registerLayerDefinition(LIGHTNING_REED, LightningReedModel::createBodyLayer);
        event.registerLayerDefinition(LIGHTNING_REED_BABY, BabyLightningReedModel::createBodyLayer);

        event.registerLayerDefinition(GHOST_PEPPER, GhostPepperModel::createBodyLayer);
        event.registerLayerDefinition(GHOST_PEPPER_SCARE, GhostPepperScareModel::createBodyLayer);
        event.registerLayerDefinition(GHOST_PEPPER_BABY, BabyGhostPepperModel::createBodyLayer);

        event.registerLayerDefinition(SNAPDRAGON, SnapdragonModel::createBodyLayer);
        event.registerLayerDefinition(SNAPDRAGON_BABY, BabySnapdragonModel::createBodyLayer);

        event.registerLayerDefinition(SHADOW_PEA, ShadowPeaModel::createBodyLayer);
//        event.registerLayerDefinition(SHADOW_PEA_BABY, BabyShadowPeaModel::createBodyLayer);

        event.registerLayerDefinition(COLD_SNAPDRAGON, ColdSnapdragonModel::createBodyLayer);

        event.registerLayerDefinition(MOONFLOWER, MoonflowerModel::createBodyLayer);
        event.registerLayerDefinition(MOONFLOWER_BABY, BabyMoonflowerModel::createBodyLayer);

        event.registerLayerDefinition(WARFARE_SUNFLOWER, WarfareSunflowerModel::createBodyLayer);
    }

    public static final ModelLayerLocation BROWNCOAT = createLocation("browncoat");
    public static final ModelLayerLocation IMP = createLocation("imp");

    public static void zombieLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BROWNCOAT, BrowncoatZombieModel::createBodyLayer);
        event.registerLayerDefinition(IMP, AbstractBaseImpModel::createBodyLayer);
    }

    private static ModelLayerLocation createLocation(String model) { return new ModelLayerLocation(fwId(FWID, model), "main"); }
}

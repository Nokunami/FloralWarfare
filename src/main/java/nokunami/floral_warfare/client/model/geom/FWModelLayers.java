package nokunami.floral_warfare.client.model.geom;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import nokunami.floral_warfare.client.model.SunOrbModel;
import nokunami.floral_warfare.client.model.plants.*;
import nokunami.floral_warfare.client.model.projectile.*;
import nokunami.floral_warfare.client.model.zombies.BrowncoatZombieModel;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@OnlyIn(Dist.CLIENT)
public class FWModelLayers {
    public static final ModelLayerLocation SUN_ORB = createLocation("sun_orb");
    public static final ModelLayerLocation SUN_ORB_EMISSIVE = createLocation("sun_orb_emissive");
    public static final ModelLayerLocation CABBAGE_PROJECTILE = createLocation("cabbage_projectile");
    public static final ModelLayerLocation KERNEL_PROJECTILE = createLocation("kernel_projectile");
    public static final ModelLayerLocation MELON_PROJECTILE = createLocation("melon_projectile");
    public static final ModelLayerLocation ELECTRO_PEA_PROJECTILE = createLocation("electro_pea_projectile");
    public static final ModelLayerLocation STINGER_PROJECTILE = createLocation("stinger_projectile");
    public static final ModelLayerLocation PUMPKAT_PROJECTILE = createLocation("pumpkat_projectile");
    public static final ModelLayerLocation PUMPKAT_SEED_PROJECTILE = createLocation("pumpkat_seed_projectile");

    public static final ModelLayerLocation SPROUT = createLocation("sprout");
    public static final ModelLayerLocation SHROOM_SPROUT = createLocation("shroom_sprout");

    public static final ModelLayerLocation PEASHOOTER = createLocation("peashooter");
    public static final ModelLayerLocation SUNFLOWER = createLocation("sunflower");
    public static final ModelLayerLocation CHERRY_BOMB = createLocation("cherry_bomb");
    public static final ModelLayerLocation WALL_NUT = createLocation("wall_nut");
    public static final ModelLayerLocation POTATO_MINE = createLocation("potato_mine");
    public static final ModelLayerLocation SNOW_PEA = createLocation("snowpea");
    public static final ModelLayerLocation CHOMPER = createLocation("chomper");
    public static final ModelLayerLocation REPEATER = createLocation("repeater");

    public static final ModelLayerLocation PUFF_SHROOM = createLocation("puff_shroom");
    public static final ModelLayerLocation SUN_SHROOM = createLocation("sun_shroom");
    public static final ModelLayerLocation FUME_SHROOM = createLocation("fume_shroom");
    public static final ModelLayerLocation GRAVE_BUSTER = createLocation("grave_buster");
    public static final ModelLayerLocation HYPNO_SHROOM = createLocation("hypno_shroom");
    public static final ModelLayerLocation SCAREDY_SHROOM = createLocation("scaredy_shroom");
    public static final ModelLayerLocation ICE_SHROOM = createLocation("ice_shroom");
    public static final ModelLayerLocation DOOM_SHROOM = createLocation("doom_shroom");

    public static final ModelLayerLocation LILY_PAD = createLocation("lily_pad");
    public static final ModelLayerLocation SQUASH = createLocation("squash");
    public static final ModelLayerLocation THREEPEATER = createLocation("threepeater");
    public static final ModelLayerLocation TANGLE_KELP = createLocation("tangle_kelp");
    public static final ModelLayerLocation JALAPENO = createLocation("jalapeno");
    public static final ModelLayerLocation SPIKEWEED = createLocation("spikeweed");
    public static final ModelLayerLocation TORCHWWOOD = createLocation("torchwood");
    public static final ModelLayerLocation TALL_NUT = createLocation("tall_nut");

    public static final ModelLayerLocation SEA_SHROOM = createLocation("sea_shroom");
    public static final ModelLayerLocation PLANTERN = createLocation("plantern");
    public static final ModelLayerLocation PLANTERN_INVERT = createLocation("plantern_invert");
    public static final ModelLayerLocation CACTUS = createLocation("cactus");
    public static final ModelLayerLocation BLOVER = createLocation("blover");
    public static final ModelLayerLocation SPLIT_PEA = createLocation("split_pea");
    public static final ModelLayerLocation STARFRUIT = createLocation("starfruit");
    public static final ModelLayerLocation PUMPKIN = createLocation("pumpkin");
    public static final ModelLayerLocation MAGNET_SHROOM = createLocation("magnet_shroom");

    public static final ModelLayerLocation CABBAGE_PULT = createLocation("cabbage_pult");
    public static final ModelLayerLocation FLOWER_POT = createLocation("flower_pot");
    public static final ModelLayerLocation KERNEL_PULT = createLocation("kernel_pult");
    public static final ModelLayerLocation COFFEE_BEAN = createLocation("coffee_bean");
    public static final ModelLayerLocation GARLIC = createLocation("garlic");
    public static final ModelLayerLocation UMBRELLA_LEAF = createLocation("umbrella_leaf");
    public static final ModelLayerLocation MARIGOLD = createLocation("marigold");
    public static final ModelLayerLocation MELON_PULT = createLocation("melon_pult");

    public static final ModelLayerLocation GATLING_PEA = createLocation("gatling_pea");
    public static final ModelLayerLocation TWIN_SUNFLOWER = createLocation("twin_sunflower");
    public static final ModelLayerLocation GLOOM_SHROOM = createLocation("gloom_shroom");
    public static final ModelLayerLocation CATTAIL = createLocation("cattail");
    public static final ModelLayerLocation WINTER_MELON = createLocation("winter_melon");
    public static final ModelLayerLocation GOLD_MAGNET = createLocation("gold_magnet");
    public static final ModelLayerLocation SPIKEROCK = createLocation("spikerock");
    public static final ModelLayerLocation COB_CANNON = createLocation("cob_cannon");

    public static final ModelLayerLocation EXPLODE_O_NUT = createLocation("explode_o_nut");


    public static final ModelLayerLocation FIREPEA = createLocation("firepea");
    public static final ModelLayerLocation FIREPEA_FIRE_INVERT = createLocation("firepea_fire_invert");
    public static final ModelLayerLocation ELECTRO_PEA = createLocation("electro_pea");
    public static final ModelLayerLocation ELECTRO_PEA_OUTLINE = createLocation("electro_pea_outline");

    public static final ModelLayerLocation CURENDULA = createLocation("curendula");

    public static final ModelLayerLocation FROST_PEA = createLocation("frost_pea");

    public static final ModelLayerLocation SCATTER_TAIL = createLocation("scatter_tail");

    public static final ModelLayerLocation AMPLIFLOWER = createLocation("ampliflower");

    public static final ModelLayerLocation SOLAR_PEA = createLocation("solar_pea");

    public static final ModelLayerLocation LIGHTNING_REED = createLocation("lightning_reed");
    public static final ModelLayerLocation LIGHTNING_REED_OUTLINE = createLocation("lightning_reed_outline");

    public static void plantLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SUN_ORB, SunOrbModel::createBodyLayer);
        event.registerLayerDefinition(SUN_ORB_EMISSIVE, SunOrbModel::createEmissiveLayer);
        event.registerLayerDefinition(CABBAGE_PROJECTILE, CabbageProjectileModel::createBodyLayer);
        event.registerLayerDefinition(KERNEL_PROJECTILE, KernelProjectileModel::createBodyLayer);
        event.registerLayerDefinition(MELON_PROJECTILE, MelonProjectileModel::createBodyLayer);
        event.registerLayerDefinition(ELECTRO_PEA_PROJECTILE, ElectroPeaProjectileModel::createBodyLayer);
        event.registerLayerDefinition(STINGER_PROJECTILE, StingerProjectileModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKAT_PROJECTILE, ScatterPumpkinProjectileModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKAT_SEED_PROJECTILE, ScatterPumpkinSeedProjectileModel::createBodyLayer);

        event.registerLayerDefinition(SPROUT, SproutModel::createBodyLayer);
        event.registerLayerDefinition(SHROOM_SPROUT, ShroomSproutModel::createBodyLayer);

        event.registerLayerDefinition(PEASHOOTER, PeashooterModel::createBodyLayer);
        event.registerLayerDefinition(SUNFLOWER, SunflowerModel::createBodyLayer);
        event.registerLayerDefinition(CHERRY_BOMB, CherryBombModel::createBodyLayer);
        event.registerLayerDefinition(WALL_NUT, WallnutModel::createBodyLayer);
        event.registerLayerDefinition(POTATO_MINE, PotatoMineModel::createBodyLayer);
        event.registerLayerDefinition(SNOW_PEA, SnowPeaModel::createBodyLayer);
        event.registerLayerDefinition(CHOMPER, ChomperModel::createBodyLayer);
        event.registerLayerDefinition(REPEATER, RepeaterModel::createBodyLayer);

        event.registerLayerDefinition(PUFF_SHROOM, PuffShroomModel::createBodyLayer);
        event.registerLayerDefinition(SUN_SHROOM, SunShroomModel::createBodyLayer);
        event.registerLayerDefinition(FUME_SHROOM, FumeShroomModel::createBodyLayer);
//        event.registerLayerDefinition(GRAVE_BUSTER, GraveBusterModel::createBodyLayer);
//        event.registerLayerDefinition(HYPNO_SHROOM, HypnoShroomModel::createBodyLayer);
        event.registerLayerDefinition(SCAREDY_SHROOM, ScaredyShroomModel::createBodyLayer);
        event.registerLayerDefinition(ICE_SHROOM, IceShroomModel::createBodyLayer);
        event.registerLayerDefinition(DOOM_SHROOM, DoomShroomModel::createBodyLayer);

        event.registerLayerDefinition(LILY_PAD, LilyPadModel::createBodyLayer);
//        event.registerLayerDefinition(SQUASH, SquashModel::createBodyLayer);
        event.registerLayerDefinition(THREEPEATER, ThreepeaterModel::createBodyLayer);
//        event.registerLayerDefinition(TANGLE_KELP, TangleKelpModel::createBodyLayer);
//        event.registerLayerDefinition(JALAPENO, JalapenoModel::createBodyLayer);
//        event.registerLayerDefinition(SPIKEWEED, SpikeweedModel::createBodyLayer);
//        event.registerLayerDefinition(TORCHWWOOD, TorchwoodModel::createBodyLayer);
//        event.registerLayerDefinition(TALL_NUT, TallNutModel::createBodyLayer);

//        event.registerLayerDefinition(SEA_SHROOM, SeaShroomModel::createBodyLayer);
        event.registerLayerDefinition(PLANTERN, PlanternModel::createBodyLayer);
        event.registerLayerDefinition(PLANTERN_INVERT, PlanternModel::createInvertLayer);
//        event.registerLayerDefinition(CACTUS, CactusModel::createBodyLayer);
//        event.registerLayerDefinition(BLOVER, BloverModel::createBodyLayer);
        event.registerLayerDefinition(SPLIT_PEA, SplitPeaModel::createBodyLayer);
//        event.registerLayerDefinition(STARFRUIT, StarfruitModel::createBodyLayer);
        event.registerLayerDefinition(PUMPKIN, PumpkinModel::createBodyLayer);
//        event.registerLayerDefinition(MAGNET_SHROOM, MagnetShroomModel::createBodyLayer);

        event.registerLayerDefinition(CABBAGE_PULT, CabbagePultModel::createBodyLayer);
//        event.registerLayerDefinition(FLOWER_POT, FlowerPotModel::createBodyLayer);
        event.registerLayerDefinition(KERNEL_PULT, KernelPultModel::createBodyLayer);
//        event.registerLayerDefinition(COFFEE_BEAN, CoffeeBeanModel::createBodyLayer);
//        event.registerLayerDefinition(GARLIC, GarlicModel::createBodyLayer);
//        event.registerLayerDefinition(UMBRELLA_LEAF, UmbrellaLeafModel::createBodyLayer);
//        event.registerLayerDefinition(MARIGOLD, MarigoldModel::createBodyLayer);
        event.registerLayerDefinition(MELON_PULT, MelonPultModel::createBodyLayer);

        event.registerLayerDefinition(GATLING_PEA, GatlingPeaModel::createBodyLayer);
        event.registerLayerDefinition(TWIN_SUNFLOWER, TwinSunflowerModel::createBodyLayer);
//        event.registerLayerDefinition(GLOOM_SHROOM, GLoomShroomModel::createBodyLayer);
        event.registerLayerDefinition(CATTAIL, CattailModel::createBodyLayer);
        event.registerLayerDefinition(WINTER_MELON, WinterMelonModel::createBodyLayer);
//        event.registerLayerDefinition(GOLD_MAGNET, GoldMagnetModel::createBodyLayer);
//        event.registerLayerDefinition(SPIKEROCK, SpikerockModel::createBodyLayer);
//        event.registerLayerDefinition(COB_CANNON, CobCannonModel::createBodyLayer);

//        event.registerLayerDefinition(EXPLODE_O_NUT, ExplodeONutModel::createBodyLayer);

        event.registerLayerDefinition(FIREPEA, FirePeaModel::createBodyLayer);
        event.registerLayerDefinition(FIREPEA_FIRE_INVERT, () -> FirePeaModel.createBodyLayer(AbstractBaseLeafModel.ModelType.JUST_FEATURES));
        event.registerLayerDefinition(ELECTRO_PEA, ElectroPeaModel::createBodyLayer);
        event.registerLayerDefinition(ELECTRO_PEA_OUTLINE, () -> ElectroPeaModel.createBodyLayer(AbstractBaseLeafModel.ModelType.JUST_FEATURES));

        event.registerLayerDefinition(CURENDULA, CurendulaModel::createBodyLayer);

        event.registerLayerDefinition(FROST_PEA, FrostPeaModel::createBodyLayer);

        event.registerLayerDefinition(SCATTER_TAIL, ScatterTailModel::createBodyLayer);

        event.registerLayerDefinition(AMPLIFLOWER, AmpliflowerModel::createBodyLayer);

        event.registerLayerDefinition(SOLAR_PEA, SolarPeaModel::createBodyLayer);

        event.registerLayerDefinition(LIGHTNING_REED, LightningReedModel::createBodyLayer);
        event.registerLayerDefinition(LIGHTNING_REED_OUTLINE, LightningReedModel::createOutlineLayer);
    }

    public static final ModelLayerLocation BROWNCOAT = createLocation("browncoat");

    public static void zombieLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BROWNCOAT, BrowncoatZombieModel::createBodyLayer);
    }

    private static ModelLayerLocation createLocation(String model) {
        return new ModelLayerLocation(new ResourceLocation(FWID, model), "main");
    }
}

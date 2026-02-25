package nokunami.floral_warfare.common.registries;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.CameraShake;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;
import nokunami.floral_warfare.common.entity.plants.basic.appease.*;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.plants.basic.contain.LilyPad;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.*;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.*;
import nokunami.floral_warfare.common.entity.plants.basic.winter.WinterMelon;
import nokunami.floral_warfare.common.entity.plants.sprout.*;
import nokunami.floral_warfare.common.entity.projectile.*;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.PlantSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.ExplodeONut;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cattail;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;
import nokunami.floral_warfare.common.entity.plants.basic.winter.FrostPea;
import nokunami.floral_warfare.common.entity.plants.basic.winter.IceShroom;
import nokunami.floral_warfare.common.entity.plants.basic.winter.SnowPea;
import nokunami.floral_warfare.common.entity.zombies.basic.Browncoat;
import nokunami.floral_warfare.common.entity.projectile.lobbed.CabbageProjectile;
import nokunami.floral_warfare.common.entity.projectile.lobbed.KernelProjectile;
import nokunami.floral_warfare.common.entity.projectile.lobbed.MelonProjectile;
import nokunami.floral_warfare.common.entity.projectile.straight.*;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, FWID);

    public static final RegistryObject<EntityType<CameraShake>> CAMERA_SHAKE = ENTITY.register("camera_shake",
            () -> EntityType.Builder.<CameraShake>of(CameraShake::new, MobCategory.MISC).fireImmune().noSummon().sized(1F, 1F).updateInterval(Integer.MAX_VALUE).build("camera_shake"));

    public static final RegistryObject<EntityType<PeaProjectile>> PEA = ENTITY.register("pea",
            () -> EntityType.Builder.<PeaProjectile>of(PeaProjectile::new, MobCategory.MISC).sized(0.3F, 0.3F).build("pea"));

    public static final RegistryObject<EntityType<PuffSporeProjectile>> SPORE = ENTITY.register("spore",
            () -> EntityType.Builder.<PuffSporeProjectile>of(PuffSporeProjectile::new, MobCategory.MISC).sized(0.3F, 0.3F).build("spore"));

    public static final RegistryObject<EntityType<FumeProjectile>> FUME = ENTITY.register("spore_fume",
            () -> EntityType.Builder.<FumeProjectile>of(FumeProjectile::new, MobCategory.MISC).sized(1F, 1F).build("spore_fume"));

    public static final RegistryObject<EntityType<SunOrb>> SUN = ENTITY.register("sun",
            () -> EntityType.Builder.<SunOrb>of(SunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("sun"));

    public static final RegistryObject<EntityType<PlantHealingSunOrb>> PLANT_HEALING_SUN = ENTITY.register("plant_healing_sun",
            () -> EntityType.Builder.<PlantHealingSunOrb>of(PlantHealingSunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("plant_healing_sun"));

    public static final RegistryObject<EntityType<PlantSunOrb>> PLANT_SUN = ENTITY.register("plant_sun",
            () -> EntityType.Builder.<PlantSunOrb>of(PlantSunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("plant_sun"));

    public static final RegistryObject<EntityType<PotatoMineExplosion>> POTATO_MINE_EXPLOSION = ENTITY.register("spudow",
            () -> EntityType.Builder.of(PotatoMineExplosion::new, MobCategory.MISC).sized(0.2F, 0.2F).build("spudow"));

    public static final RegistryObject<EntityType<CabbageProjectile>> CABBAGE_PROJECTILE = ENTITY.register("cabbage_projectile",
            () -> EntityType.Builder.<CabbageProjectile>of(CabbageProjectile::new, MobCategory.MISC).sized(0.4F, 0.4F).build("cabbage_projectile"));

    public static final RegistryObject<EntityType<KernelProjectile>> KERNEL_PROJECTILE = ENTITY.register("kernel_projectile",
            () -> EntityType.Builder.<KernelProjectile>of(KernelProjectile::new, MobCategory.MISC).sized(0.3F, 0.3F).build("kernel_projectile"));

    public static final RegistryObject<EntityType<MelonProjectile>> MELON_PROJECTILE = ENTITY.register("melon_projectile",
            () -> EntityType.Builder.<MelonProjectile>of(MelonProjectile::new, MobCategory.MISC).sized(0.45F, 0.45F).build("melon_projectile"));

    public static final RegistryObject<EntityType<ElectroPeaProjectile>> ELECTRO_PEA_PROJECTILE = ENTITY.register("electro_pea_projectile",
            () -> EntityType.Builder.<ElectroPeaProjectile>of(ElectroPeaProjectile::new, MobCategory.MISC).sized(0.2F, 0.2F).build("electro_pea_projectile"));

    public static final RegistryObject<EntityType<StingerProjectile>> STINGER = ENTITY.register("stinger",
            () -> EntityType.Builder.<StingerProjectile>of(StingerProjectile::new, MobCategory.MISC).sized(0.3F, 0.3F).build("stinger"));

    public static final RegistryObject<EntityType<ScatterPumpkinBombProjectile>> SCATTER_PUMPKIN_BOMB = ENTITY.register("scatter_pumpkin_bomb",
            () -> EntityType.Builder.<ScatterPumpkinBombProjectile>of(ScatterPumpkinBombProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).build("scatter_pumpkin_bomb"));

    public static final RegistryObject<EntityType<ScatterPumpkinSeedProjectile>> SCATTER_PUMPKAT_SEED = ENTITY.register("scatter_pumpkin_seed",
            () -> EntityType.Builder.<ScatterPumpkinSeedProjectile>of(ScatterPumpkinSeedProjectile::new, MobCategory.MISC).sized(0.25F, 0.25F).build("scatter_pumpkin_seed"));

    public static final RegistryObject<EntityType<SolarPeaProjectile>> SOLAR_PEA_PROJECTILE = ENTITY.register("solar_pea_projectile",
            () -> EntityType.Builder.<SolarPeaProjectile>of(SolarPeaProjectile::new, MobCategory.MISC).sized(0.3F, 0.3F).build("solar_pea_projectile"));

    public static final RegistryObject<EntityType<SunBombProjectile>> SUN_BOMB = ENTITY.register("sun_bomb",
            () -> EntityType.Builder.<SunBombProjectile>of(SunBombProjectile::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10).build("sun_bomb"));

    public static final RegistryObject<EntityType<IcySunBombProjectile>> ICY_SUN_BOMB = ENTITY.register("icy_sun_bomb",
            () -> EntityType.Builder.<IcySunBombProjectile>of(IcySunBombProjectile::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10).build("icy_sun_bomb"));

    public static final RegistryObject<EntityType<Sprout>> SPROUT = ENTITY.register("sprout",
            () -> EntityType.Builder.of(Sprout::new, MobCategory.MISC).sized(0.3F, 0.5F).build("sprout"));
    public static final RegistryObject<EntityType<PeaSprout>> PEA_SPROUT = ENTITY.register("pea_sprout",
            () -> EntityType.Builder.of(PeaSprout::new, MobCategory.MISC).sized(0.3F, 0.5F).build("pea_sprout"));
    public static final RegistryObject<EntityType<SunSprout>> SUN_SPROUT = ENTITY.register("sun_sprout",
            () -> EntityType.Builder.of(SunSprout::new, MobCategory.MISC).sized(0.3F, 0.5F).build("sun_sprout"));
    public static final RegistryObject<EntityType<LatentSprout>> LATENT_SPROUT = ENTITY.register("latent_sprout",
            () -> EntityType.Builder.of(LatentSprout::new, MobCategory.MISC).sized(0.3F, 0.5F).build("latent_sprout"));
    public static final RegistryObject<EntityType<ShroomSprout>> SHROOM_SPROUT = ENTITY.register("shroom_sprout",
            () -> EntityType.Builder.of(ShroomSprout::new, MobCategory.MISC).sized(0.3F, 0.5F).build("shroom_sprout"));

    public static final RegistryObject<EntityType<Peashooter>> PEASHOOTER = ENTITY.register("peashooter",
            () -> EntityType.Builder.of(Peashooter::new, MobCategory.MISC).sized(0.75F, 0.9F).build("peashooter"));
    public static final RegistryObject<EntityType<Sunflower>> SUNFLOWER = ENTITY.register("sunflower",
            () -> EntityType.Builder.of(Sunflower::new, MobCategory.MISC).sized(0.75F, 0.9F).build("sunflower"));
    public static final RegistryObject<EntityType<CherryBomb>> CHERRY_BOMB = ENTITY.register("cherry_bomb",
            () -> EntityType.Builder.of(CherryBomb::new, MobCategory.MISC).sized(0.75F, 0.9F).build("cherry_bomb"));
    public static final RegistryObject<EntityType<WallNut>> WALL_NUT = ENTITY.register("wall_nut",
            () -> EntityType.Builder.of(WallNut::new, MobCategory.MISC).sized(0.75F, 0.9F).build("wall_nut"));
    public static final RegistryObject<EntityType<PotatoMine>> POTATO_MINE = ENTITY.register("potato_mine",
            () -> EntityType.Builder.of(PotatoMine::new, MobCategory.MISC).sized(0.75F, 0.9F).build("potato_mine"));
    public static final RegistryObject<EntityType<SnowPea>> SNOW_PEA = ENTITY.register("snow_pea",
            () -> EntityType.Builder.of(SnowPea::new, MobCategory.MISC).sized(0.75F, 0.9F).build("snow_pea"));
    public static final RegistryObject<EntityType<Chomper>> CHOMPER = ENTITY.register("chomper",
            () -> EntityType.Builder.of(Chomper::new, MobCategory.MISC).sized(0.9F, 1.2F).build("chomper"));
    public static final RegistryObject<EntityType<Repeater>> REPEATER = ENTITY.register("repeater",
            () -> EntityType.Builder.of(Repeater::new, MobCategory.MISC).sized(0.75F, 0.9F).build("repeater"));

    public static final RegistryObject<EntityType<PuffShroom>> PUFF_SHROOM = ENTITY.register("puff_shroom",
            () -> EntityType.Builder.of(PuffShroom::new, MobCategory.MISC).sized(0.5F, 0.4F).build("puff_shroom"));
    public static final RegistryObject<EntityType<SunShroom>> SUN_SHROOM = ENTITY.register("sun_shroom",
            () -> EntityType.Builder.of(SunShroom::new, MobCategory.MISC).sized(0.75F, 0.9F).build("sun_shroom"));
    public static final RegistryObject<EntityType<FumeShroom>> FUME_SHROOM = ENTITY.register("fume_shroom",
            () -> EntityType.Builder.of(FumeShroom::new, MobCategory.MISC).sized(0.75F, 0.75F).build("fume_shroom"));
//    public static final RegistryObject<EntityType<GraveBuster>> GRAVE_BUTSTER = ENTITY.register("grave_buster",
//            () -> EntityType.Builder.of(GraveBuster::new, MobCategory.MISC).sized(0.75F, 0.8F).build("grave_buster"));
//    public static final RegistryObject<EntityType<HypnoShroom>> HYPNO_SHROOM = ENTITY.register("hypno_shroom",
//            () -> EntityType.Builder.of(HypnoShroom::new, MobCategory.MISC).sized(0.75F, 0.6F).build("hypno_shroom"));
    public static final RegistryObject<EntityType<ScaredyShroom>> SCAREDY_SHROOM = ENTITY.register("scaredy_shroom",
            () -> EntityType.Builder.of(ScaredyShroom::new, MobCategory.MISC).sized(0.5F, 1.1F).build("scaredy_shroom"));
    public static final RegistryObject<EntityType<IceShroom>> ICE_SHROOM = ENTITY.register("ice_shroom",
            () -> EntityType.Builder.of(IceShroom::new, MobCategory.MISC).sized(0.75F, 0.75F).build("ice_shroom"));
    public static final RegistryObject<EntityType<DoomShroom>> DOOM_SHROOM = ENTITY.register("doom_shroom",
            () -> EntityType.Builder.of(DoomShroom::new, MobCategory.MISC).sized(0.8F, 1F).build("doom_shroom"));

    public static final RegistryObject<EntityType<LilyPad>> LILY_PAD = ENTITY.register("lily_pad",
            () -> EntityType.Builder.of(LilyPad::new, MobCategory.MISC).sized(0.9F, 0.1F).build("lily_pad"));
//    public static final RegistryObject<EntityType<Squash>> SQUASH = ENTITY.register("squash",
//            () -> EntityType.Builder.of(Squash::new, MobCategory.MISC).sized(0.8F, 1.0F).build("squash"));
    public static final RegistryObject<EntityType<Threepeater>> THREEPEATER = ENTITY.register("threepeater",
            () -> EntityType.Builder.of(Threepeater::new, MobCategory.MISC).sized(0.75F, 0.9F).build("threepeater"));
    public static final RegistryObject<EntityType<ThreepeaterHead>> THREEPEATER_HEAD = ENTITY.register("threepeater_head",
            () -> EntityType.Builder.<ThreepeaterHead>of(ThreepeaterHead::new, MobCategory.MISC).sized(0.3F, 0.3F).build("threepeater_head"));
//    public static final RegistryObject<EntityType<TangleKelp>> TANGLE_KELP = ENTITY.register("tangle_kelp",
//            () -> EntityType.Builder.of(TangleKelp::new, MobCategory.MISC).sized(0.75F, 0.4F).build("tangle_kelp"));
//    public static final RegistryObject<EntityType<Jalapeno>> JALAPENO = ENTITY.register("jalapeno",
//            () -> EntityType.Builder.of(Jalapeno::new, MobCategory.MISC).sized(0.75F, 0.9F).build("jalapeno"));
//    public static final RegistryObject<EntityType<Spikeweed>> SPIKEWEED = ENTITY.register("spikeweed",
//            () -> EntityType.Builder.of(Spikeweed::new, MobCategory.MISC).sized(0.9F, 0.2F).build("spikeweed"));
    public static final RegistryObject<EntityType<Torchwood>> TORCHWOOD = ENTITY.register("torchwood",
            () -> EntityType.Builder.of(Torchwood::new, MobCategory.MISC).sized(0.75F, 0.9F).build("torchwood"));
    public static final RegistryObject<EntityType<TallNut>> TALL_NUT = ENTITY.register("tall_nut",
            () -> EntityType.Builder.of(TallNut::new, MobCategory.MISC).sized(0.9F, 1.6F).build("tall_nut"));

//    public static final RegistryObject<EntityType<SeaShroom>> SEA_SHROOM = ENTITY.register("sea_shroom",
//            () -> EntityType.Builder.of(SeaShroom::new, MobCategory.MISC).sized(0.5F, 0.4F).build("sea_shroom"));
    public static final RegistryObject<EntityType<Plantern>> PLANTERN = ENTITY.register("plantern",
            () -> EntityType.Builder.of(Plantern::new, MobCategory.MISC).sized(0.5F, 1F).build("plantern"));
//    public static final RegistryObject<EntityType<Cactus>> CACTUS = ENTITY.register("cactus",
//            () -> EntityType.Builder.of(Cactus::new, MobCategory.MISC).sized(0.75F, 0.9F).build("cactus"));
//    public static final RegistryObject<EntityType<Blover>> BLOVER = ENTITY.register("blover",
//            () -> EntityType.Builder.of(Blover::new, MobCategory.MISC).sized(0.75F, 0.9F).build("blover"));
    public static final RegistryObject<EntityType<SplitPea>> SPLIT_PEA = ENTITY.register("split_pea",
            () -> EntityType.Builder.of(SplitPea::new, MobCategory.MISC).sized(0.75F, 0.9F).build("split_pea"));
    public static final RegistryObject<EntityType<SplitPeaHead>> SPLIT_PEA_HEAD = ENTITY.register("split_pea_head",
            () -> EntityType.Builder.<SplitPeaHead>of(SplitPeaHead::new, MobCategory.MISC).sized(0.3F, 0.3F).build("split_pea_head"));
//    public static final RegistryObject<EntityType<Starfruit>> STARFRUIT = ENTITY.register("starfruit",
//            () -> EntityType.Builder.of(Starfruit::new, MobCategory.MISC).sized(0.75F, 0.3F).build("starfruit"));
    public static final RegistryObject<EntityType<Pumpkin>> PUMPKIN = ENTITY.register("pumpkin",
            () -> EntityType.Builder.of(Pumpkin::new, MobCategory.MISC).sized(1.25F, 0.65F).build("pumpkin"));
//    public static final RegistryObject<EntityType<MagnetShroom>> MAGNET_SHROOM = ENTITY.register("magnet_shroom",
//            () -> EntityType.Builder.of(MagnetShroom::new, MobCategory.MISC).sized(0.75F, 0.9F).build("magnet_shroom"));

    public static final RegistryObject<EntityType<CabbagePult>> CABBAGE_PULT = ENTITY.register("cabbage_pult",
            () -> EntityType.Builder.of(CabbagePult::new, MobCategory.MISC).sized(0.5F, 0.8F).build("cabbage_pult"));
//    public static final RegistryObject<EntityType<FlowerPot>> FLOWER_POT = ENTITY.register("flower_pot",
//            () -> EntityType.Builder.of(FlowerPot::new, MobCategory.MISC).sized(0.8F, 0.5F).build("flower_pot"));
    public static final RegistryObject<EntityType<KernelPult>> KERNEL_PULT = ENTITY.register("kernel_pult",
            () -> EntityType.Builder.of(KernelPult::new, MobCategory.MISC).sized(0.5F, 0.8F).build("kernel_pult"));
//    public static final RegistryObject<EntityType<CoffeeBean>> COFFEE_BEAN = ENTITY.register("coffee_bean",
//            () -> EntityType.Builder.of(CoffeeBean::new, MobCategory.MISC).sized(0.5F, 0.4F).build("coffee_bean"));
//    public static final RegistryObject<EntityType<Garlic>> GARLIC = ENTITY.register("garlic",
//            () -> EntityType.Builder.of(Garlic::new, MobCategory.MISC).sized(0.5F, 0.4F).build("garlic"));
//    public static final RegistryObject<EntityType<UmbrellaLeaf>> UMBRELLA_LEAF = ENTITY.register("umbrella_leaf",
//            () -> EntityType.Builder.of(UmbrellaLeaf::new, MobCategory.MISC).sized(0.75F, 0.9F).build("umbrella_leaf"));
//    public static final RegistryObject<EntityType<Marigold>> MARIGOLD = ENTITY.register("marigold",
//            () -> EntityType.Builder.of(Marigold::new, MobCategory.MISC).sized(0.75F, 0.9F).build("marigold"));
    public static final RegistryObject<EntityType<MelonPult>> MELON_PULT = ENTITY.register("melon_pult",
            () -> EntityType.Builder.of(MelonPult::new, MobCategory.MISC).sized(0.6F, 0.75F).build("melon_pult"));

    public static final RegistryObject<EntityType<GatlingPea>> GATLING_PEA = ENTITY.register("gatling_pea",
            () -> EntityType.Builder.of(GatlingPea::new, MobCategory.MISC).sized(0.75F, 1.2F).build("gatling_pea"));
    public static final RegistryObject<EntityType<TwinSunflower>> TWIN_SUNFLOWER = ENTITY.register("twin_sunflower",
            () -> EntityType.Builder.of(TwinSunflower::new, MobCategory.MISC).sized(0.75F, 0.9F).build("twin_sunflower"));
//    public static final RegistryObject<EntityType<GloomShroom>> GLOOM_SHROOM = ENTITY.register("gloom_shroom",
//            () -> EntityType.Builder.of(GloomShroom::new, MobCategory.MISC).sized(0.75F, 0.6F).build("gloom_shroom"));
    public static final RegistryObject<EntityType<Cattail>> CATTAIL = ENTITY.register("cattail",
            () -> EntityType.Builder.of(Cattail::new, MobCategory.MISC).sized(0.75F, 0.6F).build("cattail"));
    public static final RegistryObject<EntityType<WinterMelon>> WINTER_MELON = ENTITY.register("winter_melon",
            () -> EntityType.Builder.of(WinterMelon::new, MobCategory.MISC).sized(0.6F, 0.75F).build("winter_melon"));
//    public static final RegistryObject<EntityType<GoldMagnet>> GOLD_MAGNET = ENTITY.register("gold_magnet",
//            () -> EntityType.Builder.of(GoldMagnet::new, MobCategory.MISC).sized(0.75F, 0.9F).build("gold_magnet"));
//    public static final RegistryObject<EntityType<Spikerock>> SPIKEROCK = ENTITY.register("spikerock",
//            () -> EntityType.Builder.of(Spikerock::new, MobCategory.MISC).sized(0.9F, 0.2F).build("spikerock"));
//    public static final RegistryObject<EntityType<CobCannon>> COB_CANNON = ENTITY.register("cob_cannon",
//            () -> EntityType.Builder.of(CobCannon::new, MobCategory.MISC).sized(1.5F, 1.5F).build("cob_cannon"));

    public static final RegistryObject<EntityType<ExplodeONut>> EXPLODE_O_NUT = ENTITY.register("explode_o_nut",
            () -> EntityType.Builder.of(ExplodeONut::new, MobCategory.MISC).sized(0.75F, 0.9F).build("explode_o_nut"));

    public static final RegistryObject<EntityType<FirePea>> FIRE_PEA = ENTITY.register("firepea",
            () -> EntityType.Builder.of(FirePea::new, MobCategory.MISC).sized(0.75F, 0.9F).build("firepea"));
    public static final RegistryObject<EntityType<ElectroPea>> ELECTRO_PEA = ENTITY.register("electro_pea",
            () -> EntityType.Builder.of(ElectroPea::new, MobCategory.MISC).sized(0.75F, 0.9F).build("electro_pea"));


    public static final RegistryObject<EntityType<ScatterTail>> SCATTER_TAIL = ENTITY.register("scatter_tail",
            () -> EntityType.Builder.of(ScatterTail::new, MobCategory.MISC).sized(0.75F, 0.6F).build("scatter_tail"));


    public static final RegistryObject<EntityType<Curendula>> CURENDULA = ENTITY.register("curendula",
            () -> EntityType.Builder.of(Curendula::new, MobCategory.MISC).sized(0.75F, 1.1F).build("curendula"));

    public static final RegistryObject<EntityType<FrostPea>> FROST_PEA = ENTITY.register("frost_pea",
            () -> EntityType.Builder.of(FrostPea::new, MobCategory.MISC).sized(0.75F, 0.9F).build("frost_pea"));

    public static final RegistryObject<EntityType<Ampliflower>> AMPLIFLOWER = ENTITY.register("ampliflower",
            () -> EntityType.Builder.of(Ampliflower::new, MobCategory.MISC).sized(0.75F, 1.1F).build("ampliflower"));

    public static final RegistryObject<EntityType<SolarPea>> SOLAR_PEA = ENTITY.register("solar_pea",
            () -> EntityType.Builder.of(SolarPea::new, MobCategory.MISC).sized(0.75F, 0.9F).build("solar_pea"));

    public static final RegistryObject<EntityType<Snapdragon>> SNAPDRAGON = ENTITY.register("snapdragon",
            () -> EntityType.Builder.of(Snapdragon::new, MobCategory.MISC).sized(0.9F, 1.65F).build("snapdragon"));



    // Zombies
    public static final RegistryObject<EntityType<Browncoat>> BROWN_COAT = ENTITY.register("brown_coat",
            () -> EntityType.Builder.of(Browncoat::new, MobCategory.MISC).sized(0.6F, 1.8F).build("brown_coat"));

//    public static final RegistryObject<EntityType<Imp>> IMP = ENTITY.register("imp",
//            () -> EntityType.Builder.of(Imp::new, MobCategory.MISC).sized(0.5F, 0.8F).build("imp"));

//    public static final RegistryObject<EntityType<Gargantuar>> GARGANTUAR = ENTITY.register("gargantuar",
//            () -> EntityType.Builder.of(Gargantuar::new, MobCategory.MISC).sized(2F, 3F).build("gargantuar"));


    public static void register(IEventBus eventBus) {
        ENTITY.register(eventBus);
    }
}

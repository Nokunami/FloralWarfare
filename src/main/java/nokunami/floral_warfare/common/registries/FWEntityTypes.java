package nokunami.floral_warfare.common.registries;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.entity.FWItemEntity;
import nokunami.floral_warfare.common.entity.misc.AoeEntity;
import nokunami.floral_warfare.common.entity.misc.CameraShake;
import nokunami.floral_warfare.common.entity.misc.ElectricChainEntity;
import nokunami.floral_warfare.common.entity.plants.Marigold;
import nokunami.floral_warfare.common.entity.plants.basic.AbstractPeashooter;
import nokunami.floral_warfare.common.entity.plants.basic.ail.FumeShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.GloomShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.PuffShroom;
import nokunami.floral_warfare.common.entity.plants.basic.ail.ScaredyShroom;
import nokunami.floral_warfare.common.entity.plants.basic.appease.*;
import nokunami.floral_warfare.common.entity.plants.basic.arma.CabbagePult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.KernelPult;
import nokunami.floral_warfare.common.entity.plants.basic.arma.MelonPult;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.CherryBomb;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.ExplodeONut;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.Moonflower;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;
import nokunami.floral_warfare.common.entity.plants.basic.contain.LilyPad;
import nokunami.floral_warfare.common.entity.plants.basic.enforce.Chomper;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.*;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import nokunami.floral_warfare.common.entity.plants.basic.fila.LightningReed;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.Snapdragon;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.*;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cactus;
import nokunami.floral_warfare.common.entity.plants.basic.spear.Cattail;
import nokunami.floral_warfare.common.entity.plants.basic.winter.*;
import nokunami.floral_warfare.common.entity.plants.evolvedPlants.WarfareSunflower;
import nokunami.floral_warfare.common.entity.plants.special.ScatterTail;
import nokunami.floral_warfare.common.entity.plants.sprout.*;
import nokunami.floral_warfare.common.entity.projectile.BombkinProjectile;
import nokunami.floral_warfare.common.entity.projectile.BombkinSeedProjectile;
import nokunami.floral_warfare.common.entity.projectile.TestProjectile;
import nokunami.floral_warfare.common.entity.projectile.WaterDroplet;
import nokunami.floral_warfare.common.entity.projectile.lobbed.CabbageProjectile;
import nokunami.floral_warfare.common.entity.projectile.lobbed.KernelProjectile;
import nokunami.floral_warfare.common.entity.projectile.lobbed.MelonProjectile;
import nokunami.floral_warfare.common.entity.projectile.special.SolarPeaProjectile;
import nokunami.floral_warfare.common.entity.projectile.straight.*;
import nokunami.floral_warfare.common.entity.projectile.sunBomb.IcySunBombProjectile;
import nokunami.floral_warfare.common.entity.projectile.sunBomb.SunBombProjectile;
import nokunami.floral_warfare.common.entity.projectile.sunBomb.ZappySunBombProjectile;
import nokunami.floral_warfare.common.entity.sunOrb.PlantHealingSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.PlantSunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.SunOrb;
import nokunami.floral_warfare.common.entity.sunOrb.VioletSunOrb;
import nokunami.floral_warfare.common.entity.zombies.entity.basic.Browncoat;
import nokunami.floral_warfare.common.entity.zombies.entity.basic.BrowncoatPeashooter;
import nokunami.floral_warfare.common.entity.zombies.entity.lightweight.Imp;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, FWID);

    public static class Misc {
        public static final DeferredRegister<EntityType<?>> MISC_ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, FWID);

        public static final DeferredHolder<EntityType<?>, EntityType<CameraShake>> CAMERA_SHAKE = MISC_ENTITIES.register("camera_shake",
                () -> EntityType.Builder.of(CameraShake::new, MobCategory.MISC)
                        .fireImmune()
                        .noSummon()
                        .sized(1F, 1F)
                        .updateInterval(Integer.MAX_VALUE)
                        .build("camera_shake"));

        public static final DeferredHolder<EntityType<?>, EntityType<AoeEntity>> AOE = MISC_ENTITIES.register("aoe",
                () -> EntityType.Builder.of(AoeEntity::new, MobCategory.MISC)
                        .fireImmune()
                        .noSummon()
                        .sized(1F, 1F)
                        .updateInterval(20)
                        .build("aoe"));

        public static final DeferredHolder<EntityType<?>, EntityType<SunOrb>> SUN_ORB = MISC_ENTITIES.register("sun",
                () -> EntityType.Builder.of(SunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("sun"));
        public static final DeferredHolder<EntityType<?>, EntityType<PlantSunOrb>> PLANT_SUN_ORB = MISC_ENTITIES.register("plant_sun",
                () -> EntityType.Builder.of(PlantSunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("plant_sun"));

        public static final DeferredHolder<EntityType<?>, EntityType<PlantHealingSunOrb>> PLANT_HEALING_SUN_ORB = MISC_ENTITIES.register("plant_healing_sun",
                () -> EntityType.Builder.of(PlantHealingSunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("plant_healing_sun"));

        public static final DeferredHolder<EntityType<?>, EntityType<VioletSunOrb>> VIOLET_SUN_ORB = MISC_ENTITIES.register("violet_sun",
                () -> EntityType.Builder.of(VioletSunOrb::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(6).updateInterval(20).build("violet_sun"));

        public static final DeferredHolder<EntityType<?>, EntityType<WaterDroplet>> WATER_DROPLET = MISC_ENTITIES.register("water_droplet",
                () -> EntityType.Builder.of(WaterDroplet::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(6)
                        .updateInterval(20)
                        .build("water_droplet"));

        public static final DeferredHolder<EntityType<?>, EntityType<TestProjectile>> TESTP = MISC_ENTITIES.register("test_projectile",
                () -> EntityType.Builder.of(TestProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(6)
                        .updateInterval(20)
                        .build("test_projectile"));

        public static final DeferredHolder<EntityType<?>, EntityType<FWItemEntity>> FW_ITEM = MISC_ENTITIES.register("fw_item",
                () -> EntityType.Builder.<FWItemEntity>of(FWItemEntity::new, MobCategory.MISC).sized(0.25F, 0.25F)
                        .clientTrackingRange(6)
                        .updateInterval(20)
                        .build("fw_item"));

        public static final DeferredHolder<EntityType<?>, EntityType<ElectricChainEntity>> ELECTRIC_CHAIN = MISC_ENTITIES.register("electric_chain",
                () -> EntityType.Builder.<ElectricChainEntity>of(ElectricChainEntity::new, MobCategory.MISC)
                        .sized(0.2F, 0.2F)
                        .updateInterval(10)
                        .build("electric_chain"));
    }

    public static class Projectiles {
        public static final DeferredRegister<EntityType<?>> PROJECTILES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, FWID);

        public static final DeferredHolder<EntityType<?>, EntityType<PeaProjectile>> PEA = PROJECTILES.register("pea",
                () -> EntityType.Builder.of(PeaProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<FrozenPeaProjectile>> FROZEN_PEA = PROJECTILES.register("frozen_pea",
                () -> EntityType.Builder.of(FrozenPeaProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("frozen_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<FlamedPeaProjectile>> FLAMED_PEA = PROJECTILES.register("flamed_pea",
                () -> EntityType.Builder.of(FlamedPeaProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("flamed_pea"));

        public static final DeferredHolder<EntityType<?>, EntityType<SporeProjectile>> SPORE = PROJECTILES.register("spore",
                () -> EntityType.Builder.of(SporeProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("spore"));
        public static final DeferredHolder<EntityType<?>, EntityType<ElectricPeaProjectile>> ELECTRIC_PEA_PROJECTILE = PROJECTILES.register("electric_pea_projectile",
                () -> EntityType.Builder.of(ElectricPeaProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("electro_pea_projectile"));
        public static final DeferredHolder<EntityType<?>, EntityType<NeedleProjectile>> NEEDLE = PROJECTILES.register("needle",
                () -> EntityType.Builder.of(NeedleProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("needle"));
        public static final DeferredHolder<EntityType<?>, EntityType<SolarPeaProjectile>> SOLAR_PEA_PROJECTILE = PROJECTILES.register("solar_pea_projectile",
                () -> EntityType.Builder.of(SolarPeaProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("solar_pea_projectile"));

        public static final DeferredHolder<EntityType<?>, EntityType<CabbageProjectile>> CABBAGE_PROJECTILE = PROJECTILES.register("cabbage_projectile",
                () -> EntityType.Builder.of(CabbageProjectile::new, MobCategory.MISC)
                        .sized(0.4F, 0.4F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("cabbage_projectile"));
        public static final DeferredHolder<EntityType<?>, EntityType<KernelProjectile>> KERNEL_PROJECTILE = PROJECTILES.register("kernel_projectile",
                () -> EntityType.Builder.of(KernelProjectile::new, MobCategory.MISC)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("kernel_projectile"));
        public static final DeferredHolder<EntityType<?>, EntityType<MelonProjectile>> MELON_PROJECTILE = PROJECTILES.register("melon_projectile",
                () -> EntityType.Builder.of(MelonProjectile::new, MobCategory.MISC)
                        .sized(0.45F, 0.45F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("melon_projectile"));

        public static final DeferredHolder<EntityType<?>, EntityType<BombkinProjectile>> BOMBKIN = PROJECTILES.register("bombkin",
                () -> EntityType.Builder.of(BombkinProjectile::new, MobCategory.MISC)
                        .sized(0.5F, 0.5F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("bombkin"));
        public static final DeferredHolder<EntityType<?>, EntityType<BombkinSeedProjectile>> BOMBKIN_SEED = PROJECTILES.register("bombkin_seed",
                () -> EntityType.Builder.of(BombkinSeedProjectile::new, MobCategory.MISC)
                        .sized(0.25F, 0.25F)
                        .clientTrackingRange(4)
                        .updateInterval(20)
                        .build("bombkin_seed"));

        public static final DeferredHolder<EntityType<?>, EntityType<SunBombProjectile>> SUN_BOMB = PROJECTILES.register("sun_bomb",
                () -> EntityType.Builder.of(SunBombProjectile::new, MobCategory.MISC)
                        .sized(0.25F, 0.25F)
                        .clientTrackingRange(4)
                        .updateInterval(10)
                        .build("sun_bomb"));
        public static final DeferredHolder<EntityType<?>, EntityType<IcySunBombProjectile>> ICY_SUN_BOMB = PROJECTILES.register("icy_sun_bomb",
                () -> EntityType.Builder.of(IcySunBombProjectile::new, MobCategory.MISC)
                        .sized(0.25F, 0.25F)
                        .clientTrackingRange(4)
                        .updateInterval(10)
                        .build("icy_sun_bomb"));
        public static final DeferredHolder<EntityType<?>, EntityType<ZappySunBombProjectile>> ZAPPY_SUN_BOMB = PROJECTILES.register("zappy_sun_bomb",
                () -> EntityType.Builder.of(ZappySunBombProjectile::new, MobCategory.MISC)
                        .sized(0.25F, 0.25F)
                        .clientTrackingRange(4)
                        .updateInterval(10)
                        .build("zappy_sun_bomb"));
    }

    public static class Plants {
        public static final DeferredRegister<EntityType<?>> PLANTS = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, FWID);
//        public static final MobCategory PLANT = MobCategory.create("PLANT", "plant", -1, true, true, 128);
        public static final MobCategory PLANT = MobCategory.valueOf("PLANT");

        public static final DeferredHolder<EntityType<?>, EntityType<Sprout>> SPROUT = PLANTS.register("sprout",
                () -> EntityType.Builder.of(Sprout::new, PLANT).sized(0.3F, 0.5F).build("sprout"));
        public static final DeferredHolder<EntityType<?>, EntityType<PeaSprout>> PEA_SPROUT = PLANTS.register("pea_sprout",
                () -> EntityType.Builder.of(PeaSprout::new, PLANT).sized(0.3F, 0.5F).build("pea_sprout"));
        public static final DeferredHolder<EntityType<?>, EntityType<SunSprout>> SUN_SPROUT = PLANTS.register("sun_sprout",
                () -> EntityType.Builder.of(SunSprout::new, PLANT).sized(0.3F, 0.5F).build("sun_sprout"));
        public static final DeferredHolder<EntityType<?>, EntityType<LatentSprout>> LATENT_SPROUT = PLANTS.register("latent_sprout",
                () -> EntityType.Builder.of(LatentSprout::new, PLANT).sized(0.3F, 0.5F).build("latent_sprout"));
        public static final DeferredHolder<EntityType<?>, EntityType<ShroomSprout>> SHROOM_SPROUT = PLANTS.register("shroom_sprout",
                () -> EntityType.Builder.of(ShroomSprout::new, PLANT).sized(0.3F, 0.5F).build("shroom_sprout"));

        public static final DeferredHolder<EntityType<?>, EntityType<Peashooter>> PEASHOOTER = PLANTS.register("peashooter",
                () -> EntityType.Builder.of(Peashooter::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("peashooter"));
        public static final DeferredHolder<EntityType<?>, EntityType<Sunflower>> SUNFLOWER = PLANTS.register("sunflower",
                () -> EntityType.Builder.of(Sunflower::new, PLANT)
                        .sized(0.75F, 1.05F)
                        .clientTrackingRange(10)
                        .build("sunflower"));
        public static final DeferredHolder<EntityType<?>, EntityType<CherryBomb>> CHERRY_BOMB = PLANTS.register("cherry_bomb",
                () -> EntityType.Builder.of(CherryBomb::new, PLANT)
                        .sized(0.75F, 0.9F)
                        .clientTrackingRange(10)
                        .build("cherry_bomb"));
        public static final DeferredHolder<EntityType<?>, EntityType<WallNut>> WALL_NUT = PLANTS.register("wall_nut",
                () -> EntityType.Builder.of(WallNut::new, PLANT)
                        .sized(0.75F, 1)
                        .clientTrackingRange(8)
                        .build("wall_nut"));
        public static final DeferredHolder<EntityType<?>, EntityType<PotatoMine>> POTATO_MINE = PLANTS.register("potato_mine",
                () -> EntityType.Builder.of(PotatoMine::new, PLANT)
                        .sized(0.75F, 0.9F)
                        .clientTrackingRange(8)
                        .build("potato_mine"));
        public static final DeferredHolder<EntityType<?>, EntityType<SnowPea>> SNOW_PEA = PLANTS.register("snow_pea",
                () -> EntityType.Builder.of(SnowPea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("snow_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<Chomper>> CHOMPER = PLANTS.register("chomper",
                () -> EntityType.Builder.of(Chomper::new, PLANT)
                        .sized(1, 1.5F)
                        .clientTrackingRange(10)
                        .build("chomper"));
        public static final DeferredHolder<EntityType<?>, EntityType<Repeater>> REPEATER = PLANTS.register("repeater",
                () -> EntityType.Builder.of(Repeater::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("repeater"));

        public static final DeferredHolder<EntityType<?>, EntityType<PuffShroom>> PUFF_SHROOM = PLANTS.register("puff_shroom",
                () -> EntityType.Builder.of(PuffShroom::new, PLANT)
                        .sized(0.5F, 0.55F)
                        .clientTrackingRange(10)
                        .build("puff_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<SunShroom>> SUN_SHROOM = PLANTS.register("sun_shroom",
                () -> EntityType.Builder.of(SunShroom::new, PLANT)
                        .sized(0.75F, 0.9F)
                        .clientTrackingRange(10)
                        .build("sun_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<FumeShroom>> FUME_SHROOM = PLANTS.register("fume_shroom",
                () -> EntityType.Builder.of(FumeShroom::new, PLANT)
                        .sized(0.85F, 0.9F)
                        .clientTrackingRange(10)
                        .build("fume_shroom"));
//        public static final DeferredHolder<EntityType<?>, EntityType<GraveBuster>> GRAVE_BUTSTER = PLANTS.register("grave_buster",
//                () -> EntityType.Builder.of(GraveBuster::new, PLANT)
//                        .sized(0.75F, 0.8F)
//                        .clientTrackingRange(10)
//                        .build("grave_buster"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<HypnoShroom>> HYPNO_SHROOM = ENTITY.register("hypno_shroom",
    //            () -> EntityType.Builder.of(HypnoShroom::new, PLANT).sized(0.75F, 0.6F).build("hypno_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<ScaredyShroom>> SCAREDY_SHROOM = PLANTS.register("scaredy_shroom",
                () -> EntityType.Builder.of(ScaredyShroom::new, PLANT)
                        .sized(0.625F, 1.2F)
                        .clientTrackingRange(10)
                        .build("scaredy_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<IceShroom>> ICE_SHROOM = PLANTS.register("ice_shroom",
                () -> EntityType.Builder.of(IceShroom::new, PLANT)
                        .sized(0.75F, 0.75F)
                        .clientTrackingRange(10)
                        .build("ice_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<DoomShroom>> DOOM_SHROOM = PLANTS.register("doom_shroom",
                () -> EntityType.Builder.of(DoomShroom::new, PLANT)
                        .sized(0.8F, 1F)
                        .clientTrackingRange(10)
                        .build("doom_shroom"));

        public static final DeferredHolder<EntityType<?>, EntityType<LilyPad>> LILY_PAD = PLANTS.register("lily_pad",
                () -> EntityType.Builder.of(LilyPad::new, PLANT)
                        .sized(0.9F, 0.1F)
                        .clientTrackingRange(10)
                        .build("lily_pad"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<Squash>> SQUASH = ENTITY.register("squash",
    //            () -> EntityType.Builder.of(Squash::new, PLANT).sized(0.8F, 1.0F).build("squash"));
        public static final DeferredHolder<EntityType<?>, EntityType<Threepeater>> THREEPEATER = PLANTS.register("threepeater",
                () -> EntityType.Builder.of(Threepeater::new, PLANT)
                        .sized(0.75F, 0.9F)
                        .clientTrackingRange(10)
                        .build("threepeater"));
        public static final DeferredHolder<EntityType<?>, EntityType<ThreepeaterHead>> THREEPEATER_HEAD = PLANTS.register("threepeater_head",
                () -> EntityType.Builder.of(ThreepeaterHead::new, PLANT)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(10)
                        .build("threepeater_head"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<TangleKelp>> TANGLE_KELP = ENTITY.register("tangle_kelp",
    //            () -> EntityType.Builder.of(TangleKelp::new, PLANT).sized(0.75F, 0.4F).build("tangle_kelp"));
    //    public static final DeferredHolder<EntityType<?>, EntityType<Jalapeno>> JALAPENO = ENTITY.register("jalapeno",
    //            () -> EntityType.Builder.of(Jalapeno::new, PLANT).sized(0.75F, 0.9F).build("jalapeno"));
//        public static final DeferredHolder<EntityType<?>, EntityType<Torchwood>> TORCHWOOD = PLANTS.register("torchwood",
//                () -> EntityType.Builder.of(Torchwood::new, PLANT).sized(0.75F, 0.9F).build("torchwood"));
        public static final DeferredHolder<EntityType<?>, EntityType<TallNut>> TALL_NUT = PLANTS.register("tall_nut",
                () -> EntityType.Builder.of(TallNut::new, PLANT)
                        .sized(0.75F, 1.5F)
                        .clientTrackingRange(10)
                        .build("tall_nut"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<Spikeweed>> SPIKEWEED = ENTITY.register("spikeweed",
        //            () -> EntityType.Builder.of(Spikeweed::new, PLANT).sized(0.9F, 0.2F).build("spikeweed"));

        //    public static final DeferredHolder<EntityType<?>, EntityType<SeaShroom>> SEA_SHROOM = ENTITY.register("sea_shroom",
    //            () -> EntityType.Builder.of(SeaShroom::new, PLANT).sized(0.5F, 0.4F).build("sea_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<Plantern>> PLANTERN = PLANTS.register("plantern",
                () -> EntityType.Builder.of(Plantern::new, PLANT)
                        .sized(0.5F, 1F)
                        .clientTrackingRange(10)
                        .build("plantern"));
        public static final DeferredHolder<EntityType<?>, EntityType<Cactus>> CACTUS = PLANTS.register("cactus",
                () -> EntityType.Builder.of(Cactus::new, PLANT)
                        .sized(0.5F, 1.2F)
                        .clientTrackingRange(10)
                        .build("cactus"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<Blover>> BLOVER = ENTITY.register("blover",
    //            () -> EntityType.Builder.of(Blover::new, PLANT).sized(0.75F, 0.9F).build("blover"));
        public static final DeferredHolder<EntityType<?>, EntityType<SplitPea>> SPLIT_PEA = PLANTS.register("split_pea",
                () -> EntityType.Builder.of(SplitPea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("split_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<SplitPeaHead>> SPLIT_PEA_HEAD = PLANTS.register("split_pea_head",
                () -> EntityType.Builder.of(SplitPeaHead::new, PLANT)
                        .sized(0.3F, 0.3F)
                        .clientTrackingRange(10)
                        .build("split_pea_head"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<Starfruit>> STARFRUIT = ENTITY.register("starfruit",
    //            () -> EntityType.Builder.of(Starfruit::new, PLANT).sized(0.75F, 0.3F).build("starfruit"));
        public static final DeferredHolder<EntityType<?>, EntityType<Pumpkin>> PUMPKIN = PLANTS.register("pumpkin",
                () -> EntityType.Builder.of(Pumpkin::new, PLANT)
                        .sized(1.125F, 0.75F)
                        .clientTrackingRange(10)
                        .build("pumpkin"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<MagnetShroom>> MAGNET_SHROOM = ENTITY.register("magnet_shroom",
//            () -> EntityType.Builder.of(MagnetShroom::new, PLANT).sized(0.75F, 0.9F).build("magnet_shroom"));

        public static final DeferredHolder<EntityType<?>, EntityType<CabbagePult>> CABBAGE_PULT = PLANTS.register("cabbage_pult",
                () -> EntityType.Builder.of(CabbagePult::new, PLANT)
                        .sized(0.5F, 0.8F)
                        .clientTrackingRange(10)
                        .build("cabbage_pult"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<FlowerPot>> FLOWER_POT = ENTITY.register("flower_pot",
    //            () -> EntityType.Builder.of(FlowerPot::new, PLANT).sized(0.8F, 0.5F).build("flower_pot"));
        public static final DeferredHolder<EntityType<?>, EntityType<KernelPult>> KERNEL_PULT = PLANTS.register("kernel_pult",
                () -> EntityType.Builder.of(KernelPult::new, PLANT)
                        .sized(0.5F, 0.8F)
                        .clientTrackingRange(10)
                        .build("kernel_pult"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<CoffeeBean>> COFFEE_BEAN = ENTITY.register("coffee_bean",
    //            () -> EntityType.Builder.of(CoffeeBean::new, PLANT).sized(0.5F, 0.4F).build("coffee_bean"));
    //    public static final DeferredHolder<EntityType<?>, EntityType<Garlic>> GARLIC = ENTITY.register("garlic",
    //            () -> EntityType.Builder.of(Garlic::new, PLANT).sized(0.5F, 0.4F).build("garlic"));
    //    public static final DeferredHolder<EntityType<?>, EntityType<UmbrellaLeaf>> UMBRELLA_LEAF = ENTITY.register("umbrella_leaf",
    //            () -> EntityType.Builder.of(UmbrellaLeaf::new, PLANT).sized(0.75F, 0.9F).build("umbrella_leaf"));
        public static final DeferredHolder<EntityType<?>, EntityType<Marigold>> MARIGOLD = ENTITY.register("marigold",
                () -> EntityType.Builder.of(Marigold::new, PLANT)
                        .sized(0.75F, 0.9F)
                        .clientTrackingRange(10)
                        .build("marigold"));
        public static final DeferredHolder<EntityType<?>, EntityType<MelonPult>> MELON_PULT = PLANTS.register("melon_pult",
                () -> EntityType.Builder.of(MelonPult::new, PLANT)
                        .sized(0.6F, 0.75F)
                        .clientTrackingRange(10)
                        .build("melon_pult"));

        public static final DeferredHolder<EntityType<?>, EntityType<GatlingPea>> GATLING_PEA = PLANTS.register("gatling_pea",
                () -> EntityType.Builder.of(GatlingPea::new, PLANT)
//                        .sized(0.75F, 1.2F)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("gatling_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<TwinSunflower>> TWIN_SUNFLOWER = PLANTS.register("twin_sunflower",
                () -> EntityType.Builder.of(TwinSunflower::new, PLANT)
                        .sized(0.8F, 1.25F)
                        .clientTrackingRange(10)
                        .build("twin_sunflower"));
        public static final DeferredHolder<EntityType<?>, EntityType<GloomShroom>> GLOOM_SHROOM = PLANTS.register("gloom_shroom",
                () -> EntityType.Builder.of(GloomShroom::new, PLANT)
                        .sized(0.75F, 0.6F)
                        .clientTrackingRange(10)
                        .build("gloom_shroom"));
        public static final DeferredHolder<EntityType<?>, EntityType<Cattail>> CATTAIL = PLANTS.register("cattail",
                () -> EntityType.Builder.of(Cattail::new, PLANT)
                        .sized(0.6F, 0.75F)
                        .clientTrackingRange(10)
                        .build("cattail"));
        public static final DeferredHolder<EntityType<?>, EntityType<WinterMelon>> WINTER_MELON = PLANTS.register("winter_melon",
                () -> EntityType.Builder.of(WinterMelon::new, PLANT)
                        .sized(0.6F, 0.75F)
                        .clientTrackingRange(10)
                        .build("winter_melon"));
        //    public static final DeferredHolder<EntityType<?>, EntityType<GoldMagnet>> GOLD_MAGNET = ENTITY.register("gold_magnet",
//            () -> EntityType.Builder.of(GoldMagnet::new, PLANT).sized(0.75F, 0.9F).build("gold_magnet"));
//    public static final DeferredHolder<EntityType<?>, EntityType<Spikerock>> SPIKEROCK = ENTITY.register("spikerock",
//            () -> EntityType.Builder.of(Spikerock::new, PLANT).sized(0.9F, 0.2F).build("spikerock"));
//    public static final DeferredHolder<EntityType<?>, EntityType<CobCannon>> COB_CANNON = ENTITY.register("cob_cannon",
//            () -> EntityType.Builder.of(CobCannon::new, PLANT).sized(1.5F, 1.5F).build("cob_cannon"));

        public static final DeferredHolder<EntityType<?>, EntityType<ExplodeONut>> EXPLODE_O_NUT = PLANTS.register("explode_o_nut",
                () -> EntityType.Builder.of(ExplodeONut::new, PLANT)
                        .sized(0.75F, 1)
                        .clientTrackingRange(8)
                        .build("explode_o_nut"));

        public static final DeferredHolder<EntityType<?>, EntityType<FirePea>> FIRE_PEA = PLANTS.register("fire_pea",
                () -> EntityType.Builder.of(FirePea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("fire_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<ElectroPea>> ELECTRO_PEA = PLANTS.register("electro_pea",
                () -> EntityType.Builder.of(ElectroPea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("electro_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<ScatterTail>> SCATTER_TAIL = PLANTS.register("scatter_tail",
                () -> EntityType.Builder.of(ScatterTail::new, PLANT)
                        .sized(0.6F, 0.75F)
                        .clientTrackingRange(10)
                        .build("scatter_tail"));
        public static final DeferredHolder<EntityType<?>, EntityType<Curendula>> CURENDULA = PLANTS.register("curendula",
                () -> EntityType.Builder.of(Curendula::new, PLANT)
                        .sized(0.75F, 1.1F)
                        .clientTrackingRange(10)
                        .build("curendula"));
        public static final DeferredHolder<EntityType<?>, EntityType<FrostPea>> FROST_PEA = PLANTS.register("frost_pea",
                () -> EntityType.Builder.of(FrostPea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("frost_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<Ampliflower>> AMPLIFLOWER = PLANTS.register("ampliflower",
                () -> EntityType.Builder.of(Ampliflower::new, PLANT)
                        .sized(0.75F, 1.1F)
                        .clientTrackingRange(10)
                        .build("ampliflower"));
        public static final DeferredHolder<EntityType<?>, EntityType<SolarPea>> SOLAR_PEA = PLANTS.register("solar_pea",
                () -> EntityType.Builder.of(SolarPea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("solar_pea"));
        public static final DeferredHolder<EntityType<?>, EntityType<Snapdragon>> SNAPDRAGON = PLANTS.register("snapdragon",
                () -> EntityType.Builder.of(Snapdragon::new, PLANT)
                        .sized(0.85F, 1.45F)
                        .clientTrackingRange(10)
                        .build("snapdragon"));
        public static final DeferredHolder<EntityType<?>, EntityType<GhostPepper>> GHOST_PEPPER = PLANTS.register("ghost_pepper",
                () -> EntityType.Builder.of(GhostPepper::new, PLANT)
                        .sized(0.55F, 1.25F)
                        .clientTrackingRange(10)
                        .build("ghost_pepper"));

        public static final DeferredHolder<EntityType<?>, EntityType<ShadowPea>> SHADOW_PEA = PLANTS.register("shadow_pea",
                () -> EntityType.Builder.of(ShadowPea::new, PLANT)
                        .sized(AbstractPeashooter.bbWidth, AbstractPeashooter.bbHeight)
                        .clientTrackingRange(10)
                        .build("shadow_pea"));

        public static final DeferredHolder<EntityType<?>, EntityType<LightningReed>> LIGHTNING_REED = PLANTS.register("lightning_reed",
                () -> EntityType.Builder.of(LightningReed::new, PLANT)
                        .sized(0.375F, 1)
                        .clientTrackingRange(10)
                        .build("lightning_reed"));

        public static final DeferredHolder<EntityType<?>, EntityType<ColdSnapdragon>> COLD_SNAPDRAGON = PLANTS.register("cold_snapdragon",
                () -> EntityType.Builder.of(ColdSnapdragon::new, PLANT)
                        .sized(0.85F, 1.45F)
                        .clientTrackingRange(10)
                        .build("cold_snapdragon"));

        public static final DeferredHolder<EntityType<?>, EntityType<Moonflower>> MOONFLOWER = PLANTS.register("moonflower",
                () -> EntityType.Builder.of(Moonflower::new, PLANT)
                        .sized(0.75F, 1.1875F)
                        .clientTrackingRange(10)
                        .build("moonflower"));

        public static final DeferredHolder<EntityType<?>, EntityType<WarfareSunflower>> WARFARE_SUNFLOWER = PLANTS.register("warfare_sunflower",
                () -> EntityType.Builder.of(WarfareSunflower::new, PLANT)
                        .sized(0.625F, 1.5F)
                        .clientTrackingRange(10)
                        .build("warfare_sunflower"));
    }

    public static class Zombies {
        public static final DeferredRegister<EntityType<?>> ZOMBIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, FWID);

        public static final DeferredHolder<EntityType<?>, EntityType<Browncoat>> BROWN_COAT = ZOMBIES.register("brown_coat",
                () -> EntityType.Builder.of(Browncoat::new, MobCategory.MISC).sized(0.6F, 1.8F).clientTrackingRange(8).build("brown_coat"));

        public static final DeferredHolder<EntityType<?>, EntityType<Imp>> IMP = ENTITY.register("imp",
                () -> EntityType.Builder.of(Imp::new, MobCategory.MISC).sized(0.5F, 0.95F).clientTrackingRange(8).build("imp"));

        //    public static final DeferredHolder<EntityType<?>, EntityType<Gargantuar>> GARGANTUAR = ENTITY.register("gargantuar",
//            () -> EntityType.Builder.of(Gargantuar::new, MobCategory.MISC).sized(2F, 3F).build("gargantuar"));

        public static final DeferredHolder<EntityType<?>, EntityType<BrowncoatPeashooter>> BROWN_COAT_PEASHOOTER = ZOMBIES.register("brown_coat_peashooter",
                () -> EntityType.Builder.of(BrowncoatPeashooter::new, MobCategory.MISC).sized(0.6F, 1.8F).clientTrackingRange(8).build("brown_coat_peashooter"));
    }

    public static void register(IEventBus eventBus) {
        ENTITY.register(eventBus);
        Misc.MISC_ENTITIES.register(eventBus);
        Projectiles.PROJECTILES.register(eventBus);
        Plants.PLANTS.register(eventBus);
        Zombies.ZOMBIES.register(eventBus);
    }
}

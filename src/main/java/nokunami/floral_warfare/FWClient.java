package nokunami.floral_warfare;

import net.minecraft.client.particle.HeartParticle;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.particle.*;
import nokunami.floral_warfare.client.render.SunOrbRenderer;
import nokunami.floral_warfare.client.render.blockEntity.ZenBeaconRenderer;
import nokunami.floral_warfare.client.render.entity.EntityNoModelRenderer;
import nokunami.floral_warfare.client.render.plants.*;
import nokunami.floral_warfare.client.render.plants.ampliflower.AmpliflowerRenderer;
import nokunami.floral_warfare.client.render.plants.cabbagePult.CabbagePultRenderer;
import nokunami.floral_warfare.client.render.plants.cactus.CactusRenderer;
import nokunami.floral_warfare.client.render.plants.curendula.CurendulaRenderer;
import nokunami.floral_warfare.client.render.plants.doomShroom.DoomShroomRenderer;
import nokunami.floral_warfare.client.render.plants.electroPea.ElectroPeaRenderer;
import nokunami.floral_warfare.client.render.plants.explodeONut.ExplodeONutRenderer;
import nokunami.floral_warfare.client.render.plants.firePea.FirePeaRenderer;
import nokunami.floral_warfare.client.render.plants.fumeShroom.FumeShroomRenderer;
import nokunami.floral_warfare.client.render.plants.gatlingPea.GatlingPeaRenderer;
import nokunami.floral_warfare.client.render.plants.ghostPepper.GhostPepperRenderer;
import nokunami.floral_warfare.client.render.plants.iceShroom.IceShroomRenderer;
import nokunami.floral_warfare.client.render.plants.kernelPult.KernelPultRenderer;
import nokunami.floral_warfare.client.render.plants.peashooter.PeashooterRenderer;
import nokunami.floral_warfare.client.render.plants.plantern.PlanternRenderer;
import nokunami.floral_warfare.client.render.plants.potatoMine.PotatoMineRenderer;
import nokunami.floral_warfare.client.render.plants.puffShroom.PuffShroomRenderer;
import nokunami.floral_warfare.client.render.plants.repeater.RepeaterRenderer;
import nokunami.floral_warfare.client.render.plants.shadowPea.ShadowPeaRenderer;
import nokunami.floral_warfare.client.render.plants.snapdragon.SnapdragonRenderer;
import nokunami.floral_warfare.client.render.plants.snowPea.SnowPeaRenderer;
import nokunami.floral_warfare.client.render.plants.solarPea.SolarPeaRenderer;
import nokunami.floral_warfare.client.render.plants.special.ScatterTailRenderer;
import nokunami.floral_warfare.client.render.plants.splitPea.SplitPeaHeadRenderer;
import nokunami.floral_warfare.client.render.plants.splitPea.SplitPeaRenderer;
import nokunami.floral_warfare.client.render.plants.sprout.ShroomSproutRenderer;
import nokunami.floral_warfare.client.render.plants.sprout.SproutRenderer;
import nokunami.floral_warfare.client.render.plants.sunShroom.SunShroomRenderer;
import nokunami.floral_warfare.client.render.plants.sunflower.SunflowerRenderer;
import nokunami.floral_warfare.client.render.plants.threepeater.ThreepeaterHeadRenderer;
import nokunami.floral_warfare.client.render.plants.threepeater.ThreepeaterRenderer;
import nokunami.floral_warfare.client.render.plants.twinSunflower.TwinSunflowerRenderer;
import nokunami.floral_warfare.client.render.plants.walNut.WallNutRenderer;
import nokunami.floral_warfare.client.render.projectile.*;
import nokunami.floral_warfare.client.render.zombies.BrowncoatRenderer;
import nokunami.floral_warfare.client.render.zombies.ImpRenderer;
import nokunami.floral_warfare.common.item.FWItemPredicate;
import nokunami.floral_warfare.common.registries.FWBlockEntities;
import nokunami.floral_warfare.common.registries.FWBlocks;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;
import nokunami.floral_warfare.compat.ryoamicLights.RyoamicLightsPlugin;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.PROXY;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FWClient {

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        FWItemPredicate.init();
        RyoamicLightsPlugin.init();
        PROXY.clientInit();
    }

    @SubscribeEvent
    public static void setupEntityModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        FWModelLayers.plantLayers(event);
        FWModelLayers.zombieLayers(event);
    }

    @SubscribeEvent
    public static void entityRenderers(EntityRenderersEvent.RegisterRenderers event) {

        // [ MISC ]
        event.registerEntityRenderer(FWEntityTypes.Misc.CAMERA_SHAKE.get(), EntityNoModelRenderer::new);
        event.registerBlockEntityRenderer(FWBlockEntities.ZEN_BEACON.get(), ZenBeaconRenderer::new);

        // [ PROJECTILE / PICKABLE ]
        event.registerEntityRenderer(FWEntityTypes.Projectiles.PEA.get(), LegacyPeaProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.SPORE.get(), SporeProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.FUME.get(), FumeProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.SUN_ORB.get(), SunOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB.get(), SunOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), SunOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.CABBAGE_PROJECTILE.get(), CabbageProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.KERNEL_PROJECTILE.get(), KernelProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.MELON_PROJECTILE.get(), MelonProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.POTATO_MINE_EXPLOSION.get(), PotatoMineExplosionRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.ELECTRO_PEA_PROJECTILE.get(), ElectroPeaProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.STINGER.get(), StingerProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.SCATTER_PUMPKIN_BOMB.get(), ScatterPumpkinProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.SCATTER_PUMPKAT_SEED.get(), ScatterPumpkinSeedProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), SolarPeaOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.FW_ITEM.get(), ItemEntityRenderer::new);

        event.registerEntityRenderer(FWEntityTypes.Projectiles.SUN_BOMB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.ICY_SUN_BOMB.get(), ThrownItemRenderer::new);

        // [ SPROUT ]
        event.registerEntityRenderer(FWEntityTypes.Plants.SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.PEA_SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SUN_SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.LATENT_SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SHROOM_SPROUT.get(), ShroomSproutRenderer::new);

        // [ DAY PLANTS ]
        event.registerEntityRenderer(FWEntityTypes.Plants.PEASHOOTER.get(), PeashooterRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SUNFLOWER.get(), SunflowerRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.CHERRY_BOMB.get(), CherryBombRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.WALL_NUT.get(), WallNutRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.POTATO_MINE.get(), PotatoMineRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SNOW_PEA.get(), SnowPeaRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.CHOMPER.get(), ChomperRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.REPEATER.get(), RepeaterRenderer::new);

        // [ NIGHT PLANTS (SHROOMS) ]
        event.registerEntityRenderer(FWEntityTypes.Plants.PUFF_SHROOM.get(), PuffShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SUN_SHROOM.get(), SunShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.FUME_SHROOM.get(), FumeShroomRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.GRAVE_BUTSTER.get(), GraveBusterRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.HYPNO_SHROOM.get(), HypnoShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SCAREDY_SHROOM.get(), ScaredyShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.ICE_SHROOM.get(), IceShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.DOOM_SHROOM.get(), DoomShroomRenderer::new);

        // [ POOL PLANTS ]
        event.registerEntityRenderer(FWEntityTypes.Plants.LILY_PAD.get(), LilyPadRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.SQUASH.get(), SquashRenderer::new);

        event.registerEntityRenderer(FWEntityTypes.Plants.THREEPEATER.get(), ThreepeaterRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.THREEPEATER_HEAD.get(), ThreepeaterHeadRenderer::new);

//        event.registerEntityRenderer(FWEntityTypes.TANGLE_KELP.get(), TangleKelpRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.JALAPENO.get(), JalapenoRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.SPIKEWEED.get(), SpikeweedRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.TORCHWWOOD.get(), TorchwoodRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.TALL_NUT.get(), TallNutRenderer::new);

        // [ FOG PLANTS ]
//        event.registerEntityRenderer(FWEntityTypes.SEA_SHROOM.get(), SeaShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.PLANTERN.get(), PlanternRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.CACTUS.get(), CactusRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.BLOVER.get(), BloverRenderer::new);

        event.registerEntityRenderer(FWEntityTypes.Plants.SPLIT_PEA.get(), SplitPeaRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SPLIT_PEA_HEAD.get(), SplitPeaHeadRenderer::new);

//        event.registerEntityRenderer(FWEntityTypes.STARFRUIT.get(), StarfruitRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.PUMPKIN.get(), PumpkinRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.MAGNET_SHROOM.get(), MagnetShroomRenderer::new);

        // [ ROOF PLANTS ]
        event.registerEntityRenderer(FWEntityTypes.Plants.CABBAGE_PULT.get(), CabbagePultRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.FLOWER_POT.get(), FlowerPotRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.KERNEL_PULT.get(), KernelPultRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.COFFEE_BEAN.get(), CoffeeBeanRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.GARLIC.get(), GarlicRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.UMBRELLA_LEAF.get(), UmbrellaLeafRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.MARIGOLD.get(), MarigoldRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.MELON_PULT.get(), MelonPultRenderer::new);

        // [ UPGRADE PLANTS ]
        event.registerEntityRenderer(FWEntityTypes.Plants.GATLING_PEA.get(), GatlingPeaRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.TWIN_SUNFLOWER.get(), TwinSunflowerRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.GLOOM_SHROOM.get(), GLoomShroomRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.CATTAIL.get(), CattailRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.WINTER_MELON.get(), WinterMelonRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.GOLD_MAGNET.get(), GoldMagnetRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.SPIKEROCK.get(), SpikerockRenderer::new);
//        event.registerEntityRenderer(FWEntityTypes.COB_CANNON.get(), CobCannonRenderer::new);

        // [ UNCATEGORIZED PLANTS ]
        event.registerEntityRenderer(FWEntityTypes.Plants.EXPLODE_O_NUT.get(), ExplodeONutRenderer::new);

        event.registerEntityRenderer(FWEntityTypes.Plants.FIRE_PEA.get(), FirePeaRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.ELECTRO_PEA.get(), ElectroPeaRenderer::new);

        event.registerEntityRenderer(FWEntityTypes.Plants.GHOST_PEPPER.get(), GhostPepperRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SNAPDRAGON.get(), SnapdragonRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.SHADOW_PEA.get(), ShadowPeaRenderer::new);

        // [ SPECIAL ]
        event.registerEntityRenderer(FWEntityTypes.Plants.CURENDULA.get(), CurendulaRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Plants.FROST_PEA.get(), FrostPeaRenderer::new);

        // [ CAMEO ]
        event.registerEntityRenderer(FWEntityTypes.Plants.SCATTER_TAIL.get(), ScatterTailRenderer::new);

        // [ DLC ]
        event.registerEntityRenderer(FWEntityTypes.Plants.AMPLIFLOWER.get(), AmpliflowerRenderer::new);

        // [ REFLOURISHED ]
        event.registerEntityRenderer(FWEntityTypes.Plants.SOLAR_PEA.get(), SolarPeaRenderer::new);


        // [ ZOMBIES ]
        event.registerEntityRenderer(FWEntityTypes.Zombies.BROWN_COAT.get(), BrowncoatRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Zombies.IMP.get(), ImpRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FWParticles.SPORE_TRAIL_0.get(), SporeFumeParticle.SmallSporeProvider::new);
        event.registerSpriteSet(FWParticles.SPORE_TRAIL_1.get(), SporeFumeParticle.SmallSporeProvider::new);
        event.registerSpriteSet(FWParticles.SPORE_FUME.get(), SporeFumeParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_BIG_SPLAT.get(), PeaSplatParticle.BigSplatProvider::new);
        event.registerSpriteSet(FWParticles.PEA_SMALL_SPLAT0.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_SMALL_SPLAT1.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_BIG_SPLAT.get(), PeaSplatParticle.BigSplatProvider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SMALL_SPLAT0.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SMALL_SPLAT1.get(), PeaSplatParticle.Provider::new);
//        event.registerSpriteSet(FWParticles.FIRE_PEA_BIG_SPLAT.get(), PeaSplatParticle.Provider::new);
//        event.registerSpriteSet(FWParticles.FIRE_PEA_SMALL_SPLAT0.get(), PeaSplatParticle.Provider::new);
//        event.registerSpriteSet(FWParticles.FIRE_PEA_SMALL_SPLAT1.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SOLAR_SPARK.get(), SolarSparkParticle.Provider::new);

        event.registerSpecial(FWParticles.PEA_IMPACT.get(), new ImpactParticle.PeaProvider());
        event.registerSpecial(FWParticles.SNOW_PEA_IMPACT.get(), new ImpactParticle.SnowPeaProvider());
        event.registerSpecial(FWParticles.FIRE_PEA_IMPACT.get(), new ImpactParticle.FirePeaProvider());
        event.registerSpecial(FWParticles.DOOM_CLOUD1.get(), new TestDoomShroomCloudParticle.Provider());
        event.registerSpecial(FWParticles.DOOM_SHROOM_EXPLOSION.get(), new DoomShroomExplosionParticle.Provider());

        event.registerSpriteSet(FWParticles.NUT_CHUNK_BIG.get(), NutChipParticle.BigChunkProvider::new);
        event.registerSpriteSet(FWParticles.NUT_CHUNK.get(), NutChipParticle.ChunkProvider::new);
        event.registerSpriteSet(FWParticles.NUT_CHIP.get(), NutChipParticle.ChipProvider::new);
        event.registerSpecial(FWParticles.NUT_SHELL_PARTICLE.get(), new ImpactParticle.NutChippingProvider());


        //SpriteSet
        event.registerSpriteSet(FWParticles.SLEEPING.get(), SleepingParticle.Provider::new);
        event.registerSpriteSet(FWParticles.ACCUMULATE_SUN.get(), AccumulateSunParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_SPLAT_BIG.get(), PeaSplatParticle.BigSplatProvider::new);
        event.registerSpriteSet(FWParticles.PEA_SPLAT_SMALL.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SPLAT_BIG.get(), PeaSplatParticle.BigSplatProvider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SPLAT_SMALL.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SPORE_TRAIL.get(), SporeTrailParticle.Provider::new);

        event.registerSpriteSet(FWParticles.WATER_DROPLET.get(), HeartParticle.AngryVillagerProvider::new);
        event.registerSpriteSet(FWParticles.FERTILIZER.get(), HeartParticle.AngryVillagerProvider::new);

        event.registerSpriteSet(FWParticles.CHERRY_BOMB_SMOKE.get(), ExplosionSmokeParticle.Provider::new);
        event.registerSpriteSet(FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), ExplosionSmokeParticle.Dark::new);
        event.registerSpriteSet(FWParticles.CHERRY_BOMB_SMOKE_LIGHT.get(), ExplosionSmokeParticle.Light::new);

        event.registerSpriteSet(FWParticles.DOOM_CLOUD.get(), DoomCloudParticle.Provider::new);
        event.registerSpriteSet(FWParticles.DOOM_CLOUD_RING.get(), DoomCloudRingParticle.Provider::new);
        event.registerSpriteSet(FWParticles.DOOM_CLOUD_STEM.get(), DoomCloudStemParticle.Provider::new);

        //Special
        event.registerSpecial(FWParticles.PEA_SPLAT.get(), new ImpactParticle.PeaProvider());
        event.registerSpecial(FWParticles.SNOW_PEA_SPLAT.get(), new ImpactParticle.PeaProvider());
        event.registerSpecial(FWParticles.SPORE_IMPACT.get(), new ImpactParticle.SporeImpact());
        event.registerSpecial(FWParticles.SPUDOW.get(), new SpudowTextParticle.SpudowParticle.Provider());
        event.registerSpecial(FWParticles.CHERRY_BOMB_SMOKE_EMITTER.get(), new ExplosionSmokeParticle.Emitter());
        event.registerSpecial(FWParticles.DOOM_SHROOM_CLOUD.get(), new DoomShroomCloudParticle.Provider());
    }

//    @SubscribeEvent
//    public static void clientTick(TickEvent.ClientTickEvent event) {
//
//    }
    @SubscribeEvent
    public static void registerBlockColorEvent(RegisterColorHandlersEvent.Block event) {
        event.register(((pState, pLevel, pPos, pTintIndex)
                -> pLevel != null && pPos != null ? BiomeColors.getAverageWaterColor(pLevel, pPos) : -1),
                FWBlocks.WATER_GARDEN_POT.get());
    }
}

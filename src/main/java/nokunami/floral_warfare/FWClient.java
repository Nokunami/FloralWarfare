package nokunami.floral_warfare;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.particle.*;
import nokunami.floral_warfare.client.render.SporeProjectileRenderer;
import nokunami.floral_warfare.client.render.SunOrbRenderer;
import nokunami.floral_warfare.client.render.plants.*;
import nokunami.floral_warfare.client.render.plants.electroPea.ElectroPeaRenderer;
import nokunami.floral_warfare.client.render.plants.firePea.FirePeaRenderer;
import nokunami.floral_warfare.client.render.plants.potatoMine.PotatoMineRenderer;
import nokunami.floral_warfare.client.render.plants.special.PumpCattailRenderer;
import nokunami.floral_warfare.client.render.plants.splitPea.SplitPeaHeadRenderer;
import nokunami.floral_warfare.client.render.plants.splitPea.SplitPeaRenderer;
import nokunami.floral_warfare.client.render.plants.sunflower.SunflowerRenderer;
import nokunami.floral_warfare.client.render.plants.threepeater.ThreepeaterHeadRenderer;
import nokunami.floral_warfare.client.render.plants.threepeater.ThreepeaterRenderer;
import nokunami.floral_warfare.client.render.projectile.*;
import nokunami.floral_warfare.common.item.ItemPredicateRegister;
import nokunami.floral_warfare.common.registries.FWEntityTypes;
import nokunami.floral_warfare.common.registries.FWParticles;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWClient {

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        ItemPredicateRegister.register();
        EntityRenderers.register(FWEntityTypes.PEA.get(), PeaProjectileRenderer::new);
        EntityRenderers.register(FWEntityTypes.SPORE.get(), SporeProjectileRenderer::new);
        EntityRenderers.register(FWEntityTypes.FUME.get(), FumeProjectileRenderer::new);
        EntityRenderers.register(FWEntityTypes.SUN.get(), SunOrbRenderer::new);
        EntityRenderers.register(FWEntityTypes.POTATO_MINE_EXPLOSION.get(), PotatoMineExplosionRenderer::new);
        EntityRenderers.register(FWEntityTypes.ELECTRO_PEA_PROJECTILE.get(), ElectroPeaProjectileRenderer::new);
        EntityRenderers.register(FWEntityTypes.STINGER.get(), StingerProjectileRenderer::new);
        EntityRenderers.register(FWEntityTypes.PUMPKIN_BOMB.get(), PumpKatProjectileRenderer::new);
        EntityRenderers.register(FWEntityTypes.PUMPKAT_SEED.get(), PumpKatSeedProjectileRenderer::new);

        EntityRenderers.register(FWEntityTypes.PEASHOOTER.get(), PeashooterRenderer::new);
        EntityRenderers.register(FWEntityTypes.SUNFLOWER.get(), SunflowerRenderer::new);
        EntityRenderers.register(FWEntityTypes.CHERRY_BOMB.get(), CherryBombRenderer::new);
        EntityRenderers.register(FWEntityTypes.WALL_NUT.get(), WallnutRenderer::new);
        EntityRenderers.register(FWEntityTypes.POTATO_MINE.get(), PotatoMineRenderer::new);
        EntityRenderers.register(FWEntityTypes.SNOWPEA.get(), SnowpeaRenderer::new);
        EntityRenderers.register(FWEntityTypes.CHOMPER.get(), ChomperRenderer::new);
        EntityRenderers.register(FWEntityTypes.REPEATER.get(), RepeaterRenderer::new);

        EntityRenderers.register(FWEntityTypes.PUFF_SHROOM.get(), PuffShroomRenderer::new);
//        EntityRenderers.register(FWEntityTypes.SUN_SHROOM.get(), SunShroomRenderer::new);
        EntityRenderers.register(FWEntityTypes.FUME_SHROOM.get(), FumeShroomRenderer::new);
//        EntityRenderers.register(FWEntityTypes.GRAVE_BUTSTER.get(), GraveBusterRenderer::new);
//        EntityRenderers.register(FWEntityTypes.HYPNO_SHROOM.get(), HypnoShroomRenderer::new);
//        EntityRenderers.register(FWEntityTypes.SCAREDY_SHROOM.get(), ScaredyShroomRenderer::new);
//        EntityRenderers.register(FWEntityTypes.ICE_SHROOM.get(), IceShroomRenderer::new);
        EntityRenderers.register(FWEntityTypes.DOOM_SHROOM.get(), DoomShroomRenderer::new);


        EntityRenderers.register(FWEntityTypes.LILY_PAD.get(), LilyPadRenderer::new);
//        EntityRenderers.register(FWEntityTypes.SQUASH.get(), SquashRenderer::new);

        EntityRenderers.register(FWEntityTypes.THREEPEATER.get(), ThreepeaterRenderer::new);
        EntityRenderers.register(FWEntityTypes.THREEPEATER_HEAD.get(), ThreepeaterHeadRenderer::new);

//        EntityRenderers.register(FWEntityTypes.TANGLE_KELP.get(), TangleKelpRenderer::new);
//        EntityRenderers.register(FWEntityTypes.JALAPENO.get(), JalapenoRenderer::new);
//        EntityRenderers.register(FWEntityTypes.SPIKEWEED.get(), SpikeweedRenderer::new);
//        EntityRenderers.register(FWEntityTypes.TORCHWWOOD.get(), TorchwoodRenderer::new);
//        EntityRenderers.register(FWEntityTypes.TALL_NUT.get(), TallNutRenderer::new);


//        EntityRenderers.register(FWEntityTypes.SEA_SHROOM.get(), SeaShroomRenderer::new);
//        EntityRenderers.register(FWEntityTypes.PLANTERN.get(), PlanternRenderer::new);
//        EntityRenderers.register(FWEntityTypes.CACTUS.get(), CactusRenderer::new);
//        EntityRenderers.register(FWEntityTypes.BLOVER.get(), BloverRenderer::new);

        EntityRenderers.register(FWEntityTypes.SPLIT_PEA.get(), SplitPeaRenderer::new);
        EntityRenderers.register(FWEntityTypes.SPLIT_PEA_HEAD.get(), SplitPeaHeadRenderer::new);

//        EntityRenderers.register(FWEntityTypes.STARFRUIT.get(), StarfruitRenderer::new);
        EntityRenderers.register(FWEntityTypes.PUMPKIN.get(), PumpkinRenderer::new);
//        EntityRenderers.register(FWEntityTypes.MAGNET_SHROOM.get(), MagnetShroomRenderer::new);


//        EntityRenderers.register(FWEntityTypes.CABBAGE_PULT.get(), CabbagePultRenderer::new);
//        EntityRenderers.register(FWEntityTypes.FLOWER_POT.get(), FlowerPotRenderer::new);
//        EntityRenderers.register(FWEntityTypes.KERNEL_PULT.get(), KernelPultRenderer::new);
//        EntityRenderers.register(FWEntityTypes.COFFEE_BEAN.get(), CoffeeBeanRenderer::new);
//        EntityRenderers.register(FWEntityTypes.GARLIC.get(), GarlicRenderer::new);
//        EntityRenderers.register(FWEntityTypes.UMBRELLA_LEAF.get(), UmbrellaLeafRenderer::new);
//        EntityRenderers.register(FWEntityTypes.MARIGOLD.get(), MarigoldRenderer::new);
//        EntityRenderers.register(FWEntityTypes.MELON_PULT.get(), MelonPultRenderer::new);

        EntityRenderers.register(FWEntityTypes.GATLING_PEA.get(), GatlingPeaRenderer::new);
//        EntityRenderers.register(FWEntityTypes.TWIN_SUNFLOWER.get(), TwinSunflowerRenderer::new);
//        EntityRenderers.register(FWEntityTypes.GLOOM_SHROOM.get(), GLoomShroomRenderer::new);
        EntityRenderers.register(FWEntityTypes.CATTAIL.get(), CattailRenderer::new);
//        EntityRenderers.register(FWEntityTypes.WINTER_MELON.get(), WinterMelonRenderer::new);
//        EntityRenderers.register(FWEntityTypes.GOLD_MAGNET.get(), GoldMagnetRenderer::new);
//        EntityRenderers.register(FWEntityTypes.SPIKEROCK.get(), SpikerockRenderer::new);
//        EntityRenderers.register(FWEntityTypes.COB_CANNON.get(), CobCannonRenderer::new);

        EntityRenderers.register(FWEntityTypes.EXPLODE_O_NUT.get(), ExplodeONutRenderer::new);

        EntityRenderers.register(FWEntityTypes.FIRE_PEA.get(), FirePeaRenderer::new);
        EntityRenderers.register(FWEntityTypes.ELECTRO_PEA.get(), ElectroPeaRenderer::new);

        EntityRenderers.register(FWEntityTypes.PUMP_CATTAIL.get(), PumpCattailRenderer::new);
    }

    @SubscribeEvent
    public static void setupEntityModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        FWModelLayers.register(event);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FWParticles.SLEEPING.get(), SleepingParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SPORE_TRAIL_0.get(), SporeFumeParticle.SmallSporeProvider::new);
        event.registerSpriteSet(FWParticles.SPORE_TRAIL_1.get(), SporeFumeParticle.SmallSporeProvider::new);
        event.registerSpriteSet(FWParticles.SPORE_FUME.get(), SporeFumeParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_BIG_SPLAT.get(), PeaSplatParticle.BigSplatProvider::new);
        event.registerSpriteSet(FWParticles.PEA_SMALL_SPLAT0.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_SMALL_SPLAT1.get(), PeaSplatParticle.Provider::new);
        event.registerSpecial(FWParticles.PEA_IMPACT.get(), new PeaImpactParticle.PeaProvider());
        event.registerSpriteSet(FWParticles.SNOW_PEA_BIG_SPLAT.get(), PeaSplatParticle.BigSplatProvider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SMALL_SPLAT0.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SMALL_SPLAT1.get(), PeaSplatParticle.Provider::new);
        event.registerSpecial(FWParticles.SNOW_PEA_IMPACT.get(), new PeaImpactParticle.SnowPeaProvider());
//        event.registerSpriteSet(FWParticles.FIRE_PEA_BIG_SPLAT.get(), PeaSplatParticle.Provider::new);
//        event.registerSpriteSet(FWParticles.FIRE_PEA_SMALL_SPLAT0.get(), PeaSplatParticle.Provider::new);
//        event.registerSpriteSet(FWParticles.FIRE_PEA_SMALL_SPLAT1.get(), PeaSplatParticle.Provider::new);
        event.registerSpecial(FWParticles.FIRE_PEA_IMPACT.get(), new PeaImpactParticle.FirePeaProvider());
        event.registerSpecial(FWParticles.DOOM_CLOUD.get(), new TestDoomShroomCloudParticle.Provider());

        event.registerSpriteSet(FWParticles.NUT_CHUNK_BIG.get(), NutChipParticle.BigChunkProvider::new);
        event.registerSpriteSet(FWParticles.NUT_CHUNK.get(), NutChipParticle.ChunkProvider::new);
        event.registerSpriteSet(FWParticles.NUT_CHIP.get(), NutChipParticle.ChipProvider::new);
    }
}

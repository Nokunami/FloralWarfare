package nokunami.floral_warfare;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.HeartParticle;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.particle.SoulParticle;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import nokunami.floral_warfare.client.FWClientItemExtensions;
import nokunami.floral_warfare.client.events.ClientGardenRaidInfo;
import nokunami.floral_warfare.client.events.RaidBarEvents;
import nokunami.floral_warfare.client.gui.screens.AlmanacTooltipOverlay;
import nokunami.floral_warfare.client.gui.screens.SunCountOverlay;
import nokunami.floral_warfare.client.gui.screens.inventory.tooltip.ClientSeedPacketTooltip;
import nokunami.floral_warfare.client.inventory.screen.ZenBeaconScreen;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.particles.*;
import nokunami.floral_warfare.client.render.SunOrbRenderer;
import nokunami.floral_warfare.client.render.blockEntity.ZenBeaconRenderer;
import nokunami.floral_warfare.client.render.entity.EntityNoModelRenderer;
import nokunami.floral_warfare.client.render.entity.TestLivingEntityRenderer;
import nokunami.floral_warfare.client.render.plants.basic.*;
import nokunami.floral_warfare.client.render.plants.basic.ampliflower.AmpliflowerRenderer;
import nokunami.floral_warfare.client.render.plants.basic.cactus.CactusRenderer;
import nokunami.floral_warfare.client.render.plants.basic.coldSnapdragon.ColdSnapdragonRenderer;
import nokunami.floral_warfare.client.render.plants.basic.curendula.CurendulaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.doomShroom.DoomShroomRenderer;
import nokunami.floral_warfare.client.render.plants.basic.electroPea.ElectroPeaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.explodeONut.ExplodeONutRenderer;
import nokunami.floral_warfare.client.render.plants.basic.firePea.FirePeaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.gatlingPea.GatlingPeaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.ghostPepper.GhostPepperRenderer;
import nokunami.floral_warfare.client.render.plants.basic.lightningReed.LightningReedRenderer;
import nokunami.floral_warfare.client.render.plants.basic.marigold.MarigoldRenderer;
import nokunami.floral_warfare.client.render.plants.basic.moonflower.MoonflowerRenderer;
import nokunami.floral_warfare.client.render.plants.basic.plantern.PlanternRenderer;
import nokunami.floral_warfare.client.render.plants.basic.potatoMine.PotatoMineRenderer;
import nokunami.floral_warfare.client.render.plants.basic.pumpkin.PumpkinRenderer;
import nokunami.floral_warfare.client.render.plants.basic.shadowPea.ShadowPeaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.snapdragon.SnapdragonRenderer;
import nokunami.floral_warfare.client.render.plants.basic.solarPea.SolarPeaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.special.ScatterTailRenderer;
import nokunami.floral_warfare.client.render.plants.basic.splitPea.SplitPeaHeadRenderer;
import nokunami.floral_warfare.client.render.plants.basic.splitPea.SplitPeaRenderer;
import nokunami.floral_warfare.client.render.plants.basic.sprout.ShroomSproutRenderer;
import nokunami.floral_warfare.client.render.plants.basic.sprout.SproutRenderer;
import nokunami.floral_warfare.client.render.plants.basic.sunShroom.SunShroomRenderer;
import nokunami.floral_warfare.client.render.plants.basic.sunflower.SunflowerRenderer;
import nokunami.floral_warfare.client.render.plants.basic.threepeater.ThreepeaterRenderer;
import nokunami.floral_warfare.client.render.plants.basic.twinSunflower.TwinSunflowerRenderer;
import nokunami.floral_warfare.client.render.plants.warfare.warfareSunflower.WarfareSunflowerRenderer;
import nokunami.floral_warfare.client.render.projectile.*;
import nokunami.floral_warfare.client.render.zombies.BrowncoatPeashooterRenderer;
import nokunami.floral_warfare.client.render.zombies.BrowncoatRenderer;
import nokunami.floral_warfare.client.render.zombies.ImpRenderer;
import nokunami.floral_warfare.common.inventory.tooltip.SeedPacketTooltip;
import nokunami.floral_warfare.common.item.FWItemPredicate;
import nokunami.floral_warfare.common.registries.*;
import nokunami.floral_warfare.compat.ryoamicLights.RyoamicLightsPlugin;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

import static net.minecraftforge.common.MinecraftForge.EVENT_BUS;
import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWEntityTypes.Plants.*;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FWClientProxy extends FWCommonProxy {

    @Override public @Nullable Player getPlayer() { return Minecraft.getInstance().player; }

    @Override public @Nullable Level getLevel() { return Minecraft.getInstance().level; }

    @Override public Object getCustomItemRenderer() { return new FWClientItemExtensions(); }

    @Override public void addBossBar(UUID id, ClientGardenRaidInfo raidInfo) { RaidBarEvents.addBossBar(id, raidInfo); }
    @Override public void removeBossBar(UUID id) { RaidBarEvents.removeBossBar(id); }

    @Override
    public Object getPlantCosmetic() {
        return super.getPlantCosmetic();
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        FWItemPredicate.init();
        RyoamicLightsPlugin.init();
        EVENT_BUS.addListener(RaidBarEvents::renderBossBar);

        MenuScreens.register(FWMenus.ZEN_BEACON_MENU.get(), ZenBeaconScreen::new);
    }

    @SubscribeEvent
    public static void setupEntityModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        FWModelLayers.buffStatusLayers(event);
        FWModelLayers.itemLayers(event);
        FWModelLayers.blockLayers(event);
        FWModelLayers.miscLayers(event);
        FWModelLayers.plantLayers(event);
        FWModelLayers.zombieLayers(event);
    }

    @SubscribeEvent
    public static void entityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // [ MISC ]
        event.registerEntityRenderer(FWEntityTypes.Misc.CAMERA_SHAKE.get(), EntityNoModelRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.TEST_LIVING_ENTITY.get(), TestLivingEntityRenderer::new);
        event.registerBlockEntityRenderer(FWBlockEntities.ZEN_BEACON.get(), ZenBeaconRenderer::new);

        // [ PROJECTILE / PICKABLE ]
        event.registerEntityRenderer(FWEntityTypes.Projectiles.PEA.get(), PeaProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.FROZEN_PEA.get(), FrozenPeaProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.FLAMED_PEA.get(), FlamedPeaProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.SPORE.get(), SporeProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.SUN_ORB.get(), SunOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.PLANT_HEALING_SUN_ORB.get(), SunOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.PLANT_SUN_ORB.get(), SunOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.CABBAGE_PROJECTILE.get(), CabbageProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.KERNEL_PROJECTILE.get(), KernelProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.MELON_PROJECTILE.get(), MelonProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.ELECTRIC_PEA_PROJECTILE.get(), ElectricPeaProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.NEEDLE.get(), NeedleProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.BOMBKIN.get(), BombkinProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.BOMBKIN_SEED.get(), BombkinSeedProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.SOLAR_PEA_PROJECTILE.get(), SolarPeaOrbRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.WATER_DROPLET.get(), WaterDropletRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.TESTP.get(), TestProjectileRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.FW_ITEM.get(), ItemEntityRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Misc.ELECTRIC_CHAIN.get(), EntityNoModelRenderer::new);

        event.registerEntityRenderer(FWEntityTypes.Projectiles.SUN_BOMB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.ICY_SUN_BOMB.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Projectiles.ZAPPY_SUN_BOMB.get(), ThrownItemRenderer::new);

        // [ SPROUT ]
        event.registerEntityRenderer(SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(PEA_SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(SUN_SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(LATENT_SPROUT.get(), SproutRenderer::new);
        event.registerEntityRenderer(SHROOM_SPROUT.get(), ShroomSproutRenderer::new);

        // [ DAY PLANTS ]
        event.registerEntityRenderer(PEASHOOTER.get(), PeashooterRenderer::new);
        event.registerEntityRenderer(SUNFLOWER.get(), SunflowerRenderer::new);
        event.registerEntityRenderer(CHERRY_BOMB.get(), CherryBombRenderer::new);
        event.registerEntityRenderer(WALL_NUT.get(), WallNutRenderer::new);
        event.registerEntityRenderer(POTATO_MINE.get(), PotatoMineRenderer::new);
        event.registerEntityRenderer(SNOW_PEA.get(), SnowPeaRenderer::new);
        event.registerEntityRenderer(CHOMPER.get(), ChomperRenderer::new);
        event.registerEntityRenderer(REPEATER.get(), RepeaterRenderer::new);

        // [ NIGHT PLANTS (SHROOMS) ]
        event.registerEntityRenderer(PUFF_SHROOM.get(), PuffShroomRenderer::new);
        event.registerEntityRenderer(SUN_SHROOM.get(), SunShroomRenderer::new);
        event.registerEntityRenderer(FUME_SHROOM.get(), FumeShroomRenderer::new);
//        event.registerEntityRenderer(GRAVE_BUTSTER.get(), GraveBusterRenderer::new);
//        event.registerEntityRenderer(HYPNO_SHROOM.get(), HypnoShroomRenderer::new);
        event.registerEntityRenderer(SCAREDY_SHROOM.get(), ScaredyShroomRenderer::new);
        event.registerEntityRenderer(ICE_SHROOM.get(), IceShroomRenderer::new);
        event.registerEntityRenderer(DOOM_SHROOM.get(), DoomShroomRenderer::new);

        // [ POOL PLANTS ]
        event.registerEntityRenderer(LILY_PAD.get(), LilyPadRenderer::new);
//        event.registerEntityRenderer(SQUASH.get(), SquashRenderer::new);

        event.registerEntityRenderer(THREEPEATER.get(), ThreepeaterRenderer::new);
        event.registerEntityRenderer(THREEPEATER_HEAD.get(), NoopRenderer::new);

//        event.registerEntityRenderer(TANGLE_KELP.get(), TangleKelpRenderer::new);
//        event.registerEntityRenderer(JALAPENO.get(), JalapenoRenderer::new);
//        event.registerEntityRenderer(SPIKEWEED.get(), SpikeweedRenderer::new);
//        event.registerEntityRenderer(TORCHWWOOD.get(), TorchwoodRenderer::new);
        event.registerEntityRenderer(TALL_NUT.get(), TallNutRenderer::new);

        // [ FOG PLANTS ]
//        event.registerEntityRenderer(SEA_SHROOM.get(), SeaShroomRenderer::new);
        event.registerEntityRenderer(PLANTERN.get(), PlanternRenderer::new);
        event.registerEntityRenderer(CACTUS.get(), CactusRenderer::new);
//        event.registerEntityRenderer(BLOVER.get(), BloverRenderer::new);

        event.registerEntityRenderer(SPLIT_PEA.get(), SplitPeaRenderer::new);
        event.registerEntityRenderer(SPLIT_PEA_HEAD.get(), SplitPeaHeadRenderer::new);

//        event.registerEntityRenderer(STARFRUIT.get(), StarfruitRenderer::new);
        event.registerEntityRenderer(PUMPKIN.get(), PumpkinRenderer::new);
//        event.registerEntityRenderer(MAGNET_SHROOM.get(), MagnetShroomRenderer::new);

        // [ ROOF PLANTS ]
        event.registerEntityRenderer(CABBAGE_PULT.get(), CabbagePultRenderer::new);
//        event.registerEntityRenderer(FLOWER_POT.get(), FlowerPotRenderer::new);
        event.registerEntityRenderer(KERNEL_PULT.get(), KernelPultRenderer::new);
//        event.registerEntityRenderer(COFFEE_BEAN.get(), CoffeeBeanRenderer::new);
//        event.registerEntityRenderer(GARLIC.get(), GarlicRenderer::new);
//        event.registerEntityRenderer(UMBRELLA_LEAF.get(), UmbrellaLeafRenderer::new);
        event.registerEntityRenderer(MARIGOLD.get(), MarigoldRenderer::new);
        event.registerEntityRenderer(MELON_PULT.get(), MelonPultRenderer::new);

        // [ UPGRADE PLANTS ]
        event.registerEntityRenderer(GATLING_PEA.get(), GatlingPeaRenderer::new);
        event.registerEntityRenderer(TWIN_SUNFLOWER.get(), TwinSunflowerRenderer::new);
        event.registerEntityRenderer(GLOOM_SHROOM.get(), GloomShroomRenderer::new);
        event.registerEntityRenderer(CATTAIL.get(), CattailRenderer::new);
        event.registerEntityRenderer(WINTER_MELON.get(), WinterMelonRenderer::new);
//        event.registerEntityRenderer(GOLD_MAGNET.get(), GoldMagnetRenderer::new);
//        event.registerEntityRenderer(SPIKEROCK.get(), SpikerockRenderer::new);
//        event.registerEntityRenderer(COB_CANNON.get(), CobCannonRenderer::new);

        // [ UNCATEGORIZED PLANTS ]
        event.registerEntityRenderer(EXPLODE_O_NUT.get(), ExplodeONutRenderer::new);

        event.registerEntityRenderer(FIRE_PEA.get(), FirePeaRenderer::new);
        event.registerEntityRenderer(ELECTRO_PEA.get(), ElectroPeaRenderer::new);

        event.registerEntityRenderer(GHOST_PEPPER.get(), GhostPepperRenderer::new);
        event.registerEntityRenderer(SNAPDRAGON.get(), SnapdragonRenderer::new);
        event.registerEntityRenderer(SHADOW_PEA.get(), ShadowPeaRenderer::new);
        event.registerEntityRenderer(LIGHTNING_REED.get(), LightningReedRenderer::new);
        event.registerEntityRenderer(COLD_SNAPDRAGON.get(), ColdSnapdragonRenderer::new);
        event.registerEntityRenderer(MOONFLOWER.get(), MoonflowerRenderer::new);

        // [ SPECIAL ]
        event.registerEntityRenderer(CURENDULA.get(), CurendulaRenderer::new);
        event.registerEntityRenderer(FROST_PEA.get(), FrostPeaRenderer::new);

        // [ CAMEO ]
        event.registerEntityRenderer(SCATTER_TAIL.get(), ScatterTailRenderer::new);

        // [ DLC ]
        event.registerEntityRenderer(AMPLIFLOWER.get(), AmpliflowerRenderer::new);

        // [ REFLOURISHED ]
        event.registerEntityRenderer(SOLAR_PEA.get(), SolarPeaRenderer::new);

        // [ EVOLVED | WARFARE ]
        event.registerEntityRenderer(WARFARE_SUNFLOWER.get(), WarfareSunflowerRenderer::new);


        // [ ZOMBIES ]
        event.registerEntityRenderer(FWEntityTypes.Zombies.BROWN_COAT.get(), BrowncoatRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Zombies.IMP.get(), ImpRenderer::new);
        event.registerEntityRenderer(FWEntityTypes.Zombies.BROWN_COAT_PEASHOOTER.get(), BrowncoatPeashooterRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(FWParticles.SOLAR_SPARK.get(), SolarSparkParticle.Provider::new);
        event.registerSpriteSet(FWParticles.NUT_CHUNK_BIG.get(), NutChipParticle.BigChunkProvider::new);
        event.registerSpriteSet(FWParticles.NUT_CHUNK.get(), NutChipParticle.ChunkProvider::new);
        event.registerSpriteSet(FWParticles.NUT_CHIP.get(), NutChipParticle.ChipProvider::new);

        //SpriteSet
        event.registerSpriteSet(FWParticles.SLEEPING.get(), SleepingParticle.Provider::new);
        event.registerSpriteSet(FWParticles.ACCUMULATE_SUN.get(), AccumulateSunParticle.ProviderShrink::new);
        event.registerSpriteSet(FWParticles.PRODUCE_SUN.get(), AccumulateSunParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SPORE.get(), SporeParticle.Provider::new);

        event.registerSpriteSet(FWParticles.WATER_DROPLET.get(), HeartParticle.AngryVillagerProvider::new);
        event.registerSpriteSet(FWParticles.FERTILIZER.get(), HeartParticle.AngryVillagerProvider::new);
        event.registerSpriteSet(FWParticles.BONE_MEAL.get(), HeartParticle.AngryVillagerProvider::new);

        event.registerSpriteSet(FWParticles.CHERRY_BOMB_SMOKE.get(), LegacyExplosionSmokeParticle.Provider::new);
        event.registerSpriteSet(FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), LegacyExplosionSmokeParticle.Dark::new);
        event.registerSpriteSet(FWParticles.CHERRY_BOMB_SMOKE_LIGHT.get(), LegacyExplosionSmokeParticle.Light::new);

        event.registerSpriteSet(FWParticles.DOOM_CLOUD.get(), DoomCloudParticle.Provider::new);
        event.registerSpriteSet(FWParticles.DOOM_CLOUD_RING.get(), DoomCloudRingParticle.Provider::new);
        event.registerSpriteSet(FWParticles.DOOM_CLOUD_STEM.get(), DoomCloudStemParticle.Provider::new);
        event.registerSpriteSet(FWParticles.ELECTRIC_CHAIN.get(), ElectricChainParticle.Provider::new);
        event.registerSpriteSet(FWParticles.DROPLET_EFFECT.get(), DropletSpellParticle.Provider::new);
        event.registerSpriteSet(FWParticles.DROPLET_SPELL.get(), DropletSpellParticle.InstantProvider::new);
        event.registerSpriteSet(FWParticles.FLAME.get(), FlameSparkParticle.Provider::new);
        event.registerSpriteSet(FWParticles.ELECTRIC_SPARK.get(), ElectricSparkParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SPOOK_SPIRIT.get(), SoulParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SPOOK_SHOCKWAVE.get(), SpookShockwaveParticle.Provider::new);
        event.registerSpriteSet(FWParticles.BOMBKIN.get(), HugeExplosionParticle.Provider::new);
        event.registerSpriteSet(FWParticles.BOMBKIN_SEED_EXPLOSION.get(), HugeExplosionParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_BIT.get(), PeaBitParticle.Provider::new);
        event.registerSpriteSet(FWParticles.PEA_SPLAT.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_BIT.get(), PeaBitParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_PEA_SPLAT.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.SNOW_TRAIL.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.ICE_PEA_BIT.get(), PeaBitParticle.Provider::new);
        event.registerSpriteSet(FWParticles.ICE_PEA_SPLAT.get(), PeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.FIRE_PEA_SPLAT.get(), FirePeaSplatParticle.Provider::new);
        event.registerSpriteSet(FWParticles.CHERRY_BOMB_EXPLOSION_BIG.get(), ExplosionSmokeParticle.BigProvider::new);
        event.registerSpriteSet(FWParticles.CHERRY_BOMB_EXPLOSION_SMALL.get(), ExplosionSmokeParticle.SmallProvider::new);
        event.registerSpriteSet(FWParticles.MELON_CHUNK.get(), MelonChunkParticle.Provider::new);
        event.registerSpriteSet(FWParticles.WINTER_MELON_CHUNK.get(), MelonChunkParticle.Provider::new);

        //Special
        event.registerSpecial(FWParticles.PEA_IMPACT.get(), new ImpactParticle.PeaProvider());
        event.registerSpecial(FWParticles.SNOW_PEA_IMPACT.get(), new ImpactParticle.SnowPeaProvider());
        event.registerSpecial(FWParticles.ICE_PEA_IMPACT.get(), new ImpactParticle.IcePeaProvider());
        event.registerSpecial(FWParticles.FIRE_PEA_IMPACT.get(), new ImpactParticle.FirePeaProvider());
        event.registerSpecial(FWParticles.NUT_SHELL_PARTICLE.get(), new ImpactParticle.NutChippingProvider());
        event.registerSpecial(FWParticles.SPORE_IMPACT.get(), new ImpactParticle.SporeImpactProvider());
        event.registerSpecial(FWParticles.MELON_IMPACT.get(), new ImpactParticle.MelonImpactProvider());
        event.registerSpecial(FWParticles.WINTER_MELON_IMPACT.get(), new ImpactParticle.WinterMelonImpactProvider());
        event.registerSpecial(FWParticles.SPUDOW.get(), new TextParticle.SpudowProvider());
        event.registerSpecial(FWParticles.CHERRY_BOMB_SMOKE_EMITTER.get(), new LegacyExplosionSmokeParticle.Emitter());
        event.registerSpecial(FWParticles.DOOM_SHROOM_CLOUD.get(), new DoomShroomCloudParticle.Provider());
        event.registerSpecial(FWParticles.CHERRY_BOMB_EXPLOSION.get(), new CherryBombExplosionParticle.Provider());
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

    @SubscribeEvent
    public static void registerGuiOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAbove(VanillaGuiOverlay.HOTBAR.id(), "almanac_gui", new AlmanacTooltipOverlay());
        event.registerAbove(VanillaGuiOverlay.HOTBAR.id(), "sun_count_overlay", new SunCountOverlay());
    }

    @SubscribeEvent
    public static void registerTooltip(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(SeedPacketTooltip.class, ClientSeedPacketTooltip::new);
    }
}
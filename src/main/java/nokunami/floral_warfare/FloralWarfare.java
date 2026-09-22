package nokunami.floral_warfare;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.entity.zombies.ZombieHolder;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
import nokunami.floral_warfare.common.item.GravePacketItem;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.registries.*;
import nokunami.floral_warfare.config.FWConfig;
import nokunami.floral_warfare.data.FWLootModifiers;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static nokunami.floral_warfare.common.entity.Personality.PERSONALITIES;
import static nokunami.floral_warfare.common.entity.Personality.PERSONALITY_MAP;
import static nokunami.floral_warfare.common.entity.zombies.VariantHolder.ZOMBIE_VARIANTS;
import static nokunami.floral_warfare.common.entity.zombies.VariantHolder.ZOMBIE_VARIANT_HOLDERS;
import static nokunami.floral_warfare.common.entity.zombies.ZombieHolder.ZOMBIES;
import static nokunami.floral_warfare.common.entity.zombies.ZombieHolder.ZOMBIE_HOLDERS;
import static nokunami.floral_warfare.common.item.GravePacketItem.GRAVE_PACKET;
import static nokunami.floral_warfare.common.item.GravePacketItem.ZOMBIE_MAP;
import static nokunami.floral_warfare.common.item.SeedPacketItem.PLANT_TYPE_MAP;
import static nokunami.floral_warfare.common.item.SeedPacketItem.SEED_PACKET;

@Mod(FloralWarfare.FWID)
@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FloralWarfare {

//    public static final IEventBus FW_EVENT_BUS = BusBuilder.builder().startShutdown().useModLauncher().build();

    public static final String FWID = "floral_warfare";
    public static final Logger LOGGER = LogManager.getLogger();
    public static FWCommonProxy PROXY = DistExecutor.safeRunForDist(() -> FWClientProxy::new, () -> FWCommonProxy::new);

    public static ResourceLocation fwId(String path) { return fwId(FWID, path); }

    public static ResourceLocation fwId(String modId, String path) {
        return ResourceLocation.fromNamespaceAndPath(modId, path);
    }

    public FloralWarfare(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::commonSetup);

        FWConfig.init();

        FWEntityTypes.register(modEventBus);
        FWEffects.register(modEventBus);
        FWBlocks.register(modEventBus);
        FWItems.register(modEventBus);
        FWSounds.register(modEventBus);
        FWParticles.register(modEventBus);
        FWTabs.register(modEventBus);
        FWPersonalities.register(modEventBus);
        FWGardenRaiders.register(modEventBus);
        FWPoiTypes.register(modEventBus);
        FWLootModifiers.register(modEventBus);
        FWBlockEntities.register(modEventBus);
        FWAttributes.register(modEventBus);
        FWPlantFamilies.register(modEventBus);
        FWPlantTileTypes.register(modEventBus);
        FWBuffStatuses.register(modEventBus);
        FWMenus.register(modEventBus);
        FWRaidObjectives.register(modEventBus);
        FWPlantCommands.register(modEventBus);

        modEventBus.addListener(PotInteraction::bootstrap);

        FWNet.setup();
        FWSensors.init();
        PROXY.clientInit();

        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.addGenericListener(Entity.class, FWCapability::attachCapability);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        FWCriteriaTriggers.register();
        SEED_PACKET.forEach(seedPacket -> PLANT_TYPE_MAP.put(seedPacket.defaultType.get(), seedPacket));
        GRAVE_PACKET.forEach(gravePacket -> ZOMBIE_MAP.put(gravePacket.defaultType, gravePacket));
        ZOMBIE_HOLDERS.forEach(holder -> ZOMBIES.put(holder.getZombie(), holder));
        ZOMBIE_VARIANT_HOLDERS.forEach(holder -> ZOMBIE_VARIANTS.put(holder, holder.getItemSup()));
        PERSONALITIES.forEach(personality -> PERSONALITY_MAP.put(personality.getId(), personality));

        FWGameRules.init();
    }

    @SubscribeEvent public void onServerStart(ServerStartingEvent event) { new GardenRaidSavedData(event.getServer().overworld()); }
}
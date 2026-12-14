package nokunami.floral_warfare;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import nokunami.floral_warfare.common.block.PotInteraction;
import nokunami.floral_warfare.common.gardenOps.GardenRaidSavedData;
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
@EventBusSubscriber(modid = FloralWarfare.FWID)
public class FloralWarfare {

//    public static final IEventBus FW_EVENT_BUS = BusBuilder.builder().startShutdown().useModLauncher().build();

    public static final String FWID = "floral_warfare";
    public static final Logger LOGGER = LogManager.getLogger();
//    public static FWCommonProxy PROXY = DistExecutor.safeRunForDist(() -> FWClientProxy::new, () -> FWCommonProxy::new);
    public static FWCommonProxy PROXY;

    public static ResourceLocation fwId(String path) { return fwId(FWID, path); }

    public static ResourceLocation fwId(String modId, String path) {
        return ResourceLocation.fromNamespaceAndPath(modId, path);
    }

    public FloralWarfare(IEventBus modEventBus, ModContainer modContainer) {
//        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::commonSetup);
        PROXY = FMLLoader.getDist().isClient() ? new FWClientProxy() : new FWCommonProxy();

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

        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.addListener(Entity.class, FWCapability::attachCapability);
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

    @SubscribeEvent
    public void onServerStart(ServerStartingEvent event) { new GardenRaidSavedData(event.getServer().overworld()); }
}
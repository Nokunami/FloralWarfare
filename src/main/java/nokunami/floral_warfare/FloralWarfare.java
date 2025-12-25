package nokunami.floral_warfare;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.entity.gardenOps.GardenInvasions;
import nokunami.floral_warfare.common.network.FWNetHandler;
import nokunami.floral_warfare.common.registries.*;
import nokunami.floral_warfare.data.FWLootModifiers;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static nokunami.floral_warfare.common.entity.Personality.PERSONALITIES;
import static nokunami.floral_warfare.common.entity.Personality.PERSONALITY_MAP;
import static nokunami.floral_warfare.common.item.GravePacketItem.GRAVE_PACKET;
import static nokunami.floral_warfare.common.item.GravePacketItem.ZOMBIE_TYPE_MAP;
import static nokunami.floral_warfare.common.item.SeedPacketItem.PLANT_TYPE_MAP;
import static nokunami.floral_warfare.common.item.SeedPacketItem.SEED_PACKET;

@Mod(FloralWarfare.FWID)
@Mod.EventBusSubscriber(modid = FloralWarfare.FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FloralWarfare {

    public static final String FWID = "floral_warfare";
    public static final Logger LOGGER = LogManager.getLogger();

    public static ResourceLocation FWResLoc(String path) {
        return new ResourceLocation(FWID, path);
    }

    public FloralWarfare() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);

        FWEntityTypes.register(modEventBus);
        FWEffects.register(modEventBus);
        FWBlocks.register(modEventBus);
        FWItems.register(modEventBus);
        FWSounds.register(modEventBus);
        FWParticles.register(modEventBus);
        TAB.register(modEventBus);
        FWPersonality.register(modEventBus);
        FWPoiTypes.register(modEventBus);
        FWLootModifiers.register(modEventBus);

        FWNetHandler.setup();

        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, FWClientConfig.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        FWCriteriaTriggers.register();
        SEED_PACKET.forEach(seedPacket -> PLANT_TYPE_MAP.put(seedPacket.defaultType.get(), seedPacket));
        GRAVE_PACKET.forEach(gravePacket -> ZOMBIE_TYPE_MAP.put(gravePacket.defaultType.get(), gravePacket));
        PERSONALITIES.forEach(personality -> PERSONALITY_MAP.put(personality.getId(), personality));
    }

    @SubscribeEvent
    public void onServerStart(ServerStartingEvent event) {
        new GardenInvasions(event.getServer().overworld());
    }

    public static final DeferredRegister<CreativeModeTab> TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FWID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = TAB.register("floral_warfare_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(FWItems.SUN.get()))
                    .title(Component.translatable("itemGroup.floral_warfare"))
                    .displayItems((parameters, output) -> FWItems.ITEM.getEntries().stream().map(RegistryObject::get).forEach(output::accept)).build());
}

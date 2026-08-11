package nokunami.floral_warfare.common.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.NewRegistryEvent;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.RegistryManager;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.almanac.AbstractAlmanacEntry;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.entity.plants.PlantTileType;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWRegistries {

//    static { init(); }

    public static final ResourceLocation PERSONALITY = FloralWarfare.fwId("personality");
    public static final ResourceLocation GARDEN_RAID_ENTRY = FloralWarfare.fwId("garden_raid_entry");
//    public static final ResourceLocation SPROUT_POOL = id("sprout_pool");
    public static final ResourceLocation PLANT_FAMILY = FloralWarfare.fwId("plant_family");
    public static final ResourceLocation TILE_TYPE = FloralWarfare.fwId("tile_type");
    public static final ResourceLocation ALMANAC_ENTRY = FloralWarfare.fwId("almanac_entry");
    public static final ResourceLocation STATUS_EFFECT = FloralWarfare.fwId("status_effect");

    @SubscribeEvent
    public static void customRegistry(NewRegistryEvent event) {
        event.create(new RegistryBuilder<Personality>().setName(PERSONALITY));
        event.create(new RegistryBuilder<RaidGroup>().setName(GARDEN_RAID_ENTRY));
        event.create(new RegistryBuilder<PlantFamily>().setName(PLANT_FAMILY));
        event.create(new RegistryBuilder<PlantTileType>().setName(TILE_TYPE));
        event.create(new RegistryBuilder<AbstractAlmanacEntry>().setName(ALMANAC_ENTRY));
        event.create(new RegistryBuilder<BuffStatus>().setName(STATUS_EFFECT));
    }

//    @SubscribeEvent
//    public static void customDataRegistry(DataPackRegistryEvent.NewRegistry event) {
//        event.dataPackRegistry(Keys.SPROUT_POOL, SproutPool.CODEC, SproutPool.CODEC);
//    }

//    public static IForgeRegistry<Personality> PERSONALITIES = RegistryManager.ACTIVE.getRegistry(Keys.PERSONALITY);
//    public static IForgeRegistry<RaidGroup> RAID_GROUPS = RegistryManager.ACTIVE.getRegistry(Keys.GARDEN_RAID_ENTRY);
//    public static IForgeRegistry<PlantFamily> PLANT_FAMILIES = RegistryManager.ACTIVE.getRegistry(Keys.PLANT_FAMILY);
//    public static IForgeRegistry<PlantTileType> PLANT_TILE_TYPES = RegistryManager.ACTIVE.getRegistry(Keys.TILE_TYPE);
//    public static IForgeRegistry<AbstractAlmanacEntry> ALMANAC_ENTRIES = RegistryManager.ACTIVE.getRegistry(Keys.ALMANAC_ENTRY);
//    public static IForgeRegistry<BuffStatus> STATUS_EFFECTS = RegistryManager.ACTIVE.getRegistry(Keys.STATUS_EFFECT);
//    public static final IForgeRegistry<BuffStatus> STATUS_EFFECTS = DeferredRegister.create();

    public static IForgeRegistry<Personality> personalities() { return RegistryManager.ACTIVE.getRegistry(Keys.PERSONALITY); }
    public static IForgeRegistry<RaidGroup> raidGroups() { return RegistryManager.ACTIVE.getRegistry(Keys.GARDEN_RAID_ENTRY); }
    public static IForgeRegistry<PlantFamily> plantFamilies() { return RegistryManager.ACTIVE.getRegistry(Keys.PLANT_FAMILY); }
    public static IForgeRegistry<PlantTileType> plantTileTypes() { return RegistryManager.ACTIVE.getRegistry(Keys.TILE_TYPE); }
    public static IForgeRegistry<AbstractAlmanacEntry> almanacEntries() { return RegistryManager.ACTIVE.getRegistry(Keys.ALMANAC_ENTRY); }
    public static IForgeRegistry<BuffStatus> statusEffects() { return RegistryManager.ACTIVE.getRegistry(Keys.STATUS_EFFECT); }

    public static class Keys {
        public static final ResourceKey<Registry<Personality>> PERSONALITY = ResourceKey.createRegistryKey(FWRegistries.PERSONALITY);
        public static final ResourceKey<Registry<RaidGroup>> GARDEN_RAID_ENTRY = ResourceKey.createRegistryKey(FWRegistries.GARDEN_RAID_ENTRY);
//        public static final ResourceKey<Registry<SproutPool>> SPROUT_POOL = ResourceKey.createRegistryKey(FWRegistries.SPROUT_POOL);
        public static final ResourceKey<Registry<PlantFamily>> PLANT_FAMILY = ResourceKey.createRegistryKey(FWRegistries.PLANT_FAMILY);
        public static final ResourceKey<Registry<PlantTileType>> TILE_TYPE = ResourceKey.createRegistryKey(FWRegistries.TILE_TYPE);
        public static final ResourceKey<Registry<AbstractAlmanacEntry>> ALMANAC_ENTRY = ResourceKey.createRegistryKey(FWRegistries.ALMANAC_ENTRY);
        public static final ResourceKey<Registry<BuffStatus>> STATUS_EFFECT = ResourceKey.createRegistryKey(FWRegistries.STATUS_EFFECT);

        private static void init() { }
    }

    private static void init() {
        Keys.init();
    }
}
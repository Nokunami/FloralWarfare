package nokunami.floral_warfare.common.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DataPackRegistryEvent;
import net.minecraftforge.registries.NewRegistryEvent;
import net.minecraftforge.registries.RegistryBuilder;
import nokunami.floral_warfare.common.almanac.AbstractAlmanacEntry;
import nokunami.floral_warfare.common.almanac.AlmanacHelper;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.entity.plants.PlantTileType;
import nokunami.floral_warfare.common.entity.plants.sprout.SproutPool;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.id;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWCustomRegistries {
    public static final ResourceLocation PERSONALITY_RL = id("personality");
    public static final ResourceKey<Registry<Personality>> PERSONALITY_KEY = ResourceKey.createRegistryKey(PERSONALITY_RL);

    public static final ResourceLocation GARDEN_RAID_ENTRY_RL = id("garden_raid_entry");
    public static final ResourceKey<Registry<RaidGroup>> GARDEN_RAID_ENTRY_KEY = ResourceKey.createRegistryKey(GARDEN_RAID_ENTRY_RL);

//    public static final ResourceLocation SPROUT_POOL_RL = id("sprout_pool");
//    public static final ResourceKey<Registry<SproutPool>> SPROUT_POOL_KEY = ResourceKey.createRegistryKey(SPROUT_POOL_RL);

    public static final ResourceLocation PLANT_FAMILY = id("plant_family");
    public static final ResourceKey<Registry<PlantFamily>> PLANT_FAMILY_KEY = ResourceKey.createRegistryKey(PLANT_FAMILY);

    public static final ResourceLocation TILE_TYPE = id("tile_type");
    public static final ResourceKey<Registry<PlantTileType>> TILE_TYPE_KEY = ResourceKey.createRegistryKey(TILE_TYPE);

    public static final ResourceLocation ALMANAC_ENTRY = id("almanac_entry");
    public static final ResourceKey<Registry<AbstractAlmanacEntry>> ALMANAC_ENTRY_KEY = ResourceKey.createRegistryKey(ALMANAC_ENTRY);

    @SubscribeEvent
    public static void customRegistry(NewRegistryEvent event) {
        event.create(new RegistryBuilder<Personality>().setName(PERSONALITY_RL));
        event.create(new RegistryBuilder<RaidGroup>().setName(GARDEN_RAID_ENTRY_RL));
        event.create(new RegistryBuilder<PlantFamily>().setName(PLANT_FAMILY));
        event.create(new RegistryBuilder<PlantTileType>().setName(TILE_TYPE));
        event.create(new RegistryBuilder<AbstractAlmanacEntry>().setName(ALMANAC_ENTRY));
    }

//    @SubscribeEvent
//    public static void customDataRegistry(DataPackRegistryEvent.NewRegistry event) {
//        event.dataPackRegistry(SPROUT_POOL_KEY, SproutPool.CODEC);
//    }
}
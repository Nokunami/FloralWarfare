package nokunami.floral_warfare.common.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegistryManager;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.almanac.AbstractAlmanacEntry;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.entity.plants.PlantFamily;
import nokunami.floral_warfare.common.entity.plants.PlantTileType;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;
import nokunami.floral_warfare.common.gardenOps.rewrite.RaidReward;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;
import nokunami.floral_warfare.common.plantCommands.PlantCommand;
import nokunami.floral_warfare.common.statusBuff.BuffStatus;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@EventBusSubscriber(modid = FWID)
public class FWRegistries {

    public static final ResourceLocation PERSONALITY = FloralWarfare.fwId("personality");
    public static final ResourceLocation GARDEN_RAID_ENTRY = FloralWarfare.fwId("garden_raid_entry");
    public static final ResourceLocation PLANT_FAMILY = FloralWarfare.fwId("plant_family");
    public static final ResourceLocation TILE_TYPE = FloralWarfare.fwId("tile_type");
    public static final ResourceLocation ALMANAC_ENTRY = FloralWarfare.fwId("almanac_entry");
    public static final ResourceLocation STATUS_EFFECT = FloralWarfare.fwId("status_effect");
    public static final ResourceLocation RAID_OBJECTIVE = FloralWarfare.fwId("raid_objective");
    public static final ResourceLocation RAID_REWARD = FloralWarfare.fwId("raid_reward");
    public static final ResourceLocation PLANT_COMMAND = FloralWarfare.fwId("plant_command");

//    @SubscribeEvent
//    public static void customRegistry(NewRegistryEvent event) {
//        event.create(new RegistryBuilder<Personality>().setName(PERSONALITY));
//        event.create(new RegistryBuilder<RaidGroup>().setName(GARDEN_RAID_ENTRY));
//        event.create(new RegistryBuilder<PlantFamily>().setName(PLANT_FAMILY));
//        event.create(new RegistryBuilder<PlantTileType>().setName(TILE_TYPE));
//        event.create(new RegistryBuilder<AbstractAlmanacEntry>().setName(ALMANAC_ENTRY));
//        event.create(new RegistryBuilder<BuffStatus>().setName(STATUS_EFFECT));
//        event.create(new RegistryBuilder<RaidObjective>().setName(RAID_OBJECTIVE));
//        event.create(new RegistryBuilder<RaidReward>().setName(RAID_REWARD));
//        event.create(new RegistryBuilder<PlantCommand>().setName(PLANT_COMMAND));
//    }

//    public static final Registry<Personality> PERSONALITIES = new RegistryBuilder<>(Keys.PERSONALITY).sync(true).create();
//    public static final Registry<RaidGroup> RAID_GROUPS = new RegistryBuilder<>(Keys.GARDEN_RAID_ENTRY).sync(true).create();
//    public static final Registry<PlantFamily> PLANT_FAMILIES = new RegistryBuilder<>(Keys.PLANT_FAMILY).sync(true).create();
//    public static final Registry<PlantTileType> PERSONALITIES = new RegistryBuilder<>(Keys.PERSONALITY).sync(true).create();
//    public static final Registry<Abs> PERSONALITIES = new RegistryBuilder<>(Keys.PERSONALITY).sync(true).create();
//    public static final Registry<Personality> PERSONALITIES = new RegistryBuilder<>(Keys.PERSONALITY).sync(true).create();
//    public static final Registry<Personality> PERSONALITIES = new RegistryBuilder<>(Keys.PERSONALITY).sync(true).create();
//    public static final Registry<Personality> PERSONALITIES = new RegistryBuilder<>(Keys.PERSONALITY).sync(true).create();

    public static IForgeRegistry<Personality> personalities() { return RegistryManager.ACTIVE.getRegistry(Keys.PERSONALITY); }
//    public static IForgeRegistry<RaidGroup> raidGroups() { return RegistryManager.ACTIVE.getRegistry(Keys.GARDEN_RAID_ENTRY); }
//    public static IForgeRegistry<PlantFamily> plantFamilies() { return RegistryManager.ACTIVE.getRegistry(Keys.PLANT_FAMILY); }
//    public static IForgeRegistry<PlantTileType> plantTileTypes() { return RegistryManager.ACTIVE.getRegistry(Keys.TILE_TYPE); }
//    public static IForgeRegistry<AbstractAlmanacEntry> almanacEntries() { return RegistryManager.ACTIVE.getRegistry(Keys.ALMANAC_ENTRY); }
    public static IForgeRegistry<BuffStatus> statusEffects() { return RegistryManager.ACTIVE.getRegistry(Keys.STATUS_EFFECT); }
//    public static IForgeRegistry<RaidObjective> raidObjective() { return RegistryManager.ACTIVE.getRegistry(Keys.RAID_OBJECTIVE); }
//    public static IForgeRegistry<RaidReward> raidReward() { return RegistryManager.ACTIVE.getRegistry(Keys.RAID_REWARD); }
//    public static IForgeRegistry<PlantCommand> plantCommands() { return RegistryManager.ACTIVE.getRegistry(Keys.PLANT_COMMAND); }

    public static class Keys {
        public static final ResourceKey<Registry<Personality>> PERSONALITY = ResourceKey.createRegistryKey(FWRegistries.PERSONALITY);
        public static final ResourceKey<Registry<RaidGroup>> GARDEN_RAID_ENTRY = ResourceKey.createRegistryKey(FWRegistries.GARDEN_RAID_ENTRY);
        public static final ResourceKey<Registry<PlantFamily>> PLANT_FAMILY = ResourceKey.createRegistryKey(FWRegistries.PLANT_FAMILY);
        public static final ResourceKey<Registry<PlantTileType>> TILE_TYPE = ResourceKey.createRegistryKey(FWRegistries.TILE_TYPE);
        public static final ResourceKey<Registry<AbstractAlmanacEntry>> ALMANAC_ENTRY = ResourceKey.createRegistryKey(FWRegistries.ALMANAC_ENTRY);
        public static final ResourceKey<Registry<BuffStatus>> STATUS_EFFECT = ResourceKey.createRegistryKey(FWRegistries.STATUS_EFFECT);
        public static final ResourceKey<Registry<RaidObjective>> RAID_OBJECTIVE = ResourceKey.createRegistryKey(FWRegistries.RAID_OBJECTIVE);
        public static final ResourceKey<Registry<RaidReward>> RAID_REWARD = ResourceKey.createRegistryKey(FWRegistries.RAID_OBJECTIVE);
        public static final ResourceKey<Registry<PlantCommand>> PLANT_COMMAND = ResourceKey.createRegistryKey(FWRegistries.PLANT_COMMAND);
    }
}
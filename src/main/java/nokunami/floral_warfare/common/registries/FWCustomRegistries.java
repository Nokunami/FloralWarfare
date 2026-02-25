package nokunami.floral_warfare.common.registries;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.NewRegistryEvent;
import net.minecraftforge.registries.RegistryBuilder;
import nokunami.floral_warfare.common.entity.Personality;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.id;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWCustomRegistries {
    public static final ResourceLocation PERSONALITY_RL = id("personality");
    public static final ResourceKey<Registry<Personality>> PERSONALITY_KEY = ResourceKey.createRegistryKey(PERSONALITY_RL);
    public static final ResourceLocation GARDEN_RAID_ENTRY_RL = id("garden_raid_entry");
    public static final ResourceKey<Registry<RaidGroup>> GARDEN_RAID_ENTRY_KEY = ResourceKey.createRegistryKey(GARDEN_RAID_ENTRY_RL);

    @SubscribeEvent
    public static void customRegistry(NewRegistryEvent event) {
        event.create(new RegistryBuilder<Personality>().setName(PERSONALITY_RL));
        event.create(new RegistryBuilder<RaidGroup>().setName(GARDEN_RAID_ENTRY_RL));
    }
}

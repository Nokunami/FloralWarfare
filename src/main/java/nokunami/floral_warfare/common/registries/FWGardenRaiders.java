package nokunami.floral_warfare.common.registries;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.gardenOps.raidGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.BrowncoatRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWCustomRegistries.GARDEN_RAID_ENTRY_RL;

public class FWGardenRaiders {

    public static final DeferredRegister<RaidGroup> RAID_GROUP = DeferredRegister.create(GARDEN_RAID_ENTRY_RL, FWID);

    public static RegistryObject<RaidGroup> TEST = RAID_GROUP.register("test_group",
            () -> new RaidGroup()
                    .add(new AbstractRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT::get, 6, 0))
                    .add(new BrowncoatRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT::get, 14, 1, FWItems.ZombieItems.SAFETY_CONE))
                    .add(new BrowncoatRaiderInstance(FWEntityTypes.Zombies.BROWN_COAT::get, 30, 5, FWItems.ZombieItems.STAINED_BUCKET))
//                    .add(new AbstractRaiderInstance(FWEntityTypes.BROWN_COAT::get, 6))
    );

    public static void register(IEventBus eventBus) { RAID_GROUP.register(eventBus); }
}

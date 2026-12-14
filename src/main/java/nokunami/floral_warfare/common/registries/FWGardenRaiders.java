package nokunami.floral_warfare.common.registries;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.gardenOps.raidGroup.DefaultRaiderInstances;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWRegistries.GARDEN_RAID_ENTRY;

public class FWGardenRaiders {

    public static final DeferredRegister<RaidGroup> RAID_GROUP = DeferredRegister.create(GARDEN_RAID_ENTRY, FWID);

    public static DeferredHolder<RaidGroup, RaidGroup> TEST = RAID_GROUP.register("test_group",
            () -> new RaidGroup()
                    .add(DefaultRaiderInstances.BROWNCOAT)
                    .add(DefaultRaiderInstances.CONEHEAD)
                    .add(DefaultRaiderInstances.BROWNCOAT)
//                    .add(new AbstractRaiderInstance(FWEntityTypes.BROWN_COAT::get, 6))
    );

    public static void register(IEventBus eventBus) { RAID_GROUP.register(eventBus); }
}

package nokunami.floral_warfare.common.registries;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.gardenOps.raidGroup.AbstractRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.BrowncoatRaiderInstance;
import nokunami.floral_warfare.common.gardenOps.raidGroup.DefaultRaiderInstances;
import nokunami.floral_warfare.common.gardenOps.raidGroup.RaidGroup;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.common.registries.FWRegistries.GARDEN_RAID_ENTRY;

public class FWGardenRaiders {

    public static final DeferredRegister<RaidGroup> RAID_GROUP = DeferredRegister.create(GARDEN_RAID_ENTRY, FWID);

    public static RegistryObject<RaidGroup> TEST = RAID_GROUP.register("test_group",
            () -> new RaidGroup()
                    .add(DefaultRaiderInstances.BROWNCOAT)
                    .add(DefaultRaiderInstances.CONEHEAD)
                    .add(DefaultRaiderInstances.BROWNCOAT)
//                    .add(new AbstractRaiderInstance(FWEntityTypes.BROWN_COAT::get, 6))
    );

    public static void register(IEventBus eventBus) { RAID_GROUP.register(eventBus); }
}

package nokunami.floral_warfare.common.registries;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.ZenBeaconRaidObjective;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWRaidObjectives {

    public static final DeferredRegister<RaidObjective> RAID_OBJECTIVE = DeferredRegister.create(FWRegistries.RAID_OBJECTIVE, FWID);

    public static final RegistryObject<RaidObjective> BEACON_ZEN = RAID_OBJECTIVE.register("beacon_zen", ZenBeaconRaidObjective::new);

    public static void register(IEventBus eventBus) { RAID_OBJECTIVE.register(eventBus); }
}

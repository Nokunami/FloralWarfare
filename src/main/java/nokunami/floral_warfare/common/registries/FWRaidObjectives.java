package nokunami.floral_warfare.common.registries;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.RaidObjective;
import nokunami.floral_warfare.common.gardenOps.rewrite.raidObjective.ZenBeaconRaidObjective;

import static nokunami.floral_warfare.FloralWarfare.FWID;

public class FWRaidObjectives {

    public static final DeferredRegister<RaidObjective> RAID_OBJECTIVE = DeferredRegister.create(FWRegistries.RAID_OBJECTIVE, FWID);

    public static final DeferredHolder<RaidObjective, RaidObjective> BEACON_ZEN = RAID_OBJECTIVE.register("beacon_zen", ZenBeaconRaidObjective::new);

    public static void register(IEventBus eventBus) { RAID_OBJECTIVE.register(eventBus); }
}

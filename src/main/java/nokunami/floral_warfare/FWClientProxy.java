package nokunami.floral_warfare;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.client.FWClientItemExtensions;
import nokunami.floral_warfare.client.events.ClientGardenRaidInfo;
import nokunami.floral_warfare.client.events.RaidBarEvents;

import java.util.UUID;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@Mod.EventBusSubscriber(modid = FWID, value = Dist.CLIENT)
public class FWClientProxy extends FWCommonProxy {

    @Override public Object getCustomItemRenderer() { return new FWClientItemExtensions(); }

    @Override public void addBossBar(UUID id, ClientGardenRaidInfo raidInfo) { RaidBarEvents.addBossBar(id, raidInfo); }
    @Override public void removeBossBar(UUID id) { RaidBarEvents.removeBossBar(id); }
}
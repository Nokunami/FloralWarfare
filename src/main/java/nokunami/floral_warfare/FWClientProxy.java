package nokunami.floral_warfare;

import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.client.FWClientItemExtensions;
import nokunami.floral_warfare.client.events.RaidBarEvents;

import java.util.UUID;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@Mod.EventBusSubscriber(modid = FWID, value = Dist.CLIENT)
public class FWClientProxy extends FWCommonProxy {

    @Override public Object getCustomItemRenderer() { return new FWClientItemExtensions(); }

    @Override
    public void addBossBar(UUID id, Mob mob) { RaidBarEvents.addBossBar(id, mob); }
    @Override
    public void removeBossBar(UUID id, Mob mob) { RaidBarEvents.removeBossBar(id, mob); }
}
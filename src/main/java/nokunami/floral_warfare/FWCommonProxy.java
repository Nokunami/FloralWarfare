package nokunami.floral_warfare;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.common.Mod;
import nokunami.floral_warfare.client.events.ClientGardenRaidInfo;

import javax.annotation.Nullable;
import java.util.UUID;

import static nokunami.floral_warfare.FloralWarfare.FWID;

@Mod.EventBusSubscriber(modid = FWID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class FWCommonProxy {

    public FWCommonProxy() { }

    public void clientInit() { }

    @Nullable public Player getPlayer() { return null; }

    @Nullable public Level getLevel() { return null; }

    public Object getCustomItemRenderer() { return null; }

    public Object getPlantCosmetic() { return null; }

    // Credits: Polarice3's Goety mod
    // https://github.com/Polarice3/Goety-2/blob/1.20/src/main/java/com/Polarice3/Goety/init/ModProxy.java
    public void addBossBar(UUID id, ClientGardenRaidInfo raidInfo) { }
    public void removeBossBar(UUID id) { }
}
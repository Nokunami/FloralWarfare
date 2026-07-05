package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.events.ClientGardenRaidInfo;

import java.util.UUID;
import java.util.function.Supplier;

// Credits: Polarice3's Goety mod
// https://github.com/Polarice3/Goety-2/blob/1.20/src/main/java/com/Polarice3/Goety/common/network/server/SUpdateBossBar.java
public class RaidBarUpdateS2CPacket {
    private final UUID bar;
    private final boolean remove;
    private final ClientGardenRaidInfo info;

    public RaidBarUpdateS2CPacket(UUID barUUID, boolean removeBar, ClientGardenRaidInfo raidInfo) {
        bar = barUUID;
        info = raidInfo;
        remove = removeBar;
    }

    public RaidBarUpdateS2CPacket(FriendlyByteBuf buf) {
        bar = buf.readUUID();
        remove = buf.readBoolean();
        info = ClientGardenRaidInfo.readBuffer(buf);
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(bar);
        buf.writeBoolean(remove);
        ClientGardenRaidInfo.toBytes(buf, info);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Player player = ctx.get().getSender();
            if (ctx.get().getDirection().getReceptionSide() == LogicalSide.CLIENT) {
                player = Minecraft.getInstance().player;
            }
            if (player != null) {
//                Entity entity = player.level().getEntity(boss);
//                if (entity instanceof Mob mob) {
//                }
                if (remove) FloralWarfare.PROXY.removeBossBar(bar);
                else FloralWarfare.PROXY.addBossBar(bar, info);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
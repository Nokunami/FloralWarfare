package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.FloralWarfare;

import java.util.UUID;
import java.util.function.Supplier;

// Credits: Polarice3's Goety mod
// https://github.com/Polarice3/Goety-2/blob/1.20/src/main/java/com/Polarice3/Goety/common/network/server/SUpdateBossBar.java
public class RaidBarUpdateS2CPacket {
    private final UUID bar;
    private final int boss;
    private final boolean remove;

    public RaidBarUpdateS2CPacket(UUID barUUID, int id, boolean removeBar) {
        bar = barUUID;
        boss = id;
        remove = removeBar;
    }

    public RaidBarUpdateS2CPacket(FriendlyByteBuf buf) {
        bar = buf.readUUID();
        boss = buf.readInt();
        remove = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(bar);
        buf.writeInt(boss);
        buf.writeBoolean(remove);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Player player = ctx.get().getSender();
            if (ctx.get().getDirection().getReceptionSide() == LogicalSide.CLIENT) {
                player = Minecraft.getInstance().player;
            }
            if (player != null) {
                Entity entity = player.level().getEntity(boss);
                if (entity instanceof Mob mob) {
                    if (remove) FloralWarfare.PROXY.removeBossBar(bar, mob);
                    else FloralWarfare.PROXY.addBossBar(bar, mob);
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
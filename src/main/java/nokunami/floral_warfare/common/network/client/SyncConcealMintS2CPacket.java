package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;

import java.util.function.Supplier;

public class SyncConcealMintS2CPacket {
    int entityId;
    boolean powered;
//    boolean provider;

    public SyncConcealMintS2CPacket(ConcealMintPowered data) {
        entityId = data.getEntity().getId();
        powered = data.isEmpowered();
//        provider = data.isPowerProvider();
    }

    public SyncConcealMintS2CPacket(FriendlyByteBuf buf) {
        entityId = buf.readInt();
        powered = buf.readBoolean();
//        provider = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeBoolean(powered);
//        buf.writeBoolean(provider);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var mc = Minecraft.getInstance();
            var level = mc.level;
            if (level != null) {
                var entity = level.getEntity(entityId);
                var concealMint = ConcealMintPowered.instance(entity);
                if (concealMint != null) {
                    concealMint.setEmpowered(powered);
//                    concealMint.shouldProvidePower(provider);
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}

package nokunami.floral_warfare.common.network.server;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.api.common.IAlmanacHoverInfo;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.GatherAlmanacToolTipS2CPacket;
import org.apache.commons.compress.utils.Lists;

import java.util.List;
import java.util.function.Supplier;

public class GatherAlmanacToolTipC2SPacket {
    int almanacHitResult;

    public GatherAlmanacToolTipC2SPacket(Entity entity) { almanacHitResult = entity.getId(); }

    public GatherAlmanacToolTipC2SPacket(FriendlyByteBuf buf) { almanacHitResult = buf.readInt(); }

    public void toBytes(FriendlyByteBuf buf) { buf.writeInt(almanacHitResult); }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            if (player != null) {
                var level = player.level();
                var entity = level.getEntity(almanacHitResult);
                List<AlmanacText> almanacTexts = Lists.newArrayList();
                if (entity instanceof IAlmanacHoverInfo info) {
                    info.displayInfo(player, almanacTexts);
                    almanacTexts.removeIf(almanacText -> almanacText.isAdminOnly() && !player.isCreative());
                    almanacTexts.removeIf(almanacText -> almanacText.isSecondaryUsed() && !player.isSecondaryUseActive());
                    FWNet.sendToClient(player, new GatherAlmanacToolTipS2CPacket(almanacTexts));
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
package nokunami.floral_warfare.common.network.server;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.FWHooks;
import nokunami.floral_warfare.client.AlmanacTooltips;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;
import nokunami.floral_warfare.common.almanac.TextStyles;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.GatherAlmanacToolTipS2CPacket;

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
//                List<Component> almanacTexts = Lists.newArrayList();
//                List<AlmanacComponent> almanacTexts = Lists.newArrayList();
                AlmanacTexts almanacTexts = new AlmanacTexts(TextStyles.BROWN);
                var event = FWHooks.onGatherAlmanacTooltips(entity, player, almanacTexts);
                AlmanacTooltips.defaultPlantTooltips(event);
                if (event.isCanceled()) return;
                almanacTexts = event.getAlmanacTexts();
                FWNet.sendToClient(player, new GatherAlmanacToolTipS2CPacket(almanacTexts));

//                if (entity instanceof IAlmanacHoverInfo info) {
//                    info.displayInfo(player, almanacTexts);
////                    almanacTexts.removeIf(almanacText -> almanacText.isAdminOnly() && !player.isCreative());
////                    almanacTexts.removeIf(almanacText -> almanacText.isSecondaryUsed() && !player.isSecondaryUseActive());
//                    FWNet.sendToClient(player, new GatherAlmanacToolTipS2CPacket(almanacTexts));
//                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
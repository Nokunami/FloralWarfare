package nokunami.floral_warfare.common.network.server;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.api.common.IAlmanacHoverInfo;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.common.network.FWNet;
import nokunami.floral_warfare.common.network.client.GatherAlmanacToolTipS2CPacket;
import org.apache.commons.compress.utils.Lists;

import java.util.List;
import java.util.function.Supplier;

//public class GatherBlockEntityAlmanacToolTipC2SPacket {
//    BlockPos pos;
//
//    public GatherBlockEntityAlmanacToolTipC2SPacket(BlockPos blockPos) { pos = blockPos; }
//
//    public GatherBlockEntityAlmanacToolTipC2SPacket(FriendlyByteBuf buf) { pos = buf.readBlockPos(); }
//
//    public void toBytes(FriendlyByteBuf buf) { buf.writeBlockPos(pos); }
//
//    public void handle(Supplier<NetworkEvent.Context> ctx) {
//        ctx.get().enqueueWork(() -> {
//            var player = ctx.get().getSender();
//            if (player != null) {
//                var level = player.level();
//                var blockEntity = level.getBlockEntity(pos);
//                List<AlmanacText> almanacTexts = Lists.newArrayList();
//                if (blockEntity instanceof IAlmanacHoverInfo info) {
//                    info.displayInfo(player, almanacTexts);
//                    almanacTexts.removeIf(almanacText -> almanacText.isAdminOnly() && !player.isCreative());
//                    almanacTexts.removeIf(almanacText -> almanacText.isSecondaryUsed() && !player.isSecondaryUseActive());
//                    FWNet.sendToClient(player, new GatherAlmanacToolTipS2CPacket(almanacTexts, true));
//                } else
//                    FWNet.sendToClient(player, new GatherAlmanacToolTipS2CPacket(almanacTexts, false));
//            }
//        });
//        ctx.get().setPacketHandled(true);
//    }
//}
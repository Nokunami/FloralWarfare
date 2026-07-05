package nokunami.floral_warfare.common.network.client;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.client.gui.screens.AlmanacTooltipOverlay;

import java.util.List;
import java.util.function.Supplier;

public class GatherAlmanacToolTipS2CPacket {
    List<AlmanacText> almanacTexts;

    public GatherAlmanacToolTipS2CPacket(List<AlmanacText> tooltips) { almanacTexts = tooltips; }

    public GatherAlmanacToolTipS2CPacket(FriendlyByteBuf buf) { almanacTexts = AlmanacText.readBuffer(buf); }

    public void toBytes(FriendlyByteBuf buf) { buf.writeCollection(almanacTexts, AlmanacText::writeToBytes); }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            AlmanacTooltipOverlay.almanacTextList = almanacTexts;
        });
        ctx.get().setPacketHandled(true);
    }
}
package nokunami.floral_warfare.common.network.client;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.client.gui.screens.AlmanacText;
import nokunami.floral_warfare.client.gui.screens.AlmanacTooltipOverlay;
import nokunami.floral_warfare.common.almanac.AlmanacTexts;

import java.util.List;
import java.util.function.Supplier;

public class GatherAlmanacToolTipS2CPacket {
//    List<Component> almanacTexts;
    AlmanacTexts almanacTexts;

    //    public GatherAlmanacToolTipS2CPacket(List<Component> tooltips) { almanacTexts = tooltips; }
    public GatherAlmanacToolTipS2CPacket(AlmanacTexts texts) { almanacTexts = texts; }

    public GatherAlmanacToolTipS2CPacket(FriendlyByteBuf buf) {
//        almanacTexts = AlmanacText.readBuffer(buf);
//        almanacTexts = buf.readList(FriendlyByteBuf::readComponent);
        almanacTexts = new AlmanacTexts(buf);
    }
    public void toBytes(FriendlyByteBuf buf) {
//        buf.writeCollection(almanacTexts, AlmanacText::writeToBytes);
//        buf.writeCollection(almanacTexts, this::writeToBytes);
        AlmanacTexts.writeToBytes(almanacTexts, buf);
    }

//    public void writeToBytes(FriendlyByteBuf buf, Component text) {
////        buf.writeNullable(text, (buf2, component) -> buf2.writeComponent(ComponentUtils.fromMessage(component)));
//        buf.writeComponent(text);
//    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> AlmanacTooltipOverlay.almanacTexts = almanacTexts);
        ctx.get().setPacketHandled(true);
    }
}
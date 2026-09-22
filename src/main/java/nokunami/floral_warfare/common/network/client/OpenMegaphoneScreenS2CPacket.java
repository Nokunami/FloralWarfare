package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.client.gui.screens.ModifyPlantMegaphoneScreen;
import nokunami.floral_warfare.client.inventory.screen.AlmanacScreen;

import java.util.function.Supplier;

public class OpenMegaphoneScreenS2CPacket {

    public OpenMegaphoneScreenS2CPacket() { }

    public OpenMegaphoneScreenS2CPacket(FriendlyByteBuf buf) { }
    public void toBytes(FriendlyByteBuf buf) { }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                Minecraft.getInstance().setScreen(new ModifyPlantMegaphoneScreen());
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
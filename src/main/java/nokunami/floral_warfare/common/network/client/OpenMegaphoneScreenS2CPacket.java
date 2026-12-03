package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.gui.screens.ModifyPlantMegaphoneScreen;

import java.util.function.Supplier;

public class OpenMegaphoneScreenS2CPacket {

    public OpenMegaphoneScreenS2CPacket() { }

    public OpenMegaphoneScreenS2CPacket(FriendlyByteBuf buf) { }
    public void toBytes(FriendlyByteBuf buf) { }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(this::openScreen);
        ctx.get().setPacketHandled(true);
    }

    @OnlyIn(Dist.CLIENT)
    public void openScreen() {
        Player player = FloralWarfare.PROXY.getPlayer();
        if (player != null)
            Minecraft.getInstance().setScreen(new ModifyPlantMegaphoneScreen());
    }
}
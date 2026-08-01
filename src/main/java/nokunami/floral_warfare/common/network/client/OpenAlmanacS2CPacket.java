package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.client.inventory.screen.AlmanacScreen;

import java.util.function.Supplier;

public class OpenAlmanacS2CPacket {
//    int id;
//    int size;
//    int entityId;

    public OpenAlmanacS2CPacket() {
//        this.id = id;
//        this.size = size;
//        this.entityId = entityId;
    }

    public OpenAlmanacS2CPacket(FriendlyByteBuf buf) {
//        id = buf.readUnsignedByte();
//        size = buf.readVarInt();
//        entityId = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
//        buf.writeByte(id);
//        buf.writeVarInt(size);
//        buf.writeInt(entityId);
    }

    public boolean handle(Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(this::openInventory);
        return true;
    }

//    @OnlyIn(Dist.CLIENT)
    public void openInventory() {
        Player player = Minecraft.getInstance().player;
        if (player != null) {
            Minecraft.getInstance().setScreen(new AlmanacScreen());
        }
    }
}

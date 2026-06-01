package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;

import java.util.function.Supplier;

public class PlantHidingS2CPacket {
    int entityId;
    boolean isHiding;

    public PlantHidingS2CPacket(Entity hidingEntity, boolean hiding) {
        entityId = hidingEntity.getId();
        isHiding = hiding;
    }

    public PlantHidingS2CPacket(FriendlyByteBuf buf) {
        entityId = buf.readInt();
        isHiding = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeBoolean(isHiding);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
//            var player = ctx.get().getSender();
//            if (player != null) {
//                var hidingEntity = player.level().getEntity(entityId);
//                PlantHiding.instance(hidingEntity).shouldHide(isHiding);
//            }
            var level = Minecraft.getInstance().level;
            if (level != null) {
                var hidingEntity = level.getEntity(entityId);
                PlantHiding.instance(hidingEntity).shouldHide(isHiding);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
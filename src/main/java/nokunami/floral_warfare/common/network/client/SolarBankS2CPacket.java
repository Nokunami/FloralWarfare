package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.common.capability.solarPower.SolarBank;

import java.util.function.Supplier;

public class SolarBankS2CPacket {
    int entityId;
    int solar;

    public SolarBankS2CPacket(Entity hidingEntity, int solarPower) {
        entityId = hidingEntity.getId();
        solar = solarPower;
    }

    public SolarBankS2CPacket(FriendlyByteBuf buf) {
        entityId = buf.readInt();
        solar = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeInt(solar);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var level = Minecraft.getInstance().level;
            if (level != null) {
                var hidingEntity = level.getEntity(entityId);
                SolarBank.instance(hidingEntity).setSolarBank(solar);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
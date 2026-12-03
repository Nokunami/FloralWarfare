package nokunami.floral_warfare.common.network.client;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.common.capability.statusEffects.BuffStatusData;

import java.util.function.Supplier;

public class BuffStatusSyncS2CPacket {
    private final int entityId;
    private final CompoundTag data;

    public BuffStatusSyncS2CPacket(int entityId, CompoundTag data) {
        this.entityId = entityId;
        this.data = data;
    }

    public BuffStatusSyncS2CPacket(FriendlyByteBuf buf) {
        entityId = buf.readInt();
        data = buf.readNbt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(entityId);
        buf.writeNbt(data);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            Level level = FloralWarfare.PROXY.getLevel();
            if (level == null) return;
            Entity entity = level.getEntity(entityId);
            if (entity instanceof LivingEntity living) {
                var buffStatusData = BuffStatusData.statusData(living);
                buffStatusData.load(data); // client-side apply
            }
        });
        ctx.get().setPacketHandled(true);
    }
}

package nokunami.floral_warfare.common.network.client;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class HandleTakeSunS2CPacket {
    int playerId;
    int orbId;
    int count;
//    int entityId;

    public HandleTakeSunS2CPacket(int pId, int oId, int orbCount) {
        playerId = pId;
        orbId = oId;
        count = orbCount;
//        this.entityId = entityId;
    }

    public HandleTakeSunS2CPacket(FriendlyByteBuf buf) {
        playerId = buf.readInt();
        orbId = buf.readInt();
        count = buf.readInt();
//        entityId = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(playerId);
        buf.writeInt(orbId);
        buf.writeInt(count);
//        buf.writeInt(entityId);
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
//        ctx.get().enqueueWork(this::openInventory);
        ctx.get().setPacketHandled(true);
    }

//    @OnlyIn(Dist.CLIENT)
//    public void openInventory() {
//        var mc = Minecraft.getInstance();
//        var level = FloralWarfare.PROXY.getLevel();
//        if (level instanceof ClientLevel clientLevel) {
//            var random = level.random;
//            Entity entity = level.getEntity(orbId);
//            LivingEntity livingentity = (LivingEntity) level.getEntity(playerId);
//            if (livingentity == null) livingentity = FloralWarfare.PROXY.getPlayer();
//
//            if (entity != null && livingentity != null) {
//                mc.particleEngine.add(new ItemPickupParticle(mc.getEntityRenderDispatcher(), mc.renderBuffers(), clientLevel, entity, livingentity));
//                if (entity instanceof AbstractSunOrb orb && orb.getCount() <= 1) {
//                    clientLevel.removeEntity(orbId, Entity.RemovalReason.DISCARDED);
//                }
////                if (entity instanceof ItemEntity) {
////                    ItemEntity itementity = (ItemEntity)entity;
////                    ItemStack itemstack = itementity.getItem();
////                    if (!itemstack.isEmpty()) {
////                        itemstack.shrink(pPacket.getAmount());
////                    }
////
////                    if (itemstack.isEmpty()) {
////                        level.removeEntity(pPacket.getItemId(), Entity.RemovalReason.DISCARDED);
////                    }
////                } else if (!(entity instanceof ExperienceOrb)) {
////                    level.removeEntity(pPacket.getItemId(), Entity.RemovalReason.DISCARDED);
////                }
//            }
//        }
//    }
}

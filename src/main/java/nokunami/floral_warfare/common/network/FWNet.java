package nokunami.floral_warfare.common.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import nokunami.floral_warfare.common.network.client.*;
import nokunami.floral_warfare.common.network.server.GatherAlmanacToolTipC2SPacket;

import java.util.Optional;

import static nokunami.floral_warfare.FloralWarfare.FWID;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class FWNet {
    public static SimpleChannel INSTANCE;
    private static int id = 0;

    static int netId() { return id++; }

    public static void setup() {
        INSTANCE = NetworkRegistry.newSimpleChannel(fwId(FWID, "channel"), () -> "1.0", s -> true, s -> true);

        INSTANCE.registerMessage(netId(), ParticleS2CPacket.class, ParticleS2CPacket::toBytes, ParticleS2CPacket::new, ParticleS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), RaidBarUpdateS2CPacket.class, RaidBarUpdateS2CPacket::toBytes, RaidBarUpdateS2CPacket::new, RaidBarUpdateS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), PlantHidingS2CPacket.class, PlantHidingS2CPacket::toBytes, PlantHidingS2CPacket::new, PlantHidingS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), SolarBankS2CPacket.class, SolarBankS2CPacket::toBytes, SolarBankS2CPacket::new, SolarBankS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), GatherAlmanacToolTipC2SPacket.class, GatherAlmanacToolTipC2SPacket::toBytes, GatherAlmanacToolTipC2SPacket::new, GatherAlmanacToolTipC2SPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        INSTANCE.registerMessage(netId(), GatherAlmanacToolTipS2CPacket.class, GatherAlmanacToolTipS2CPacket::toBytes, GatherAlmanacToolTipS2CPacket::new, GatherAlmanacToolTipS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
//        INSTANCE.registerMessage(netId(), GatherBlockEntityAlmanacToolTipC2SPacket.class, GatherBlockEntityAlmanacToolTipC2SPacket::toBytes, GatherBlockEntityAlmanacToolTipC2SPacket::new, GatherBlockEntityAlmanacToolTipC2SPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        INSTANCE.registerMessage(netId(), BuffStatusSyncS2CPacket.class, BuffStatusSyncS2CPacket::toBytes, BuffStatusSyncS2CPacket::new, BuffStatusSyncS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), OpenAlmanacS2CPacket.class, OpenAlmanacS2CPacket::toBytes, OpenAlmanacS2CPacket::new, OpenAlmanacS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), SyncConcealMintS2CPacket.class, SyncConcealMintS2CPacket::toBytes, SyncConcealMintS2CPacket::new, SyncConcealMintS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), OpenMegaphoneScreenS2CPacket.class, OpenMegaphoneScreenS2CPacket::toBytes, OpenMegaphoneScreenS2CPacket::new, OpenMegaphoneScreenS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        INSTANCE.registerMessage(netId(), HandleTakeSunS2CPacket.class, HandleTakeSunS2CPacket::toBytes, HandleTakeSunS2CPacket::new, HandleTakeSunS2CPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }

    public static <MSG> void sendTo(Player player, MSG msg) {
        FWNet.INSTANCE.send(PacketDistributor.PLAYER.with(() -> (ServerPlayer) player), msg);
    }

    public static <MSG> void sendToServer(MSG msg) { FWNet.INSTANCE.sendToServer(msg); }

    public static <MSG> void sentToTrackingChunk(LevelChunk chunk, MSG msg) {
        FWNet.INSTANCE.send(PacketDistributor.TRACKING_CHUNK.with(() -> chunk), msg);
    }

    public static <MSG> void sentToTrackingEntity(Entity entity, MSG msg) {
        FWNet.INSTANCE.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), msg);
    }

    public static <MSG> void sentToTrackingEntityAndPlayer(Entity entity, MSG msg) {
        FWNet.INSTANCE.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> entity), msg);
    }

    public static <MSG> void sendToALL(MSG msg) { FWNet.INSTANCE.send(PacketDistributor.ALL.noArg(), msg); }

    public static <MSG> void sendToNear(MSG msg) { FWNet.INSTANCE.send(PacketDistributor.NEAR.noArg(), msg); }

    public static <MSG> void sendToClient(ServerPlayer player, MSG msg) {
        FWNet.INSTANCE.sendTo(msg, player.connection.connection, NetworkDirection.PLAY_TO_CLIENT);
    }
}

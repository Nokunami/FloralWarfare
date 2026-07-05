package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import nokunami.floral_warfare.client.particles.SpudowTextParticle;

import java.util.function.Supplier;

public class SpudowParticleTextPacket {
    protected double x;
    protected double y;
    protected double z;
    protected int id;

    public SpudowParticleTextPacket(int id, double x, double y, double z) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public static void encode(SpudowParticleTextPacket packet, FriendlyByteBuf buf) {
        buf.writeInt(packet.id);
    }

    public static SpudowParticleTextPacket decode(FriendlyByteBuf buf) {
        return new SpudowParticleTextPacket(buf.readInt(), buf.readDouble(), buf.readDouble(), buf.readDouble());
    }

    public static void consume(SpudowParticleTextPacket packet, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            int id = packet.id;
            if (player != null) {
                Particle particle = null;
                if (id == 0) {
                    particle = new SpudowTextParticle(Minecraft.getInstance().level, packet.x, packet.y, packet.z);
                }
                if (particle != null) Minecraft.getInstance().particleEngine.add(particle);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}

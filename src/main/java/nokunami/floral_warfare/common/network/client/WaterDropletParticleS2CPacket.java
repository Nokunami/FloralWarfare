package nokunami.floral_warfare.common.network.client;

import net.minecraft.client.Camera;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.FriendlyByteBuf;

import javax.annotation.Nullable;

public class WaterDropletParticleS2CPacket {
//    int particle;
//
//    public WaterDropletParticleS2CPacket(ParticleOptions particleOptions) {
//        particle = particleOptions;
//    }
//
//    public WaterDropletParticleS2CPacket(FriendlyByteBuf buf) {
//        particle = buf.read
//    }
//
//    private Particle addParticleInternal(ParticleOptions pOptions, boolean pForce, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
//        return this.addParticleInternal(pOptions, pForce, false, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
//    }
//
//    @Nullable
//    private Particle addParticleInternal(ParticleOptions pOptions, boolean pForce, boolean pDecreased, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
//        Camera camera = this.minecraft.gameRenderer.getMainCamera();
//        ParticleStatus particlestatus = this.calculateParticleLevel(pDecreased);
//        if (pForce) {
//            return this.minecraft.particleEngine.createParticle(pOptions, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
//        } else if (camera.getPosition().distanceToSqr(pX, pY, pZ) > 1024.0D) {
//            return null;
//        } else {
//            return particlestatus == ParticleStatus.MINIMAL ? null : this.minecraft.particleEngine.createParticle(pOptions, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
//        }
//    }
}

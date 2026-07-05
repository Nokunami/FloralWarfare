package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import org.jetbrains.annotations.NotNull;

public class MushroomCloudParticle extends Particle {

    protected MushroomCloudParticle(ClientLevel pLevel, double pX, double pY, double pZ) {
        super(pLevel, pX, pY, pZ);
    }

    @Override
    public void render(@NotNull VertexConsumer buffer, @NotNull Camera camera, float partialTick) {

    }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.CUSTOM; }
}

package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.particle.ParticleRenderType.PARTICLE_SHEET_OPAQUE;

//TODO set up a base particle class to extend off of...
public class AbstractFWParticle extends TextureSheetParticle {
    ParticleRenderType renderType = PARTICLE_SHEET_OPAQUE;
    private final SpriteSet sprites;

    public AbstractFWParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(pLevel, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
        sprites = spriteSet;
    }

    @Override
    public void tick() {
        xo = x;
        yo = y;
        zo = z;
        if (age++ >= lifetime) {
            remove();
        } else {
            setSpriteFromAge(sprites);
            xd *= friction;
            yd *= friction;
            zd *= friction;
            move(xd, yd, zd);

            if (onGround) {
                xd *= 0.7F;
                zd *= 0.7F;
            }
        }
    }

    public void setRenderType(ParticleRenderType type) { renderType = type; }
    @Override public @NotNull ParticleRenderType getRenderType() { return renderType; }
}
package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.client.particles.abstractParticles.AbstractFWParticle;
import org.jetbrains.annotations.NotNull;

public class PeaSplatParticle extends AbstractFWParticle {

    public PeaSplatParticle(ClientLevel pLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet spriteSet) {
        super(pLevel, x, y, z, xSpeed, ySpeed, zSpeed, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
//        setFadeOut(0.5, Easing.easeOutExpo);
        ageSprite(false);
        addFadePoints(
                new particleKeyframe(0.5, 1, Easing.easeOutExpo),
                new particleKeyframe(1, 0)
        );
        lifetime = level.random.nextIntBetweenInclusive(4, 8);
//        friction = Mth.randomBetween(level.random, 0.5F, 0.65F);
//        gravity = Mth.randomBetween(level.random, 0.65F, 0.85F);
        friction = 0;
        gravity = 0;
        xd *= 0.1;
        yd *= 0.1;
        zd *= 0.1;
//        xd += xSpeed;
//        yd += ySpeed;
//        zd += zSpeed;
        quadSize = 0.25F;
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new PeaSplatParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
        }
    }
}
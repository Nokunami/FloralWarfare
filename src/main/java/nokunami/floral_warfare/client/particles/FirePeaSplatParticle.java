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

public class FirePeaSplatParticle extends AbstractFWParticle {

    public FirePeaSplatParticle(ClientLevel pLevel, double x, double y, double z, SpriteSet spriteSet) {
        super(pLevel, x, y, z, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
//        setFadeOut(0.25, Easing.easeOutCirc);
        addFadePoints(
                new particleKeyframe(0, 1),
                new particleKeyframe(1, 0)
        );
        fullBright();
        lifetime = level.random.nextIntBetweenInclusive(10, 20);
        this.x += (random.nextFloat() - random.nextFloat()) * 0.05F;
        this.y += (random.nextFloat() - random.nextFloat()) * 0.05F;
        this.z += (random.nextFloat() - random.nextFloat()) * 0.05F;
        quadSize = 0.25F;
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new FirePeaSplatParticle(level, pX, pY, pZ, sprite);
        }
    }
}
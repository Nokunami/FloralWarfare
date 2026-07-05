package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class AccumulateSunParticle extends HugeExplosionParticle {

    public AccumulateSunParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pQuadSizeMultiplier, SpriteSet spriteSet) {
        super(pLevel, pX, pY, pZ, pQuadSizeMultiplier, spriteSet);
        lifetime = 10;
        quadSize = 1;
        setSpriteFromAge(spriteSet);
    }

    @Override
    public void tick() {
        super.tick();
        int limit = 5;
        float life = Math.max(0, lifetime - limit);
        float ageTime = Math.max(0, age - limit);
        float a = (ageTime / life);
        alpha = 1 - a;
        quadSize += 0.05F;
    }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            AccumulateSunParticle particle = new AccumulateSunParticle(pLevel, pX, pY, pZ, pXSpeed, sprites);
            particle.setAlpha(1);
            particle.rCol = 1;
            particle.gCol = 1;
            particle.bCol = 1;
            return particle;
        }
    }
}

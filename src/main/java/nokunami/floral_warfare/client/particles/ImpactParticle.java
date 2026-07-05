package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class ImpactParticle extends NoRenderParticle {
    private int life;
    private final ParticleOptions particle1;
    private final ParticleOptions particle2;

    ImpactParticle(ClientLevel pLevel, double pX, double pY, double pZ, ParticleOptions particle1, ParticleOptions particle2) {
        super(pLevel, pX, pY, pZ, 0.0D, 0.0D, 0.0D);
        this.particle1 = particle1;
        this.particle2 = particle2;
    }

    public void tick() {
        int lifeTime = 2;
        double scale = 0.0002;
        double scale2 = 0.25;

        for(int i = 0; i < 3; ++i) {
            double d0 = this.x + (this.random.nextDouble() - this.random.nextDouble()) * scale;
            double d1 = this.y + (this.random.nextDouble() - this.random.nextDouble()) * scale;
            double d2 = this.z + (this.random.nextDouble() - this.random.nextDouble()) * scale;
            float mod11 = Mth.randomBetween(this.random, -1, 1) * (float) scale2;
            float mod21 = Mth.randomBetween(this.random, -1, 1) * (float) scale2;
            float mod31 = Mth.randomBetween(this.random, -1, 1) * (float) scale2;
            float mod12 = Mth.randomBetween(this.random, -1, 1) * (float) scale2;
            float mod22 = Mth.randomBetween(this.random, -1, 1) * (float) scale2;
            float mod32 = Mth.randomBetween(this.random, -1, 1) * (float) scale2;

            this.level.addParticle(particle1, d0, d1, d2, mod11, mod21, mod31);
            this.level.addParticle(particle2, d0, d1, d2, mod12, mod22, mod32);
        }

        ++this.life;
        if (this.life == lifeTime) {
            this.remove();
        }

    }

    @OnlyIn(Dist.CLIENT)
    public static class PeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, FWParticles.PEA_SMALL_SPLAT0.get(), FWParticles.PEA_SMALL_SPLAT1.get());
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class SnowPeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, FWParticles.SNOW_PEA_SMALL_SPLAT0.get(), FWParticles.SNOW_PEA_SMALL_SPLAT1.get());
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class FirePeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
//            return new PeaImpactParticle(level, pX, pY, pZ, FWParticles.FIRE_PEA_SMALL_SPLAT0.get(), FWParticles.FIRE_PEA_SMALL_SPLAT1.get());
            return new ImpactParticle(level, pX, pY, pZ, ParticleTypes.FLAME, ParticleTypes.FLAME);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class NutChippingProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
//            return new PeaImpactParticle(level, pX, pY, pZ, FWParticles.FIRE_PEA_SMALL_SPLAT0.get(), FWParticles.FIRE_PEA_SMALL_SPLAT1.get());
            return new ImpactParticle(level, pX, pY, pZ, FWParticles.NUT_CHIP.get(), ParticleTypes.FLAME);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class SporeImpact implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, FWParticles.SPORE_TRAIL.get(), FWParticles.SPORE_TRAIL.get());
        }
    }
}

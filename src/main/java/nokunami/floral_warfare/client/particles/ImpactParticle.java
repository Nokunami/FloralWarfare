package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.function.Supplier;

public class ImpactParticle extends NoRenderParticle {
    private final @Nullable ParticleOptions centralParticle;
    private final particleBits[] particleBits;

    public ImpactParticle(ClientLevel level, double pX, double pY, double pZ, int life, particleBits... particles) { this(level, pX, pY, pZ, life, null, particles); }
    public ImpactParticle(ClientLevel level, double pX, double pY, double pZ, int life, @Nullable ParticleOptions particle, particleBits... particles) {
        super(level, pX, pY, pZ, 0.0D, 0.0D, 0.0D);
        lifetime = life;
        centralParticle = particle;
        particleBits = particles;
    }

    public void tick() {
//        int lifeTime = 2;
//        double scale = 0.0002;
//        double scale2 = 0.25;

//        for(int i = 0; i < 3; ++i) {
//            double d0 = x + (random.nextDouble() - random.nextDouble()) * scale;
//            double d1 = y + (random.nextDouble() - random.nextDouble()) * scale;
//            double d2 = z + (random.nextDouble() - random.nextDouble()) * scale;
//            float mod11 = Mth.randomBetween(random, -1, 1) * (float) scale2;
//            float mod21 = Mth.randomBetween(random, -1, 1) * (float) scale2;
//            float mod31 = Mth.randomBetween(random, -1, 1) * (float) scale2;
//            float mod12 = Mth.randomBetween(random, -1, 1) * (float) scale2;
//            float mod22 = Mth.randomBetween(random, -1, 1) * (float) scale2;
//            float mod32 = Mth.randomBetween(random, -1, 1) * (float) scale2;
//
////            this.level.addParticle(centralParticle, d0, d1, d2, mod11, mod21, mod31);
//            this.level.addParticle(particle2, d0, d1, d2, mod12, mod22, mod32);
//        }
        if (centralParticle != null && age == 0)
            level.addParticle(centralParticle, x, y, z, 0, 0, 0);
        Arrays.stream(particleBits).toList().forEach(this::randomSpread);

        if (age++ == lifetime) {
            remove();
        }
    }

    public void randomSpread(particleBits bits) {
        for (int i = 0; i < bits.repeatAmount; i++) {
            double scale = bits.scale;
            double scale2 = bits.scale2;

            double d0 = x + (random.nextDouble() - random.nextDouble()) * scale;
            double d1 = y + (random.nextDouble() - random.nextDouble()) * scale;
            double d2 = z + (random.nextDouble() - random.nextDouble()) * scale;
            float mod12 = Mth.randomBetween(random, -1, 1) * (float) scale2;
            float mod22 = Mth.randomBetween(random, -1, 1) * (float) scale2;
            float mod32 = Mth.randomBetween(random, -1, 1) * (float) scale2;

            level.addParticle(bits.particle, d0, d1, d2, mod12, mod22, mod32);
        }
    }

    public static class particleBits {
        ParticleOptions particle;
        double scale;
        double scale2;
        int repeatAmount;

        public particleBits(Supplier<? extends ParticleOptions> particle, int amount) { this(particle, amount, 0.002); }
        public particleBits(Supplier<? extends ParticleOptions> particle, int amount, double scale) { this(particle, amount, scale, 0.25); }
        public particleBits(Supplier<? extends ParticleOptions> particle, int amount, double scale, double scale2) {
            this.particle = particle.get();
            this.scale = scale;
            this.scale2 = scale2;
            repeatAmount = amount;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class PeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, FWParticles.PEA_SPLAT.get(),
                    new particleBits(FWParticles.PEA_BIT, 4));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class SnowPeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, FWParticles.SNOW_PEA_SPLAT.get(),
                    new particleBits(FWParticles.SNOW_PEA_BIT, 4));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class IcePeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, FWParticles.ICE_PEA_SPLAT.get(),
                    new particleBits(FWParticles.ICE_PEA_BIT, 5));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class FirePeaProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, FWParticles.FIRE_PEA_SPLAT.get());
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class NutChippingProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, new particleBits(FWParticles.NUT_CHIP, 8));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class SporeImpactProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, new particleBits(FWParticles.SPORE, 8));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class MelonImpactProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, new particleBits(FWParticles.MELON_CHUNK, 4));
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class WinterMelonImpactProvider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ImpactParticle(level, pX, pY, pZ, 2, new particleBits(FWParticles.WINTER_MELON_CHUNK, 4));
        }
    }
}

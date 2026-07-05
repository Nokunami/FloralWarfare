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

public class DoomShroomExplosionParticle extends NoRenderParticle {
    private final ParticleOptions groundRing;
    private final ParticleOptions base;
    private final ParticleOptions cloud;
    private final double origin;

    DoomShroomExplosionParticle(ClientLevel pLevel, double pX, double pY, double pZ, ParticleOptions groundRing, ParticleOptions base, ParticleOptions cloud) {
        super(pLevel, pX, pY, pZ, 0.0D, 0.0D, 0.0D);
        lifetime = 120;
        this.groundRing = groundRing;
        this.base = base;
        this.cloud = cloud;
        origin = pY;
    }

    public void tick() {
        double scale = 0.0002;
        double scale2 = 0.25;
        double[] cloudR = new double[]{0, 0, 0};
        double[] baseR = new double[]{0, 0, 0};


        for(int i = 0; i < 8; ++i) {
            double d0 = x + (random.nextDouble() - random.nextDouble()) * scale;
            double d1 = y + (random.nextDouble() - random.nextDouble()) * scale;
            double d2 = z + (random.nextDouble() - random.nextDouble()) * scale;
            cloudR[0] = Mth.randomBetween(random, -1, 1) * scale2;
            cloudR[1] = Mth.randomBetween(random, -1, 1) * scale2;
            cloudR[2] = Mth.randomBetween(random, -1, 1) * scale2;
            baseR[0] = Mth.randomBetween(random, -1, 1) * scale2;
            baseR[1] = Mth.randomBetween(random, -1, 1) * scale2;
            baseR[2] = Mth.randomBetween(random, -1, 1) * scale2;

            level.addParticle(cloud, d0, d1, d2, cloudR[0], cloudR[1], cloudR[2]);
            level.addParticle(base, d0, origin, d2, 0, 0, 0);
        }

        if (age == 1) level.addParticle(groundRing, x, y ,z, 0, 0, 0);

        if (age > 100) {
            y += 0.0125;
        } else if (age > 80) {
            y += 0.025;
        } else if (age > 40) {
            y += 0.075;
        } else y += 0.1;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DoomShroomExplosionParticle(level, pX, pY, pZ, ParticleTypes.LARGE_SMOKE, ParticleTypes.SMOKE, FWParticles.DOOM_CLOUD.get());
        }
    }
}

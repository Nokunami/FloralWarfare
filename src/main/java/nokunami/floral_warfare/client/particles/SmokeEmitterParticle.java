package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.Mth;

import java.util.function.Supplier;

public class SmokeEmitterParticle extends NoRenderParticle {
    private final ParticleOptions particle1;
    private final ParticleOptions particle2;
    private final int amount;
    private final float scale1;
    private final float scale2;

    SmokeEmitterParticle(ClientLevel level, double pX, double pY, double pZ, Supplier<ParticleOptions> particle1, Supplier<ParticleOptions> particle2, int time, int amount, float scale1, float scale2) {
        this(level, pX, pY, pZ, particle1.get(), particle2.get(), time, amount, scale1, scale2);
    }
    SmokeEmitterParticle(ClientLevel pLevel, double pX, double pY, double pZ, ParticleOptions particle1, ParticleOptions particle2, int time, int amount, float scale1, float scale2) {
        super(pLevel, pX, pY, pZ, 0.0D, 0.0D, 0.0D);
        this.particle1 = particle1;
        this.particle2 = particle2;
        lifetime = time;
        this.amount = amount;
        this.scale1 = scale1;
        this.scale2 = scale2;
    }

    public void tick() {
//        double scale = 0.002;
//        double scale2 = 0.5;

        for(int i = 0; i < Math.max(amount, 1); ++i) {
            double d0 = x + (random.nextDouble() - random.nextDouble()) * scale1;
            double d1 = y + (random.nextDouble() - random.nextDouble()) * scale1;
            double d2 = z + (random.nextDouble() - random.nextDouble()) * scale1;
            float mod11 = Mth.randomBetween(random, -1, 1) * scale2;
            float mod21 = Mth.randomBetween(random, -1, 1) * scale2;
            float mod31 = Mth.randomBetween(random, -1, 1) * scale2;
            float mod12 = Mth.randomBetween(random, -1, 1) * scale2;
            float mod22 = Mth.randomBetween(random, -1, 1) * scale2;
            float mod32 = Mth.randomBetween(random, -1, 1) * scale2;

            level.addParticle(particle1, d0, d1, d2, mod11, mod21, mod31);
            level.addParticle(particle2, d0, d1, d2, mod12, mod22, mod32);
        }

//        roll = ((float) (age / lifetime));

        if (age++ == lifetime) remove();
    }
}

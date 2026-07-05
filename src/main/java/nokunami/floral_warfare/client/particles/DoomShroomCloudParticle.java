package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.ParticleEffects;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class DoomShroomCloudParticle extends NoRenderParticle {

    protected DoomShroomCloudParticle(ClientLevel pLevel, double pX, double pY, double pZ) {
        super(pLevel, pX, pY, pZ);
        lifetime = 80;
    }

    @Override
    public void tick() {
//        age++;
        if (age++ > lifetime) remove();
        else {
            if (age == 1) {
                level.addParticle(FWParticles.DOOM_CLOUD_STEM.get(), x, y, z, 0, 0, 0);
                level.addParticle(FWParticles.DOOM_CLOUD_RING.get(), x, y + 0.45, z, 0, 0, 0);
                {
                    var pos = new Vec3(x, y + 16, z);
                    var vecScale = new Vec3(2, 0, 2);
                    double size = 5;
                    double sizeH = size / 2;
                    for (double x = -size; x <= size; ++x) {
                        for (double y = -size; y <= size; ++y) {
                            for (double z = -size; z <= size; ++z) {
                                var particle = new Vec3(x, y, z);
                                var speed = ParticleEffects.speed(particle, random, vecScale);
                                var speed1 = new Vec3(x, 0, z).scale(0.15);

                                double divide = (double) Mth.sqrt((float) (speed.x * speed.x + speed.y * speed.y + speed.z * speed.z)) / 1.2 + random.nextGaussian() * 0.05D;
                                speed = new Vec3(speed.x / divide, speed.y / divide, speed.z / divide);
                                final boolean b = x >= -sizeH && x <= sizeH && z >= -sizeH && z <= sizeH;
//                            if (!b) particle(FWParticles.DOOM_CLOUD.get(), pos, speed.multiply(1.15, 0.25, 1.15));
                                particle(FWParticles.DOOM_CLOUD.get(), pos, speed.multiply(3, 1.25, 3));
                            }
                        }
                    }
                }
                {
                    var pos = new Vec3(x, y, z);
                    var vecScale = new Vec3(2, 0, 2);
                    double size = 1.25;
                    double sizeH = size / 2;
                    for (double x = -size; x <= size; ++x) {
                        for (double y = -size; y <= size; ++y) {
                            for (double z = -size; z <= size; ++z) {
                                var particle = new Vec3(x, y, z);
                                var speed = ParticleEffects.speed(particle, random, vecScale);
                                var speed1 = new Vec3(x, 0, z).scale(0.15);

                                double divide = (double) Mth.sqrt((float) (speed.x * speed.x + speed.y * speed.y + speed.z * speed.z)) / 1.2 + random.nextGaussian() * 0.05D;
                                speed = new Vec3(speed.x / divide, speed.y / divide, speed.z / divide);
                                final boolean b = x >= -sizeH && x <= sizeH && z >= -sizeH && z <= sizeH;
//                            if (!b) particle(FWParticles.DOOM_CLOUD.get(), pos, speed.multiply(1.15, 0.25, 1.15));
                                particle(FWParticles.DOOM_CLOUD.get(), pos, speed.multiply(1.25, 0, 1.25));
                            }
                        }
                    }
                }
            }
            if (age % 20 == 0) level.addParticle(FWParticles.DOOM_CLOUD_RING.get(), x, y + 0.45, z, 0, 0, 0);
        }

//        var pos = new Vec3(x, y + 0.3, z);
    }

    @Override public boolean shouldCull() { return false; }

    public void particle(ParticleOptions particle) {
        particle(particle, new Vec3(0, 0, 0));
    }

    public void particle(ParticleOptions particle, Vec3 speed) {
        particle(particle, new Vec3(x, y, z), speed);
    }

    public void particle(ParticleOptions particle, Vec3 pos, Vec3 speed) {
        level.addParticle(particle, pos.x, pos.y, pos.z, speed.x, speed.y, speed.z);
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DoomShroomCloudParticle(level, pX, pY, pZ);
        }
    }
}
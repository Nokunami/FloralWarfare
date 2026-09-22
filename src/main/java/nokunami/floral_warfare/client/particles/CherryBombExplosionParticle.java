package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static nokunami.floral_warfare.common.FWParticleUtil.particleUtil;

public class CherryBombExplosionParticle extends NoRenderParticle {

    public CherryBombExplosionParticle(ClientLevel level, double pX, double pY, double pZ) {
        super(level, pX, pY, pZ);
    }

    @Override
    public void tick() {
        var pos = getPos();
        var random = level.random;
        var vecScale = new Vec3(0.5, 0.5, 0.5);

        double size = 4;
        double sizeH = size / 2;
        for (double y = -size; y <= size; ++y) {
            for (double x = -size; x <= size; ++x) {
                for (double z = -size; z <= size; ++z) {
                    var particle = new Vec3(x, y, z);
                    var speed = speed(particle, random, vecScale);
                    var divide = Mth.sqrt((float) (speed.x * speed.x + speed.y * speed.y + speed.z * speed.z)) / 1.2 + random.nextGaussian() * 0.05;
                    speed = new Vec3(speed.x / divide, speed.y / divide, speed.z / divide);
                    var mul = 1.5;

                    final boolean b = x >= -sizeH && x <= sizeH && y >= -sizeH && y <= sizeH && z >= -sizeH && z <= sizeH;
//                    if (!b) particleUtil(level, FWParticles.CHERRY_BOMB_EXPLOSION_SMALL.get(), pos.add(speed)).addParticle(speed/*.multiply(1, 0.25, 1)*/);
//                    else particleUtil(level, FWParticles.CHERRY_BOMB_EXPLOSION_BIG.get(), pos.add(speed)).addParticle(speed/*.multiply(0.5, 0.75, 0.5)*/);
                    if (!b) particleUtil(level, FWParticles.CHERRY_BOMB_EXPLOSION_SMALL.get(), pos).addParticle(speed.multiply(mul, mul, mul));
                    else particleUtil(level, FWParticles.CHERRY_BOMB_EXPLOSION_BIG.get(), pos).addParticle(speed.multiply(mul, mul, mul));
                }
            }
        }
        remove();
    }

    public static Vec3 speed(Vec3 pos, RandomSource random, Vec3 scale) {
        return new Vec3(
                pos.x + random.nextDouble() - random.nextDouble() * scale.x,
                pos.y + random.nextDouble() - random.nextDouble() * scale.y,
                pos.z + random.nextDouble() - random.nextDouble() * scale.z
        );
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        @Override public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new CherryBombExplosionParticle(level, pX, pY, pZ);
        }
    }
}
package nokunami.floral_warfare.common;

import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.function.Supplier;

public class FWParticleUtil {

    public static void particle(Level level, Supplier<ParticleOptions> particle, Vec3 positon, Vec3 speed) {
        particle(level, particle.get(), positon, speed);
    }
    public static void particle(Level level, ParticleOptions particle, Vec3 positon, Vec3 speed) {
        particle(level, particle, positon.x, positon.y, positon.z, speed.x, speed.y, speed.z);
    }
    public static void particle(Level level, Supplier<ParticleOptions> particle, double pX, double pY, double pZ, double sX, double sY, double sZ) {
        particle(level, particle.get(), pX, pY, pZ, sX, sY, sZ);
    }
    public static void particle(Level level, ParticleOptions particle, double pX, double pY, double pZ, double sX, double sY, double sZ) {
        level.addParticle(particle, pX, pY, pZ, sX, sY, sZ);
    }

    public static void particleSpawner(Level level, Position pos, ParticleOptions particle, Entity entity, IntProvider intProvider) {
        particleSpawner(level, pos, particle, entity, intProvider, () -> getRandomSpeedRanges(level.random), 0.55, 1, 0.25, 1);
    }
    public static void particleSpawner(Level level, Position pos, ParticleOptions particle, Entity entity, IntProvider intProvider, double random) {
        particleSpawner(level, pos, particle, entity, intProvider, () -> getRandomSpeedRanges(level.random), random, 1, 0.25, 1);
    }
    public static void particleSpawner(Level level, Position pos, ParticleOptions particle, Entity entity, IntProvider intProvider, double random, double multi) {
        particleSpawner(level, pos, particle, entity, intProvider, () -> getRandomSpeedRanges(level.random), random, multi, multi, multi);
    }
    public static void particleSpawner(Level level, Position pos, ParticleOptions particle, Entity entity, IntProvider intProvider, Supplier<Vec3> randomSpeed, double random, double multiX, double multiY, double multiZ) {
        for(Direction direction : Direction.values()) spawnParticles(level, pos, particle, intProvider, direction, entity, randomSpeed, random, multiX, multiY, multiZ);
    }

    public static void spawnParticles(Level level, Position pos, ParticleOptions particle, IntProvider intProvider, Direction direction, Entity entity, Supplier<Vec3> speed, double random, double multiX, double multiY, double multiZ) {
        int i = intProvider.sample(level.random);
        for(int j = 0; j < i; ++j) randomParticleGen(level, pos, direction, entity, particle, speed.get(), random, multiX, multiY, multiZ);
    }

    private static Vec3 getRandomSpeedRanges(RandomSource pRandom) {
        return new Vec3(Mth.nextDouble(pRandom, -0.5D, 0.5D), Mth.nextDouble(pRandom, -0.5D, 0.5D), Mth.nextDouble(pRandom, -0.5D, 0.5D));
    }

    private static void randomParticleGen(Level level, Position blockPos, Direction direction, Entity entity, ParticleOptions particle, Vec3 vec3, double random, double multiX, double multiY, double multiZ) {
        int dX = direction.getStepX();
        int dY = direction.getStepY();
        int dZ = direction.getStepZ();
        double vX = blockPos.x() + (dX == 0 ? Mth.nextDouble(level.random, -entity.getBbWidth() * multiX, entity.getBbWidth() * 2) : (double)dX * random);
        double vY = blockPos.y() + (dY == 0 ? Mth.nextDouble(level.random, -entity.getBbHeight() * multiY, entity.getBbHeight()) : (double)dY * random);
        double vZ = blockPos.z() + (dZ == 0 ? Mth.nextDouble(level.random, -entity.getBbWidth() * multiZ, entity.getBbWidth() * 2) : (double)dZ * random);
        double x = dX == 0 ? vec3.x() : 0;
        double y = dY == 0 ? vec3.y() : 0;
        double z = dZ == 0 ? vec3.z() : 0;
        level.addParticle(particle, vX, vY, vZ, x, y, z);
    }
}

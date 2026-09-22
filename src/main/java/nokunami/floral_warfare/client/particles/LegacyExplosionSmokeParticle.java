package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.common.registries.FWParticles;
import org.jetbrains.annotations.NotNull;

public class LegacyExplosionSmokeParticle extends TextureSheetParticle {
//    final Vec3 initialPos;
    private final float rotSpeed;

    protected LegacyExplosionSmokeParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
        super(pLevel, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
        xd = xd * 0.01 + pXSpeed;
        yd = yd * 0.01 + pYSpeed;
        zd = zd * 0.01 + pZSpeed;
        rotSpeed = ((float)Math.random() - 0.5F) * 0.1F;
//        initialPos = new Vec3(pX, pY, pZ);
        lifetime = (int) (6 / (Math.random() * 0.2D + 0.15D)) + 2;
    }

    @Override
    public void tick() {
        super.tick();
        var a = friction;
        var halfLife = lifetime / 2;
        var s = age < halfLife ?  Math.pow((age + a) / (halfLife), 0.1F) : Math.pow(1-((age + a - (halfLife)) / (lifetime - halfLife)), 1F);
        friction *= (float) s;
        oRoll = roll;
        roll += (float) Math.PI * rotSpeed * (0.25F * random.nextFloat());
    }

    @Override
    public float getQuadSize(float pScaleFactor) {
        var a = super.getQuadSize(pScaleFactor);
        var halfLife = lifetime / 2;
        var s = age < halfLife ?  Math.pow((age + a) / (halfLife), 0.1F) : Math.pow(1-((age + a - (halfLife)) / (lifetime - halfLife)), 1F);
        return (float) (quadSize * s);
    }

    @Override protected int getLightColor(float pPartialTick) { return 15728880; }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_LIT; }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            LegacyExplosionSmokeParticle particle = new LegacyExplosionSmokeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
            particle.pickSprite(sprite);
            particle.scale(2);
            return particle;
        }
    }
    @OnlyIn(Dist.CLIENT)
    public record Dark(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            LegacyExplosionSmokeParticle particle = new LegacyExplosionSmokeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
            particle.pickSprite(sprite);
            particle.scale(2);
            particle.friction = 0.96F;
//            particle.lifetime = (int) (8 / (Math.random() * 0.4D + 0.2D)) + 2;
            return particle;
        }
    }
    @OnlyIn(Dist.CLIENT)
    public record Light(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            LegacyExplosionSmokeParticle particle = new LegacyExplosionSmokeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
            particle.pickSprite(sprite);
            particle.scale(4);
            particle.friction = 0.82F;
//            particle.lifetime = (int) (8 / (Math.random() * 0.4D + 0.2D)) + 2;
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class Emitter implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new SmokeEmitterParticle(level, pX, pY, pZ, FWParticles.CHERRY_BOMB_SMOKE_LIGHT.get(), FWParticles.CHERRY_BOMB_SMOKE_DARK.get(), 6, 10, 6, 15);
        }
    }
}
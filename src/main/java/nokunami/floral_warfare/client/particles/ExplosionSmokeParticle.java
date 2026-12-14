package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.client.particles.abstractParticles.AbstractFWParticle;
import org.jetbrains.annotations.NotNull;

public class ExplosionSmokeParticle extends AbstractFWParticle {
    private final float rotSpeed;

    protected ExplosionSmokeParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(pLevel, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
        fullBright();
        ageSprite(false);
        addScalePoints(
                new particleKeyframe(0, 0, Easing.easeOutExpo),
                new particleKeyframe(0.5, 1),
                new particleKeyframe(0.65, 1, Easing.easeOutExpo),
                new particleKeyframe(1, 0)
        );
        addRollPoints(
        );
        xd = xd * 0.01 + pXSpeed;
        yd = yd * 0.01 + pYSpeed;
        zd = zd * 0.01 + pZSpeed;
        var r = ((float) Math.random() - 0.5F) * 0.1F;
        oRoll = r;
        roll = r;
        rotSpeed = ((float) Math.random() - 0.5F) * 0.25F;
    }

    @Override
    public void positionTick() {
        super.positionTick();
        var a = friction;
        var halfLife = lifetime / 2;
        var s = age < halfLife ?  Math.pow((age + a) / (halfLife), 0.1F) : Math.pow(1-((age + a - (halfLife)) / (lifetime - halfLife)), 1F);
        friction *= (float) s;
    }

    @Override
    public void rollTick() {
        super.rollTick();
        roll += (float) Math.PI * rotSpeed * (0.25F * random.nextFloat());
    }

    @OnlyIn(Dist.CLIENT)
    public record SmallProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            var particle = new ExplosionSmokeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.quadSize = 0.5F;
            particle.friction = 0.96F;
            particle.lifetime = level.random.nextIntBetweenInclusive(6, 18);
            return particle;
        }
    }
    @OnlyIn(Dist.CLIENT)
    public record BigProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            var particle = new ExplosionSmokeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.quadSize = 1;
            particle.friction = 0.82F;
            particle.lifetime = level.random.nextIntBetweenInclusive(8, 24);
            return particle;
        }
    }
}
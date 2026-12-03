package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.client.particles.abstractParticles.AbstractFWParticle;
import org.jetbrains.annotations.NotNull;

public class SporeParticle extends AbstractFWParticle {
    boolean decaySpeed;

    public SporeParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, boolean decay, SpriteSet sprites) {
        super(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprites);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
        addFadePoints(
                new particleKeyframe(0, 1),
                new particleKeyframe(1, 0)
        );
        addScalePoints(
//                new particleKeyframe(0, 0, Easing.easeInCubic),
                new particleKeyframe(0, 0, Easing.easeOutElastic),
                new particleKeyframe(0.25, 1),
                new particleKeyframe(0.75, 1),
                new particleKeyframe(1, 0)
        );
        ageSprite(false);
        lifetime = level.random.nextIntBetweenInclusive(10, 30);
        xd = xd * 0.01 + pXSpeed;
        yd = yd * 0.01 + pYSpeed;
        zd = zd * 0.01 + pZSpeed;
        x += (random.nextFloat() - random.nextFloat()) * 0.05F;
        y += (random.nextFloat() - random.nextFloat()) * 0.05F;
        z += (random.nextFloat() - random.nextFloat()) * 0.05F;
        friction = Mth.randomBetween(level.random, 0.5F, 0.8F);
        hasPhysics = false;
        decaySpeed = decay;
    }

//    @Override
//    public void tick() {
//        this.xo = this.x;
//        this.yo = this.y;
//        this.zo = this.z;
//        if (this.age++ >= this.lifetime) {
//            this.remove();
//        } else {
//            xd *= this.friction;
//            yd *= this.friction;
//            zd *= this.friction;
//            move(this.xd, this.yd, this.zd);
//
//            if (this.onGround) {
//                this.xd *= 0.7F;
//                this.zd *= 0.7F;
//            }
//
//        }
//        if (alpha > 0 && age > 9) {
//            alpha -= 0.075F;
//        }
//        roll += 0.1F;
//    }

    @Override
    public void rollTick() {
        super.rollTick();
        roll += 0.1F;
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new SporeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, true, sprite);
        }
    }
}
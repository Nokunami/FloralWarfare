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
import nokunami.floral_warfare.client.particles.abstractParticles.AbstractFWParticle;
import org.jetbrains.annotations.NotNull;

public class FlameSparkParticle extends AbstractFWParticle {

    public FlameSparkParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
        fullBright();
        lifetime = level.random.nextIntBetweenInclusive(5, 30);
        xd = xd * 0.01 + pXSpeed;
        yd = yd * 0.01 + pYSpeed;
        zd = zd * 0.01 + pZSpeed;
        x += (random.nextFloat() - random.nextFloat()) * 0.05F;
        y += (random.nextFloat() - random.nextFloat()) * 0.05F;
        z += (random.nextFloat() - random.nextFloat()) * 0.05F;
//        gravity = 0.1F;
//        friction = 0.8F;
        friction = Mth.randomBetween(level.random, 0.8F, 0.9F);
        hasPhysics = false;
        quadSize = 0.5F;
    }

//    @Override
//    public void tick() {
//        this.xo = this.x;
//        this.yo = this.y;
//        this.zo = this.z;
//        if (age++ >= lifetime) {
//            remove();
//        } else {
//            setSpriteFromAge(sprites);
//            xd *= this.friction;
//            yd *= this.friction;
//            zd *= this.friction;
//            move(xd, yd, zd);
//
//            if (onGround) {
//                xd *= 0.7F;
//                zd *= 0.7F;
//            }
//        }
////        alpha -= 0.075F;
//        alpha();
//    }

//    public void alpha() {
////        int limit = 60;
//        int limit = lifetime / 2;
//        float life = Math.max(0, lifetime - limit);
//        float ageTime = Math.max(0, age - limit);
//        alpha = 1 - (ageTime / life);
//    }

//    @Override protected int getLightColor(float partialTick) { return 15728880; }

//    @Override
//    public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new FlameSparkParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprites);
        }
    }
}

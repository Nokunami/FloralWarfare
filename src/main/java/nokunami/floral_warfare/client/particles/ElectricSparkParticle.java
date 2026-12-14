package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.particles.abstractParticles.AbstractFWParticle;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class ElectricSparkParticle extends AbstractFWParticle {

    public ElectricSparkParticle(ClientLevel pLevel, double pX, double pY, double pZ, SpriteSet spriteSet) {
        super(pLevel, pX, pY, pZ, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
        addFadePoints(
                new particleKeyframe(0, 1),
                new particleKeyframe(1, 0)
        );
        fullBright();
        rCol = 1;
        gCol = 1;
        bCol = 1;
        lifetime = 10;
        quadSize = 0.5F;
        setSpriteFromAge(spriteSet);
    }

//    @Override
//    public void tick() {
//        super.tick();
//        int limit = 5;
//        float life = Math.max(0, lifetime - limit);
//        float ageTime = Math.max(0, age - limit);
//        float a = (ageTime / life);
//        alpha = 1 - a;
//    }

//    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new ElectricSparkParticle(pLevel, pX, pY, pZ, sprites);
        }
    }
}

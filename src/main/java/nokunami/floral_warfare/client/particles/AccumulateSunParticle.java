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

@OnlyIn(Dist.CLIENT)
public class AccumulateSunParticle extends AbstractFWParticle {

    public AccumulateSunParticle(ClientLevel pLevel, double pX, double pY, double pZ, SpriteSet spriteSet, boolean invert) {
        super(pLevel, pX, pY, pZ, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
        fullBright();
        lifetime = 10;
        quadSize = 1;
//        setSpriteFromAge(spriteSet);
//        invertShrink = invert;
        if (invert) {
            addFadePoints(
                    new particleKeyframe(0, 0, Easing.easeInExpo),
                    new particleKeyframe(0.25, 1),
                    new particleKeyframe(1, 0)
            );
            addScalePoints(
                    new particleKeyframe(0, 0.75, Easing.easeInOutSine),
                    new particleKeyframe(0.25, 1, Easing.easeInOutCirc),
                    new particleKeyframe(1, 0)
            );
        } else {
            addFadePoints(
                    new particleKeyframe(0, 0, Easing.easeInExpo),
                    new particleKeyframe(0.25, 1),
                    new particleKeyframe(0.75, 1, Easing.easeOutExpo),
                    new particleKeyframe(1, 0)
            );
            addScalePoints(
                    new particleKeyframe(0, 0, Easing.easeInExpo),
                    new particleKeyframe(0.25, 0.5, Easing.easeInOutSine),
                    new particleKeyframe(1, 1)
            );
        }
    }

//    @Override
//    public void tick() {
//        float partialTick = Minecraft.getInstance().getPartialTick();
//        xo = x;
//        yo = y;
//        zo = z;
//        ageO = age;
//        if (age++ >= this.lifetime) {
//            remove();
//        } else {
//            setSpriteFromAge(this.sprites);
//        }
//        int limit = 2;
//        float life = Math.max(0, lifetime - limit);
//        float ageTime = Math.max(0, age - limit);
//        float ageTimeO = Math.max(0, ageO - limit);
//        float a0 = (ageTime / life);
//        float a1 = (ageTimeO / life);
////        float a0 = (float) age / lifetime;
////        float a1 = (float) ageO / lifetime;
//        float a2 = Mth.lerp(partialTick, a1, a0);
////        a2 = MathFunc.Easing.easeInSine.apply(a2);
////        a2 = invertShrink ? MathFunc.Easing.easeInExpo.apply(a2) : MathFunc.Easing.easeOutExpo.apply(a2);
////        a2 = invertShrink ? MathFunc.Easing.easeOutExpo.apply(a2) : MathFunc.Easing.easeInExpo.apply(a2);
//        a2 = invertShrink ? a2 : Easing.easeInExpo.apply(a2);
//
////        alpha = invertShrink ? a2 : 1 - a2;
//        alpha = 1 - a2;
////        alpha = Mth.clamp(invertShrink ? a2 : 1 - a2, 0, 1);
//    }

//    @Override
//    public float getQuadSize(float partialTick) {
//        float a0 = (float) age / lifetime;
//        float a1 = (float) ageO / lifetime;
//        float a2 = Mth.lerp(partialTick, a1, a0);
//        a2 = invertShrink ? Easing.easeInExpo.apply(a2) : Easing.easeOutExpo.apply(a2);
//        if (invertShrink) a2 -= 1;
//        return quadSize * a2;
//    }

//    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new AccumulateSunParticle(pLevel, pX, pY, pZ, sprites, false);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class ProviderShrink implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public ProviderShrink(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new AccumulateSunParticle(pLevel, pX, pY, pZ, sprites, true);
        }
    }
}

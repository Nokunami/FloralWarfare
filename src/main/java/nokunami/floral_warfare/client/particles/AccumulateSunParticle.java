package nokunami.floral_warfare.client.particles;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.MathFunc;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class AccumulateSunParticle extends HugeExplosionParticle {
    private final SpriteSet sprites;
    int ageO;
    boolean invertShrink;

    public AccumulateSunParticle(ClientLevel pLevel, double pX, double pY, double pZ, double pQuadSizeMultiplier, SpriteSet spriteSet, boolean invert) {
        super(pLevel, pX, pY, pZ, pQuadSizeMultiplier, spriteSet);
        lifetime = 10;
        quadSize = 1;
        sprites = spriteSet;
        setSpriteFromAge(spriteSet);
        invertShrink = invert;
        setAlpha(1);
        rCol = 1;
        gCol = 1;
        bCol = 1;
    }

    @Override
    public void tick() {
        float partialTick = Minecraft.getInstance().getPartialTick();
        xo = x;
        yo = y;
        zo = z;
        ageO = age;
        if (age++ >= this.lifetime) {
            remove();
        } else {
            setSpriteFromAge(this.sprites);
        }
        int limit = 2;
        float life = Math.max(0, lifetime - limit);
        float ageTime = Math.max(0, age - limit);
        float ageTimeO = Math.max(0, ageO - limit);
        float a0 = (ageTime / life);
        float a1 = (ageTimeO / life);
//        float a0 = (float) age / lifetime;
//        float a1 = (float) ageO / lifetime;
        float a2 = Mth.lerp(partialTick, a1, a0);
//        a2 = MathFunc.Easing.easeInSine.apply(a2);
//        a2 = invertShrink ? MathFunc.Easing.easeInExpo.apply(a2) : MathFunc.Easing.easeOutExpo.apply(a2);
//        a2 = invertShrink ? MathFunc.Easing.easeOutExpo.apply(a2) : MathFunc.Easing.easeInExpo.apply(a2);
        a2 = invertShrink ? a2 : MathFunc.Easing.easeInExpo.apply(a2);

//        alpha = invertShrink ? a2 : 1 - a2;
        alpha = 1 - a2;
//        alpha = Mth.clamp(invertShrink ? a2 : 1 - a2, 0, 1);
    }

    @Override
    public float getQuadSize(float partialTick) {
        float a0 = (float) age / lifetime;
        float a1 = (float) ageO / lifetime;
        float a2 = Mth.lerp(partialTick, a1, a0);
        a2 = invertShrink ? MathFunc.Easing.easeInExpo.apply(a2) : MathFunc.Easing.easeOutExpo.apply(a2);
        if (invertShrink) a2 -= 1;
        return quadSize * a2;
    }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new AccumulateSunParticle(pLevel, pX, pY, pZ, pXSpeed, sprites, false);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public static class ProviderShrink implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public ProviderShrink(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType pType, @NotNull ClientLevel pLevel, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new AccumulateSunParticle(pLevel, pX, pY, pZ, pXSpeed, sprites, true);
        }
    }
}

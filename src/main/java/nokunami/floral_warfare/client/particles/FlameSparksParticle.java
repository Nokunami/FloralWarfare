package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class FlameSparksParticle extends TextureSheetParticle {
    private final SpriteSet sprites;

    public FlameSparksParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ);
//        this.lifetime = 11;
//        this.friction = 0.7F;
//        this.gravity = -0.5F;
//        this.xd *= 0.1;
//        this.yd *= 0.1;
//        this.zd *= 0.1;
//        this.xd += pXSpeed;
//        this.yd += pYSpeed;
//        this.zd += pZSpeed;
        lifetime = level.random.nextIntBetweenInclusive(20, 80);
        xd = xd * (double)0.01F + pXSpeed;
        yd = yd * (double)0.01F + pYSpeed;
        zd = zd * (double)0.01F + pZSpeed;
        x += (random.nextFloat() - random.nextFloat()) * 0.05F;
        y += (random.nextFloat() - random.nextFloat()) * 0.05F;
        z += (random.nextFloat() - random.nextFloat()) * 0.05F;
//        gravity = 0.1F;
//        friction = 0.8F;
        friction = Mth.randomBetween(level.random, 0.5F, 0.8F);
        hasPhysics = false;
        sprites = spriteSet;
        setSpriteFromAge(spriteSet);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (age++ >= lifetime) {
            remove();
        } else {
            setSpriteFromAge(sprites);
            xd *= this.friction;
            yd *= this.friction;
            zd *= this.friction;
            move(xd, yd, zd);

            if (onGround) {
                xd *= 0.7F;
                zd *= 0.7F;
            }
        }
        alpha -= 0.075F;
    }

    @Override protected int getLightColor(float partialTick) { return 15728880; }

    @Override
    public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new FlameSparksParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprites);
        }
    }
}

package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class SporeFumeParticle extends TextureSheetParticle {
    boolean decaySpeed;

    public SporeFumeParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, boolean decaySpeed) {
        super(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
        lifetime = 20;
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
        this.decaySpeed = decaySpeed;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
        } else {
            xd *= this.friction;
            yd *= this.friction;
            zd *= this.friction;
            move(this.xd, this.yd, this.zd);

            if (this.onGround) {
                this.xd *= 0.7F;
                this.zd *= 0.7F;
            }

        }
        if (alpha > 0 && age > 9) {
            alpha -= 0.075F;
        }
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            SporeFumeParticle particle = new SporeFumeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, true);
            particle.pickSprite(this.sprite);
            particle.scale(0.75F);
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public record SmallSporeProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            SporeFumeParticle particle = new SporeFumeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, true);
            particle.pickSprite(this.sprite);
            particle.scale(0.5F);
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public record SmallSporeProvider1(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            SporeFumeParticle particle = new SporeFumeParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, true);
            particle.pickSprite(this.sprite);
            particle.scale(0.25F);
            particle.xd += pXSpeed;
            particle.yd += pYSpeed;
            particle.zd += pZSpeed;
            return particle;
        }
    }
}
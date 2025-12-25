package nokunami.floral_warfare.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class SporeFumeParticle extends TextureSheetParticle {
    boolean decaySpeed;

    public SporeFumeParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, boolean decaySpeed) {
        super(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
        this.lifetime = 20;
        this.decaySpeed = decaySpeed;
    }

    @Override
    public void tick() {
        super.tick();
        if (alpha > 0 && age > 9) {
            alpha -= 0.075F;
            if (decaySpeed) {
                if (xd > 0) xd -= xd / 4; else xd = 0;
//                if (yd > 0) yd -= yd / 2; else yd = 0;
                if (zd > 0) zd -= zd / 4; else zd = 0;
            }
        }
        yd = 0;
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

package nokunami.floral_warfare.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class NutChipParticle extends TextureSheetParticle {
    private final SpriteSet set;

    public NutChipParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet set) {
        super(level, pX, pY, pZ);
        this.lifetime = 11;
        this.friction = 0.7F;
        this.gravity = 0.95F;
        this.xd *= 0.1;
        this.yd *= 0.1;
        this.zd *= 0.1;
        this.xd += pXSpeed;
        this.yd += pYSpeed;
        this.zd += pZSpeed;
        this.set = set;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.age < 1) this.pickSprite(set);
        alpha -= 0.075F;
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
    public record BigChunkProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            NutChipParticle particle = new NutChipParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.scale(0.3F);
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public record ChunkProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            NutChipParticle particle = new NutChipParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.scale(0.25F);
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public record ChipProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            NutChipParticle particle = new NutChipParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.scale(0.2F);
            return particle;
        }
    }
}

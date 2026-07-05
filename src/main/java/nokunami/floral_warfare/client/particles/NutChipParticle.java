package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class NutChipParticle extends TextureSheetParticle {
    private final SpriteSet set;

    public NutChipParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ);
        lifetime = 11;
        friction = 0.7F;
        gravity = 0.95F;
        xd *= 0.1;
        yd *= 0.1;
        zd *= 0.1;
        xd += pXSpeed;
        yd += pYSpeed;
        zd += pZSpeed;
        set = spriteSet;
        setSpriteFromAge(spriteSet);
    }

    @Override
    public void tick() {
        super.tick();
        if (age < 1) setSpriteFromAge(set);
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
            particle.scale(1F);
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public record ChunkProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            NutChipParticle particle = new NutChipParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.scale(0.75F);
            return particle;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public record ChipProvider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            NutChipParticle particle = new NutChipParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprite);
            particle.scale(0.7F);
            return particle;
        }
    }
}

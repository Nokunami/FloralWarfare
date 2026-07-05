package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class SleepingParticle extends TextureSheetParticle {
    private float rotSpeed;

    public SleepingParticle(ClientLevel level, double pX, double pY, double pZ) {
        super(level, pX, pY, pZ);
        this.lifetime = 40;
        int random = level.random.nextIntBetweenInclusive(0, 1);
        this.alpha = 0;
        if (random > 0) {
            this.rotSpeed = 2;
        } else this.rotSpeed = -2;
        this.roll = 0;
    }

    @Override
    public void tick() {
        super.tick();
        if (roll >= 0.5F) {
            this.rotSpeed = -2;
        } else if (roll >= 0.25F) {
            this.rotSpeed = -1;
        } else if (roll <= -0.5F) {
            this.rotSpeed = 2;
        } else if (roll <= -0.25F) {
            this.rotSpeed = 1;
        }
        this.oRoll = this.roll;
        this.roll += (float) Math.PI * this.rotSpeed * 0.02F;
        if (age < 15) if (alpha < 1) alpha += 0.05F;
        if (age > 26) if (alpha > 0) alpha -= 0.05F;
        this.y += 0.05F;
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
        public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            SleepingParticle sleep = new SleepingParticle(level, pX, pY, pZ);
            sleep.pickSprite(this.sprite);
            return sleep;
        }
    }
}

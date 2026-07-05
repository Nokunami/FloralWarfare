package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class SolarSparkParticle extends TextureSheetParticle {
    private float rotSpeed;

    public SolarSparkParticle(ClientLevel level, double pX, double pY, double pZ) {
        super(level, pX, pY, pZ);
        lifetime = 30;
        scale(0);
        int random = level.random.nextIntBetweenInclusive(0, 1);
        this.alpha = 0;
        if (random > 0) {
            rotSpeed = 2;
        } else rotSpeed = -2;
        roll = 0;
    }

    @Override
    public void tick() {
        super.tick();
        if (getQuadSize(0) <= 0) scale(getQuadSize(0) + 0.1F);
//        if (roll >= 0.5F) {
//            this.rotSpeed = -2;
//        } else if (roll >= 0.25F) {
//            this.rotSpeed = -1;
//        } else if (roll <= -0.5F) {
//            this.rotSpeed = 2;
//        } else if (roll <= -0.25F) {
//            this.rotSpeed = 1;
//        }
//        this.oRoll = this.roll;
//        this.roll += (float) Math.PI * this.rotSpeed * 0.02F;

//        if (age < 15) if (alpha < 1) alpha += 0.05F;
//        if (age > 26) if (alpha > 0) alpha -= 0.05F;
        if (age > 15) alpha += 0.06F;
        if (age < 5) this.y -= 0.1F;
        else if (age > 6) y = y + 0.05F;
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            SleepingParticle sleep = new SleepingParticle(level, pX, pY, pZ);
            sleep.pickSprite(sprite);
            return sleep;
        }
    }
}
package nokunami.floral_warfare.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class DoomCloudParticle extends TextureSheetParticle {
    private final double[] origin = new double[]{0, 0, 0};

    public DoomCloudParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
        super(level, pX, pY, pZ);
        this.lifetime = 100;
        this.friction = 0.7F;
        this.gravity = -0.015F;
        this.xd += pXSpeed;
        this.yd += pYSpeed;
        this.zd += pZSpeed;
        origin[0] = pX;
        origin[1] = pY;
        origin[2] = pZ;
    }

    @Override
    public void tick() {
        super.tick();
        alpha -= 0.01F;
        double oriX = origin[0];
        double oriY = origin[1];
        double oriZ = origin[2];
        double retX = 0;
        double retY = 0;
        double retZ = 0;
        if (lifetime > 20) {
            retX = setReturnOffset(x, oriX) / 40;
//            retY = setReturnOffset(y, oriY) / 40;
            retZ = setReturnOffset(z, oriZ) / 40;
        }
        x += retX;
//        y += retY;
        z += retZ;
    }

    public double setReturnOffset(double value, double bounds) {
        double ret;
        if (outOfBoundsPos(value, bounds)) {
            ret = value - bounds;
        } else {
            ret = bounds - value;
        }
        return ret;
    }

    public boolean outOfBoundsPos(double value, double bounds) {
        return value > bounds;
    }

    public boolean outOfBoundsNeg(double value, double bounds) {
        return value < bounds;
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            DoomCloudParticle particle = new DoomCloudParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
            particle.pickSprite(this.sprite);
            particle.scale(4F);
            return particle;
        }
    }
}
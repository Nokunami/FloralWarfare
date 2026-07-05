package nokunami.floral_warfare.client.particles;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class DoomCloudParticle extends TextureSheetParticle {
    private final double[] origin = new double[]{0, 0, 0};
    private float rotSpeed;
    private final float spinAcceleration;

    public DoomCloudParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
        super(level, pX, pY, pZ);
        lifetime = 80 + level.random.nextInt(40);
        friction = 0.7F;
        gravity = -(0.1F + Mth.randomBetween(level.random, 0, 0.5F));
        xd += pXSpeed;
        yd += pYSpeed;
        zd += pZSpeed;
        origin[0] = pX;
        origin[1] = pY;
        origin[2] = pZ;
        quadSize = 2;
        rotSpeed = (float) Math.toRadians(random.nextBoolean() ? -30.0D : 30.0D);
        spinAcceleration = (float) Math.toRadians(random.nextBoolean() ? -5.0D : 5.0D);
    }

    @Override
    public void tick() {
        super.tick();
//        alpha -= 0.01F;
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
        int limit = 80;
        float life = Math.max(0, lifetime - limit);
        float ageTime = Math.max(0, age - limit);
        alpha = 1 - (ageTime / life);

        rotSpeed += spinAcceleration / 20.0F;
        oRoll = roll;
        roll += rotSpeed / 20.0F;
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

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }
    @Override protected int getLightColor(float partialTick) { return 15728880; }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprite) implements ParticleProvider<SimpleParticleType> {

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            DoomCloudParticle particle = new DoomCloudParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed);
            particle.pickSprite(sprite);
            return particle;
        }
    }
}
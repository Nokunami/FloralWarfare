package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.client.particles.abstractParticles.AbstractFWParticle;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class SpookShockwaveParticle extends AbstractFWParticle {
    private static final Vector3f ROTATION_VECTOR = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();

    public SpookShockwaveParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
        setRenderType(ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT);
        fullBright();
        addFadePoints(
                new particleKeyframe(0, 0, Easing.easeInExpo),
                new particleKeyframe(0.1, 1),
                new particleKeyframe(0.65, 1, Easing.easeOutExpo),
                new particleKeyframe(1, 0)
        );
        addScalePoints(
                new particleKeyframe(0, 0, Easing.easeOutCirc),
                new particleKeyframe(1, 1)
        );
        lifetime = 20;
        xd += pXSpeed;
        yd += pYSpeed;
        zd += pZSpeed;
        quadSize = 3;
    }

//    @Override
//    public void positionTick() {
//        xo = x;
//        yo = y;
//        zo = z;
//
//        yd -= 0.04 * gravity;
//        if (speedUpWhenYMotionIsBlocked && y == yo) {
//            xd *= 1.1;
//            zd *= 1.1;
//        }
//
//        xd *= friction;
//        yd *= friction;
//        zd *= friction;
//        if (onGround) {
//            xd *= 0.7F;
//            zd *= 0.7F;
//        }
//    }

//    @Override
//    public float getAlpha(float partialTick) {
//        float s = (float) age / lifetime;
//        float sO = (float) ageO / lifetime;
//        float qs = Mth.lerp(partialTick, sO, s);
//        qs = Easing.easeInExpo.apply(qs);
//        return alpha *= 1 - qs;
//    }

//    @Override
//    public float getQuadSize(float partialTick) {
//        float s = (float) age / lifetime;
//        float sO = (float) ageO / lifetime;
//        float qs = Mth.lerp(partialTick, sO, s);
//        qs = Easing.easeOutExpo.apply(qs);
////        if (invertShrink) qs -= 1;
//        return quadSize * qs;
//    }

    @Override
    public void render(@NotNull VertexConsumer consumer, @NotNull Camera camera, float partialTicks) {
        renderParticle(consumer, camera, partialTicks, q -> q.mul(Axis.XP.rotationDegrees(90)));
        renderParticle(consumer, camera, partialTicks, q -> q.mul(Axis.XP.rotationDegrees(270)));
    }

    @Override
    protected void renderParticle(VertexConsumer consumer, Camera camera, float partialTick, Consumer<Quaternionf> quaternion) {
        Vec3 vec3 = camera.getPosition();
        float f = (float) (Mth.lerp(partialTick, xo, x) - vec3.x());
        float f1 = (float) (Mth.lerp(partialTick, yo, y) - vec3.y());
        float f2 = (float) (Mth.lerp(partialTick, zo, z) - vec3.z());
//        Quaternionf quaternionf = camera.rotation();
//        if (roll != 0) quaternionf.rotateZ(Mth.lerp(partialTicks, oRoll, roll));
        Quaternionf quaternionf = (new Quaternionf()).setAngleAxis(0, ROTATION_VECTOR.x(), ROTATION_VECTOR.y(), ROTATION_VECTOR.z());
        quaternion.accept(quaternionf);

        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1, -1, 0), new Vector3f(-1, 1, 0), new Vector3f(1, 1, 0), new Vector3f(1, -1, 0)};
        float f3 = getQuadSize(partialTick);

        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.rotate(quaternionf);
            vector3f.mul(f3);
            vector3f.add(f, f1, f2);
        }

        float f6 = getU0();
        float f7 = getU1();
        float f4 = getV0();
        float f5 = getV1();
        float alpha = getAlpha(partialTick);
        int light = getLightColor(partialTick);
        vertex(consumer, avector3f[0], f7, f5, alpha, light);
        vertex(consumer, avector3f[1], f7, f4, alpha, light);
        vertex(consumer, avector3f[2], f6, f4, alpha, light);
        vertex(consumer, avector3f[3], f6, f5, alpha, light);
    }

    @OnlyIn(Dist.CLIENT)
    public record Provider(SpriteSet sprites) implements ParticleProvider<SimpleParticleType> {
        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new SpookShockwaveParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprites);
        }
    }
}
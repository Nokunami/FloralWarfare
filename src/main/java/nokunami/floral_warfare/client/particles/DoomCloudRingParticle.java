package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class DoomCloudRingParticle extends TextureSheetParticle {
    private final SpriteSet sprites;
    private static final Vector3f ROTATION_VECTOR = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();
    private static final Vector3f TRANSFORM_VECTOR = new Vector3f(-1, -1, 0);
    private static final float MAGICAL_X_ROT = 1.0472F;

    public DoomCloudRingParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ);
        lifetime = 20;
        xd += pXSpeed;
        yd += pYSpeed;
        zd += pZSpeed;
        quadSize = 3;
        sprites = spriteSet;
        setSpriteFromAge(sprites);
    }

    @Override
    public void tick() {
        defaultTick();
        alpha();
        if (age >= lifetime) remove();
        else setSpriteFromAge(sprites);
//        quadSize += 0.125F;
        quadSize += 0.25F;
    }

    public void defaultTick() {
        xo = x;
        yo = y;
        zo = z;
        if (age++ >= lifetime) {
            remove();
        } else {
            yd -= 0.04D * gravity;
            move(xd, yd, zd);
            if (speedUpWhenYMotionIsBlocked && y == yo) {
                xd *= 1.1D;
                zd *= 1.1D;
            }

            xd *= friction;
            yd *= friction;
            zd *= friction;
            if (onGround) {
                xd *= 0.7F;
                zd *= 0.7F;
            }

        }
    }

    public void alpha() {
//        int limit = 60;
        int limit = lifetime / 2;
        float life = Math.max(0, lifetime - limit);
        float ageTime = Math.max(0, age - limit);
        alpha = 1 - (ageTime / life);
        alpha = 1 - ((float) Math.max(0, age - limit) / Math.max(0, lifetime - limit));
    }

    @Override
    public void render(@NotNull VertexConsumer consumer, @NotNull Camera camera, float partialTick) {
        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.mul(Axis.XP.rotationDegrees(90)));
        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.mul(Axis.XP.rotationDegrees(270)));
    }

    private void renderRotatedParticle1(VertexConsumer consumer, Camera camera, float partialTick, Consumer<Quaternionf> quaternion) {
        Vec3 vec3 = camera.getPosition();
        float f = (float)(Mth.lerp(partialTick, xo, x) - vec3.x());
        float f1 = (float)(Mth.lerp(partialTick, yo, y) - vec3.y());
        float f2 = (float)(Mth.lerp(partialTick, zo, z) - vec3.z());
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
        int j = getLightColor(partialTick);
        consumer.vertex(avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).uv(f7, f5).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
        consumer.vertex(avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).uv(f7, f4).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
        consumer.vertex(avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).uv(f6, f4).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
        consumer.vertex(avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).uv(f6, f5).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
    }

    private void renderRotatedParticle(VertexConsumer consumer, Camera camera, float partialTick, Consumer<Quaternionf> quaternion) {
        Vec3 vec3 = camera.getPosition();
        float f = (float)(Mth.lerp(partialTick, xo, x) - vec3.x());
        float f1 = (float)(Mth.lerp(partialTick, yo, y) - vec3.y());
        float f2 = (float)(Mth.lerp(partialTick, zo, z) - vec3.z());
        Quaternionf quaternionf = (new Quaternionf()).setAngleAxis(0, ROTATION_VECTOR.x(), ROTATION_VECTOR.y(), ROTATION_VECTOR.z());
        quaternion.accept(quaternionf);
        quaternionf.transform(TRANSFORM_VECTOR);
        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1, -1, 0), new Vector3f(-1, 1, 0), new Vector3f(1, 1, 0), new Vector3f(1, -1, 0)};
        float f3 = getQuadSize(partialTick);

        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.rotate(quaternionf);
            vector3f.mul(f3);
            vector3f.add(f, f1, f2);
        }

        int j = getLightColor(partialTick);
        makeCornerVertex(consumer, avector3f[0], getU1(), getV1(), j);
        makeCornerVertex(consumer, avector3f[1], getU1(), getV0(), j);
        makeCornerVertex(consumer, avector3f[2], getU0(), getV0(), j);
        makeCornerVertex(consumer, avector3f[3], getU0(), getV1(), j);
    }

    private void makeCornerVertex(VertexConsumer pConsumer, Vector3f pVertex, float pU, float pV, int pPackedLight) {
        pConsumer.vertex(pVertex.x(), pVertex.y(), pVertex.z()).uv(pU, pV).color(rCol, gCol, bCol, alpha).uv2(pPackedLight).endVertex();
    }

    @Override public boolean shouldCull() { return false; }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }
    @Override protected int getLightColor(float partialTick) { return 15728880; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DoomCloudRingParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprites);
        }
    }
}
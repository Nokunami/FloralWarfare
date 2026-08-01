package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class DoomCloudStemParticle extends DoomCloudRingParticle {
    private static final Vector3f ROTATION_VECTOR = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();
    private static final Vector3f TRANSFORM_VECTOR = new Vector3f(-1, -1, 0);
    private static final float MAGICAL_X_ROT = 1.0472F;
    float yScale = 10;

    public DoomCloudStemParticle(ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed, SpriteSet spriteSet) {
        super(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, spriteSet);
        lifetime = 80;
        xd += pXSpeed;
        yd += pYSpeed;
        zd += pZSpeed;
        quadSize = 2;
    }

    @Override
    public void tick() {
        defaultTick();
        alpha();
        yScale += 0.05F;
        y += 0.1F;
    }

    @Override
    public void alpha() {
//        int limit = (int) (lifetime / 1.5);
        int limit = (int) (lifetime * 0.75);
        float life = Math.max(0, lifetime - limit);
        float ageTime = Math.max(0, age - limit);
        alpha = 1 - (ageTime / life);
    }

    @Override
    public void render(@NotNull VertexConsumer consumer, @NotNull Camera camera, float partialTick) {
//        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.mul(Axis.XP.rotationDegrees(0).rotationY((float) Math.toRadians(45))));
//        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.mul(Axis.XP.rotationDegrees(180).rotationY((float) Math.toRadians(45))));

//        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.rotationYXZ((float) Math.toRadians(45), 0, 0));
//        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.rotationYXZ((float) Math.toRadians(45), (float) Math.toRadians(180), 0));
//        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.rotationYXZ((float) Math.toRadians(-45), 0, 0));
//        renderRotatedParticle1(consumer, camera, partialTick, (q) -> q.rotationYXZ((float) Math.toRadians(-45), (float) Math.toRadians(180), 0));
        renderRotatedParticle1(consumer, camera, partialTick, (q) -> {});
    }

    private void renderRotatedParticle1(VertexConsumer consumer, Camera camera, float partialTick, Consumer<Quaternionf> quaternion) {
        Vec3 vec3 = camera.getPosition();
        float f = (float)(Mth.lerp(partialTick, xo, x) - vec3.x());
        float f1 = (float)(Mth.lerp(partialTick, yo, y) - vec3.y());
        float f2 = (float)(Mth.lerp(partialTick, zo, z) - vec3.z());
        Quaternionf quaternionf = (new Quaternionf()).setAngleAxis(0, ROTATION_VECTOR.x(), ROTATION_VECTOR.y(), ROTATION_VECTOR.z());
        quaternion.accept(quaternionf);
        quaternionf.rotateY(camera.getYRot() * -Mth.DEG_TO_RAD);

        Vector3f[] avector3f = new Vector3f[]{new Vector3f(-1, -1, 0), new Vector3f(-1, 1, 0), new Vector3f(1, 1, 0), new Vector3f(1, -1, 0)};
        float f3 = getQuadSize(partialTick);

        for(int i = 0; i < 4; ++i) {
            Vector3f vector3f = avector3f[i];
            vector3f.rotate(quaternionf);
//            vector3f.mul(f3);
            vector3f.mul(f3, yScale, f3);
//            vector3f.y = yScale;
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

    @Override public boolean shouldCull() { return false; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet spriteSet) { sprites = spriteSet; }

        public Particle createParticle(@NotNull SimpleParticleType type, @NotNull ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            return new DoomCloudStemParticle(level, pX, pY, pZ, pXSpeed, pYSpeed, pZSpeed, sprites);
        }
    }
}
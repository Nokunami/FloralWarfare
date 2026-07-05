package nokunami.floral_warfare.client.particles;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.MathFunc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.Optional;
import java.util.function.Consumer;

public class ElectricChainParticle extends TextureSheetParticle {
    private static final Vector3f ROTATION_VECTOR = (new Vector3f(0.5F, 0.5F, 0.5F)).normalize();
    private final Vec3 target;
    private final float initialWidth;
    private final float width;
    private final int speed;
    private final float fade;

    protected ElectricChainParticle(ClientLevel level, double pX, double pY, double pZ,
                                    float redC, float blueC, float greenC,
                                    Vec3 endPos,
                                    float startingWidth, float endingWidth,
                                    int particleSpeed, int life, float fadeDuration) {
        super(level, pX, pY, pZ);
        rCol = redC; gCol = blueC; bCol = greenC;
        target = endPos;
        initialWidth = startingWidth; width = endingWidth;
        speed = particleSpeed; lifetime = life; fade = fadeDuration;
        quadSize = 1;
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTick) {
        Vec3 vec3 = camera.getPosition();
//        float f = (float) (Mth.lerp(partialTick, this.xo, this.x) - vec3.x());
//        float f1 = (float) (Mth.lerp(partialTick, this.yo, this.y) - vec3.y());
//        float f2 = (float) (Mth.lerp(partialTick, this.zo, this.z) - vec3.z());

        var pos = getPos();
        Vec3 delta = target.subtract(pos);
//        Vec3 delta = target.subtract(new Vec3(x, y, z));
        var rot = MathFunc.rotationFromDirection(delta.normalize());

        var pose = new PoseStack();

        pose.translate(pos.x, pos.y, pos.z);
        float quadScale = this.getQuadSize(partialTick);
        pose.scale(quadScale, quadScale, quadScale);

        pose.mulPose(Axis.YP.rotation(rot.x));
        pose.mulPose(Axis.XP.rotation(rot.y));
        drawCross(consumer, pose, camera, partialTick);
    }

    private void applyRotation(Quaternionf quaternionf, double rotation) {
//        quaternionf.mul(Axis.XP.rotation(rX));
//        quaternionf.mul(Axis.YP.rotation(rY));
//        quaternionf.mul(Axis.ZP.rotation(rZ));
        var pos = getPos();
        Vec3 delta = target.subtract(pos);
        var rot = MathFunc.rotationFromDirection(delta.normalize());
//        quaternionf.rotateXYZ(rot.x, rot.y, 0);
        quaternionf.mul(Axis.XP.rotationDegrees((float) rotation));
    }

    private void drawCross(VertexConsumer consumer, PoseStack pose, Camera camera, float partialTick) {
        pose.pushPose();
        plane(consumer, pose.last(), camera, partialTick, q -> applyRotation(q, 0));
        plane(consumer, pose.last(), camera, partialTick, q -> applyRotation(q, 90));
        plane(consumer, pose.last(), camera, partialTick, q -> applyRotation(q, 180));
        plane(consumer, pose.last(), camera, partialTick, q -> applyRotation(q, 270));
        pose.popPose();
    }

    private void plane(VertexConsumer consumer, PoseStack.Pose pose, Camera camera, float partialTick, Consumer<Quaternionf> quaternion) {
        var matrix4f = pose.pose();
        Vec3 vec3 = camera.getPosition();
        float f = (float)(Mth.lerp(partialTick, xo, x) - vec3.x());
        float f1 = (float)(Mth.lerp(partialTick, yo, y) - vec3.y());
        float f2 = (float)(Mth.lerp(partialTick, zo, z) - vec3.z());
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
        consumer.vertex(matrix4f, avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).uv(f7, f5).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
        consumer.vertex(matrix4f, avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).uv(f7, f4).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
        consumer.vertex(matrix4f, avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).uv(f6, f4).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
        consumer.vertex(matrix4f, avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).uv(f6, f5).color(rCol, gCol, bCol, alpha).uv2(j).endVertex();
    }

    @Override public @NotNull ParticleRenderType getRenderType() { return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT; }
    @Override public int getLightColor(float pPartialTick) { return 15728880; }
    @Override public boolean shouldCull() { return false; }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<ElectricChainParticleOption> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet set) { spriteSet = set; }

        @Override
        public @Nullable Particle createParticle(ElectricChainParticleOption option, ClientLevel level, double pX, double pY, double pZ, double pXSpeed, double pYSpeed, double pZSpeed) {
            var particle = new ElectricChainParticle(level, pX, pY, pZ,
                    option.getRed(), option.getBlue(), option.getGreen(),
                    option.getEndPos(),
                    option.getInitialWidth(), option.getWidth(),
                    option.getSpeed(), option.getLife(), option.getFade());
            particle.pickSprite(spriteSet);
            return particle;
        }
    }
}
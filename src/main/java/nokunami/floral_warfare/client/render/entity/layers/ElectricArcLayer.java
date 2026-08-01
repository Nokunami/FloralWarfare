package nokunami.floral_warfare.client.render.entity.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.MathFunc;
import nokunami.floral_warfare.api.client.IArcInfo;
import nokunami.floral_warfare.client.render.FWRenderType;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;
import static nokunami.floral_warfare.FloralWarfare.fwId;

public class ElectricArcLayer<T extends Entity & IArcInfo, M extends EntityModel<T>> extends RenderLayer<T, M> {
//    EntityRenderDispatcher renderDispatcher;

    int randomOffset;
    int speed;
    Vec3 pos = Vec3.ZERO;
    Vec3 posO;
    Vec3 target;
    float rCol = 1, gCol = 1, bCol = 1;
    float red = 1, green = 1, blue = 1;
    float timeToFade;
    float alpha = 1;

    private static final float ZIGZAG_AMPLITUDE = 0.1f; // world-space units; raise/lower to taste
    private static final int ZIGZAG_MIN_INTERVAL = 1;   // fewest segments per zig
    private static final int ZIGZAG_MAX_INTERVAL = 4;   // most segments per zig (exclusive upper bound below)

    public ElectricArcLayer(RenderLayerParent<T, M> renderer/*, EntityRenderDispatcher dispatcher*/) {
        super(renderer);
//        renderDispatcher = dispatcher;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
//        new ElectricArcRender(entity.position().add(0, 5, 0)).render(poseStack, buffer/*, renderDispatcher.camera*/, partialTick);

        var consumer = buffer.getBuffer(FWRenderType.additive(FloralWarfare.fwId("textures/particle/electric_chain.png")));
        float quadScale = 1;
        var info = entity.arcInfo();
        if (!info.shouldRender) return;

        poseStack.scale(quadScale, quadScale, quadScale);

        poseStack.pushPose();

        float coreWidth = 0.11f;
        float outlineWidth = coreWidth * 1.8f;
        float outlineWidth1 = coreWidth * 2.4f;

//        int fade = (int) (lifetime * timeToFade);
//        float baseAlpha = 1 - ((float) Math.max(0, age - fade) / Math.max(0, lifetime - fade));
        float baseAlpha = info.alpha;
        var start = entity.position();

        setRGBA(1, 1, 1, 1);
        this.alpha = baseAlpha;
        arc(entity, consumer, poseStack, coreWidth, start, info);

        setRGBA(info.red, info.green, info.blue, 0.25F);
        this.alpha = baseAlpha * 0.5f;
        arc(entity, consumer, poseStack, outlineWidth, start, info);

        setRGBA(info.red, info.green, info.blue, 0.125F);
        this.alpha = baseAlpha * 0.25f;
        arc(entity, consumer, poseStack, outlineWidth1, start, info);

        poseStack.popPose();
    }

    private float[] computeZigZagOffsets(int segments, RandomSource randomSource) {
        float[] offsets = new float[segments];
        float side = 1f;
        int i = 0;
        while (i < segments) {
            int interval = ZIGZAG_MIN_INTERVAL + randomSource.nextInt(ZIGZAG_MAX_INTERVAL - ZIGZAG_MIN_INTERVAL + 1);
            for (int j = 0; j < interval && i < segments; j++, i++) {
                float taper = Mth.sin(Mth.PI * (i + 1) / segments);
                offsets[i] = side * taper * ZIGZAG_AMPLITUDE;
            }
            side = -side;
        }
        return offsets;
    }

    private void setRGBA(float r, float g, float b, float a) {
        this.rCol = r * a;
        this.gCol = g * a;
        this.bCol = b * a;
        this.alpha = a;
    }

    private void arc(T entity, VertexConsumer consumer, PoseStack poseStack, float tubeWidth, Vec3 pos, ArcInfo info) {
//        int random = ((randomOffset) * speed);
        int random = (entity.getId() * entity.tickCount);
        RandomSource randomSource = RandomSource.create(random);
//        if (entity.tickCount % 10 == 0)
//            random =
//        RandomSource randomSource = RandomSource.create(random);
        Vec3 origin = Vec3.ZERO;
        Vec3 end = info.target.subtract(pos);
        double distance = end.length();
        int segments = (int) (Math.max(2, distance * 2));
        double distancePerSegment = distance / segments;
        Vec3 direction = end.normalize();

        // Build a basis that's perpendicular to the beam direction, so offsets
        // push sideways relative to the bolt no matter which way it's pointed.
        Vec3 arbitrary = Math.abs(direction.y) < 0.99 ? new Vec3(0, 1, 0) : new Vec3(1, 0, 0);
        Vec3 right = direction.cross(arbitrary).normalize();
        Vec3 up = direction.cross(right).normalize();

        // Independent zig-zag offsets on BOTH perpendicular axes, so the bolt kinks
        // in two dimensions (like a real bolt weaving left/right AND up/down)
        // instead of wobbling back and forth along a single flat line.
        float[] offsetsRight = computeZigZagOffsets(segments, randomSource);
        float[] offsetsUp = computeZigZagOffsets(segments, randomSource);

        // Keep every point along the bolt so drawBranches() can fork real
        // offshoots off the actual zig-zagged path instead of the straight line.
        Vec3[] points = new Vec3[segments + 1];
        points[0] = origin;

        Vec3 start = origin;
        for (int i = 0; i < segments; i++) {
            // Where this segment would land if the bolt were perfectly straight.
            Vec3 straightPoint = origin.add(direction.scale(distancePerSegment * (i + 1)));
            Vec3 segmentEnd = straightPoint.add(right.scale(offsetsRight[i])).add(up.scale(offsetsUp[i]));
            points[i + 1] = segmentEnd;

            drawTube(consumer, poseStack, start, segmentEnd, tubeWidth);

            start = segmentEnd;
        }

        drawBranches(consumer, poseStack, points, direction, right, up, tubeWidth, randomSource);
    }

    /**
     * Grows a handful of forking offshoots directly off the main bolt's actual
     * (already zig-zagged) points, the way a real lightning bolt spits off
     * branches partway along its length.
     */
    private void drawBranches(VertexConsumer consumer, PoseStack poseStack,
                              Vec3[] points, Vec3 direction, Vec3 right, Vec3 up,
                              float tubeWidth, RandomSource randomSource) {
        int branchCount = 2 + randomSource.nextInt(3); // 2-4 branches off the main bolt

        for (int b = 0; b < branchCount; b++) {
            // Somewhere along the main bolt, not right at the very start or end.
            int fromIndex = 1 + randomSource.nextInt(Math.max(1, points.length - 2));
            Vec3 branchStart = points[fromIndex];

            // Branches shoot off at an angle from the main direction rather than
            // straight sideways, the way real lightning offshoots still generally
            // point onward but peel away from the main channel.
            float branchAngle = ((float) Math.PI / 6f) + randomSource.nextFloat() * ((float) Math.PI / 3f); // 30-90 degrees off-axis
            float spinAngle = randomSource.nextFloat() * ((float) Math.PI * 2);
            Vec3 sideways = right.scale(Mth.cos(spinAngle)).add(up.scale(Mth.sin(spinAngle)));
            Vec3 branchDir = direction.scale(Mth.cos(branchAngle)).add(sideways.scale(Mth.sin(branchAngle))).normalize();

            float branchLength = 0.6f + randomSource.nextFloat() * 1.2f; // noticeably shorter than the main bolt
            float branchWidth = tubeWidth * 0.55f;

            growBranch(consumer, poseStack, branchStart, branchDir, right, up, branchLength, branchWidth, randomSource, 0);
        }
    }

    /**
     * Draws one branch as a short chain of kinked, tapering segments, and has a
     * chance to fork again into a thinner, shorter sub-branch off its tip —
     * recursing up to a small depth so branches don't grow forever.
     */
    private void growBranch(VertexConsumer consumer, PoseStack poseStack,
                            Vec3 origin, Vec3 direction, Vec3 right, Vec3 up,
                            float length, float width, RandomSource randomSource, int depth) {
        if (depth > 2 || width < 0.01f) {
            return;
        }

        int subSegments = 3 + randomSource.nextInt(3); // 3-5 kinks per branch
        Vec3 start = origin;
        for (int i = 0; i < subSegments; i++) {
            float t = (float) (i + 1) / subSegments;
            float taper = 1f - t; // kink and width shrink as the branch travels outward

            Vec3 straightPoint = origin.add(direction.scale(length * t));
            float kickRight = (randomSource.nextFloat() * 2f - 1f) * 0.25f * taper;
            float kickUp = (randomSource.nextFloat() * 2f - 1f) * 0.25f * taper;
            Vec3 segmentEnd = straightPoint.add(right.scale(kickRight)).add(up.scale(kickUp));

            float segmentWidth = width * (0.3f + 0.7f * taper);
            drawTube(consumer, poseStack, start, segmentEnd, segmentWidth);
            start = segmentEnd;
        }

        // Occasionally fork again, shorter and thinner, off the tip of this branch.
        if (randomSource.nextFloat() < 0.35f) {
            float forkAngle = ((float) Math.PI / 6f) + randomSource.nextFloat() * ((float) Math.PI / 4f);
            float spinAngle = randomSource.nextFloat() * ((float) Math.PI * 2);
            Vec3 sideways = right.scale(Mth.cos(spinAngle)).add(up.scale(Mth.sin(spinAngle)));
            Vec3 forkDir = direction.scale(Mth.cos(forkAngle)).add(sideways.scale(Mth.sin(forkAngle))).normalize();

            growBranch(consumer, poseStack, start, forkDir, right, up, length * 0.55f, width * 0.55f, randomSource, depth + 1);
        }
    }

    private void drawTube(VertexConsumer consumer, PoseStack poseStack, Vec3 start, Vec3 end, float width) {
        Vec3 delta = end.subtract(start);
        float length = (float) delta.length();
        if (length <= 1e-6f) { return; }

        poseStack.pushPose();
        poseStack.translate(start.x, start.y, start.z);
        Vec2 rotation = MathFunc.rotationFromDirection(delta.normalize());
        poseStack.mulPose(Axis.YP.rotation(rotation.y));
        poseStack.mulPose(Axis.XP.rotation(-rotation.x));
        drawCube(new Vec3(0, 0, length), width, width, consumer, poseStack);
        poseStack.popPose();
    }

    private void drawCube(Vec3 p2, float width, float height, VertexConsumer consumer, PoseStack poseStack) {
        poseStack.pushPose();
        for (int i = 0; i < 4; i++) {
            quad(Vec3.ZERO.subtract(0, height * 0.5, 0), p2.subtract(0, height * 0.5, 0), width, 0, consumer, poseStack.last());
            poseStack.mulPose(Axis.ZP.rotation(Mth.HALF_PI));
        }
        poseStack.popPose();
    }

    private void quad(Vec3 pos1, Vec3 pos2, float width, float height, VertexConsumer consumer, PoseStack.Pose pose) {
        var matrix4f = pose.pose();
        var normalMatrix = pose.normal();
        float halfW = width * 0.5F;
        float halfH = height * 0.5F;
        var vPos1 = new Vector3f((float) pos1.x, (float) pos1.y, (float) pos1.z);
        var vPos2 = new Vector3f((float) pos2.x, (float) pos2.y, (float) pos2.z);

        Vector3f[] avector3f = new Vector3f[]{
                new Vector3f(vPos1.x - halfW, vPos1.y - halfH, vPos1.z),
                new Vector3f(vPos1.x + halfW, vPos1.y + halfH, vPos1.z),
                new Vector3f(vPos2.x + halfW, vPos2.y + halfH, vPos2.z),
                new Vector3f(vPos2.x - halfW, vPos2.y - halfH, vPos2.z)
        };

        float f6 = 0;
        float f7 = 0;
        float f4 = 0.5F;
        float f5 = 0;
        int lightColor = FULL_BRIGHT;
//        consumer.vertex(matrix4f, avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).uv(f7, f5).color(rCol, gCol, bCol, alpha).uv2(lightColor).endVertex();
//        consumer.vertex(matrix4f, avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).uv(f7, f4).color(rCol, gCol, bCol, alpha).uv2(lightColor).endVertex();
//        consumer.vertex(matrix4f, avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).uv(f6, f4).color(rCol, gCol, bCol, alpha).uv2(lightColor).endVertex();
//        consumer.vertex(matrix4f, avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).uv(f6, f5).color(rCol, gCol, bCol, alpha).uv2(lightColor).endVertex();
        consumer.vertex(matrix4f, avector3f[0].x(), avector3f[0].y(), avector3f[0].z()).color(rCol, gCol, bCol, alpha).uv(f7, f5).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightColor).normal(normalMatrix, 0, 0, 1).endVertex();
        consumer.vertex(matrix4f, avector3f[1].x(), avector3f[1].y(), avector3f[1].z()).color(rCol, gCol, bCol, alpha).uv(f7, f4).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightColor).normal(normalMatrix, 0, 0, 1).endVertex();
        consumer.vertex(matrix4f, avector3f[2].x(), avector3f[2].y(), avector3f[2].z()).color(rCol, gCol, bCol, alpha).uv(f6, f4).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightColor).normal(normalMatrix, 0, 0, 1).endVertex();
        consumer.vertex(matrix4f, avector3f[3].x(), avector3f[3].y(), avector3f[3].z()).color(rCol, gCol, bCol, alpha).uv(f6, f5).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightColor).normal(normalMatrix, 0, 0, 1).endVertex();
    }

    @Override
    protected @NotNull ResourceLocation getTextureLocation(@NotNull T entity) {
        return fwId("textures/particle/electric_chain.png");
    }

    public static class ArcInfo {
        int randomOffset;
        int speed;
        Vec3 target;
        float red = 0.43F, green = 1, blue = 0.88F;
//        float timeToFade;
        float alpha = 1;
        boolean shouldRender = true;

        public static ArcInfo arcInfo(Vec3 arcTo) {
            return new ArcInfo(arcTo);
        }

        public ArcInfo(Vec3 arcTo) {
            target = arcTo;
        }

        public ArcInfo setRGBA(float r, float g, float b, float a) {
            red = r; green = g; blue = b; alpha = a;
            return this;
        }

        public ArcInfo setOffsetAndSpeed(int offset, int wiggleSpeed) {
            randomOffset = offset;
            speed = wiggleSpeed;
            return this;
        }

        public ArcInfo shouldRender(boolean render) {
            shouldRender = render; return this;
        }
    }
}
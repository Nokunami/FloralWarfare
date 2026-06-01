package nokunami.floral_warfare.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.client.model.SunOrbModel;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.common.entity.sunOrb.AbstractSunOrb;
import org.jetbrains.annotations.NotNull;

public class SunOrbRenderer<T extends AbstractSunOrb> extends EntityRenderer<T> {
    private final SunOrbModel<?> model;
    private final SunOrbModel<?> modelEmissive;

    public SunOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
//        this.shadowRadius = 0.15F;
//        this.shadowStrength = 0.5F;
        model = new SunOrbModel<>(context.bakeLayer(FWModelLayers.SUN_ORB));
        modelEmissive = new SunOrbModel<>(context.bakeLayer(FWModelLayers.SUN_ORB_EMISSIVE));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
//        twoDeeRenderer(entity, poseStack, buffer);
//        threeDeeRenderer(entity, partialTick, poseStack, buffer);
//        modelRenderer(entity, partialTick, poseStack, buffer);
        renderOrb(entity, partialTick, poseStack, buffer, false);
        renderOrb(entity, partialTick, poseStack, buffer, true);
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    private void modelRenderer(T entity, float partialTick, PoseStack poseStack, @NotNull MultiBufferSource buffer) {
        float scaleV = entity.getCount() * 0.5F;
        poseStack.pushPose();
        if (entity.getCount() > 1) poseStack.translate(0, -0.1 * entity.getCount(), 0);
        poseStack.scale(scaleV, scaleV, scaleV);
        poseStack.translate(0, 0.5, 0);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        float f1 = ((float) entity.tickCount + partialTick) * 3.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f1));
        VertexConsumer consumer = buffer.getBuffer(FWRenderType.noShading(getTextureLocation(entity)));
        model.renderToBuffer(poseStack, consumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();

        poseStack.pushPose();
        if (entity.getCount() > 1) poseStack.translate(0, -0.1 * entity.getCount(), 0);
        poseStack.scale(scaleV, scaleV, scaleV);
        poseStack.translate(0, 0.5, 0);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        float f2 = ((float) entity.tickCount + partialTick) * 9.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f2));
        poseStack.mulPose(Axis.YP.rotationDegrees(180));
        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.scale(-1.5F, -1.5F, -1.5F);
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.SUN_ORB[1]));
        model.renderToBuffer(poseStack, vertexconsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
    }

    void renderOrb(T entity, float partialTick, PoseStack poseStack, MultiBufferSource buffer, boolean invert) {
        float scaleV = entity.getCount() * 0.5F;
        poseStack.pushPose();
        if (entity.getCount() > 1) poseStack.translate(0, -0.09 * entity.getCount(), 0);
        poseStack.scale(scaleV, scaleV, scaleV);
        poseStack.translate(0, 0.5, 0);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        if (invert) {
            poseStack.mulPose(Axis.YP.rotationDegrees(((float) entity.tickCount + partialTick) * 9));
            poseStack.mulPose(Axis.YP.rotationDegrees(180));
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1.5F, -1.5F, -1.5F);
        } else {
            poseStack.mulPose(Axis.YP.rotationDegrees(((float) entity.tickCount + partialTick) * 3));
        }
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.SUN_ORB[invert ? 1 : 0]));
        model.renderToBuffer(poseStack, vertexconsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T pEntity) { return FWTextureUtils.SUN_ORB[0]; }
}

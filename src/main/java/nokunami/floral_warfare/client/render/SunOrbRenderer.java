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
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.model.SunOrbModel;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.common.entity.sunOrb.AbstractSunOrb;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class SunOrbRenderer<T extends AbstractSunOrb> extends EntityRenderer<T> {
    private final SunOrbModel<?> model;

    public SunOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
        model = new SunOrbModel<>(context.bakeLayer(FWModelLayers.SUN_ORB));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        renderOrb(entity, partialTick, poseStack, buffer, false);
        renderOrb(entity, partialTick, poseStack, buffer, true);
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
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
        int i = entity.getCount();
        var size = i >= 8 ? "large" : i >= 4 ? "big" : i == 2 ? "base" : "small";
        var path = FloralWarfare.fwId("textures/entity/misc/sun_orb/sun_orb_" + (invert ? "emissive" : "core") + "_" + size + ".png");
//        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.SUN_ORB[invert ? 1 : 0]));
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(path));
        model.renderToBuffer(poseStack, vertexconsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
    }

    @Override public @NotNull ResourceLocation getTextureLocation(@NotNull T pEntity) { return FWTextureUtils.SUN_ORB[0]; }
}

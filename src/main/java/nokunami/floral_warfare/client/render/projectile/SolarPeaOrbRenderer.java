package nokunami.floral_warfare.client.render.projectile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import nokunami.floral_warfare.client.model.SunOrbModel;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import org.jetbrains.annotations.NotNull;

public class SolarPeaOrbRenderer<T extends Entity> extends EntityRenderer<T> {
    private final SunOrbModel<?> model;

    public SolarPeaOrbRenderer(EntityRendererProvider.Context context) {
        super(context);
//        this.shadowRadius = 0.15F;
//        this.shadowStrength = 0.5F;
        model = new SunOrbModel<>(context.bakeLayer(FWModelLayers.SUN_ORB));
    }

    @Override
    public void render(@NotNull T entity, float entityYaw, float partialTick, @NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight) {
        modelRenderer(entity, partialTick, poseStack, buffer);
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    private void modelRenderer(T entity, float partialTick, PoseStack poseStack, @NotNull MultiBufferSource buffer) {
        poseStack.pushPose();
        poseStack.translate(0, 0.125, 0);
//        poseStack.scale(0.75F, 0.75F, 0.75F);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        float f1 = ((float) entity.tickCount + partialTick) * 3.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f1));
        VertexConsumer consumer = buffer.getBuffer(FWRenderType.noShading(getTextureLocation(entity)));
        model.renderToBuffer(poseStack, consumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();

        poseStack.pushPose();
        poseStack.translate(0, 0.125, 0);
        float f2 = ((float) entity.tickCount + partialTick) * 9.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(f2));
        poseStack.mulPose(Axis.YP.rotationDegrees(180));
        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.scale(-1.5F, -1.5F, -1.5F);
        poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.SUN_ORB[1]));
        model.renderToBuffer(poseStack, vertexconsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        poseStack.popPose();
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull T pEntity) {
        return FWTextureUtils.SUN_ORB[0];
    }
}

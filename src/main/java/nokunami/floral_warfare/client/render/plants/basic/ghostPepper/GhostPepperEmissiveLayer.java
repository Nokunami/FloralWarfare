package nokunami.floral_warfare.client.render.plants.basic.ghostPepper;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;
import static nokunami.floral_warfare.client.render.FWTextureUtils.ghostPepper;

public class GhostPepperEmissiveLayer<T extends GhostPepper> extends RenderLayer<T, GhostPepperModel<T>> {

    public GhostPepperEmissiveLayer(RenderLayerParent<T, GhostPepperModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            poseStack.pushPose();
            float cooldownTick = entity.getAlpha(partialTick);
            VertexConsumer emissive = buffer.getBuffer(FWRenderType.noShading(ghostPepper(entity, 2)));
            getParentModel().renderToBuffer(poseStack, emissive, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, cooldownTick);


            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);
            renderModel(getParentModel(), poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
//            poseStack.popPose();
        }
    }

    public void renderModel(GhostPepperModel<T> model, PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        VertexConsumer outline = buffer.getBuffer(FWRenderType.noShading(ghostPepper(entity, 1)));
        float cooldownTick = entity.getAlpha(partialTick);

        model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
        model.setupInvertedAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks, netHeadYaw, headPitch));
        model.renderToBuffer(poseStack, outline, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, cooldownTick);
    }
}

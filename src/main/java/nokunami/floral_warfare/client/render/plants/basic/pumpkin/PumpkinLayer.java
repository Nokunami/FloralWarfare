package nokunami.floral_warfare.client.render.plants.basic.pumpkin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.PumpkinModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Pumpkin;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

public class PumpkinLayer<T extends Pumpkin> extends RenderLayer<T, PumpkinModel<T>> {
    PumpkinModel<T> adultModel;

    public PumpkinLayer(RenderLayerParent<T, PumpkinModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        adultModel = new PumpkinModel<>(context.bakeLayer(FWModelLayers.PUMPKIN_OUTLINE));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        boolean jackenstein = entity.hasCustomName() && "Jackenstein".equals(entity.getName().getString());
        if (!entity.isInvisible()) {
            var model = adultModel;
            var path = plant("pumpkin/pumpkin" + (jackenstein ? "_jackenstein" : "") + (entity.isBaby() ? "_baby" : "") + ".png");
            var renderType = jackenstein ? FWRenderType.noShading(path) : getParentModel().renderType(path);
            VertexConsumer vertexConsumer = buffer.getBuffer(renderType);

            poseStack.pushPose();
            if (jackenstein) {
                poseStack.mulPose(Axis.XP.rotationDegrees(180));
                poseStack.scale(-1, -1, -1);
            }

            getParentModel().copyPropertiesTo(model);
//            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            model.setupInvertedAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks), netHeadYaw, headPitch);
            model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks), false);
            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            poseStack.popPose();

            poseStack.pushPose();
//            if (jackenstein) {
//                poseStack.mulPose(Axis.XP.rotationDegrees(180));
//                poseStack.scale(-1, -1, -1);
//            }
//            getParentModel().copyPropertiesTo(model);
//            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks));
//            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
//            model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            getParentModel().renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            poseStack.popPose();
        }
    }
}
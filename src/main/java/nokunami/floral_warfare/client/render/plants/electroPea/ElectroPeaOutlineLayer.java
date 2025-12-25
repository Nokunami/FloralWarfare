package nokunami.floral_warfare.client.render.plants.electroPea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.ElectroPeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.living.plants.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ElectroPeaOutlineLayer<T extends ElectroPea> extends RenderLayer<T, ElectroPeaModel<T>> {
    ElectroPeaModel<T> model;

    public ElectroPeaOutlineLayer(RenderLayerParent<T, ElectroPeaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new ElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA_OUTLINE));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.outline(FWTextureUtils.ELECTRO_PEA_OUTLINE));
//            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.entityTranslucentEmissive(FWTextureUtils.ELECTRO_PEA_OUTLINE, false));
//            getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);

            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.eyesNoAlpha(FWTextureUtils.ELECTRO_PEA_OUTLINE));
            float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);

            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);
            getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
            model.resetPosRot();
            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            model.extraAnim(entity, limbSwing, limbSwingAmount, entity.bodyRotation.position(), entity.bodyRotation.speed(), fall, partialTick, ageInTicks);
            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            poseStack.popPose();
        }
    }
}

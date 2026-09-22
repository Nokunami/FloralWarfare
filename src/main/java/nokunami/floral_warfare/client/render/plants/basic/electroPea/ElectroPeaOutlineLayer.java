package nokunami.floral_warfare.client.render.plants.basic.electroPea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ElectroPeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyElectroPeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ElectroPeaOutlineLayer<T extends ElectroPea> extends RenderLayer<T, ElectroPeaModel<T>> {
    ElectroPeaModel<T> model;
    BabyElectroPeaModel<T> babyModel;

    public ElectroPeaOutlineLayer(RenderLayerParent<T, ElectroPeaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new ElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA_OUTLINE));
        babyModel = new BabyElectroPeaModel<>(context.bakeLayer(FWModelLayers.ELECTRO_PEA_BABY_OUTLINE));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);

            ElectroPeaModel<T> model1 = entity.isBaby() ? babyModel : model;
            renderModel(model1, poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            poseStack.popPose();

            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.electroPea(entity, 2)));
            getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
        }
    }

    public void renderModel(ElectroPeaModel<T> model, PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.electroPea(entity, 1)));

//        model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
        model.setupInvertedAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks, netHeadYaw, headPitch));
//        model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks), true);
//        model.setupInvertedAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
    }
}

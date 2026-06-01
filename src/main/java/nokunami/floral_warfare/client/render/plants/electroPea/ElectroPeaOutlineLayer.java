package nokunami.floral_warfare.client.render.plants.electroPea;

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
import nokunami.floral_warfare.client.model.plants.basic.ElectroPeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyElectroPeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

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
//            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.ELECTRO_PEA_OUTLINE[entity.isBaby() ? 1 : 0]));
//            renderInvertedModel(vertexconsumer, poseStack, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);

            ElectroPeaModel<T> model1 = entity.isBaby() ? babyModel : model;
            renderModel(model1, poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            poseStack.popPose();
        }
    }

    public void renderInvertedModel(VertexConsumer vertexconsumer, PoseStack poseStack, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
//        float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
//        float bodyRot = entity.bodyRotation.position(partialTick);
//        float bodyRotAmount = entity.bodyRotation.speed(partialTick);

        poseStack.pushPose();
        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.scale(-1, -1, -1);
//        if (entity.isBaby()) {
//            getParentModel().copyPropertiesTo(babyModel);
//            babyModel.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            babyModel.resetPosRot(partialTick, entity);
//            babyModel.setupInvertedAnim(entity, ageInTicks, netHeadYaw, headPitch);
//            babyModel.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            babyModel.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
//        } else {
//            getParentModel().copyPropertiesTo(model);
//            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            model.resetPosRot(partialTick, entity);
//            model.setupInvertedAnim(entity, ageInTicks, netHeadYaw, headPitch);
//            model.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
//        }
        poseStack.popPose();
    }

    public void renderModel(ElectroPeaModel<T> model, PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        float bodyRot = entity.bodyRotation.position(partialTick);
        float bodyRotAmount = entity.bodyRotation.speed(partialTick);
//        float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
        float fall = entity.fall(partialTick);

//        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.ELECTRO_PEA_OUTLINE[entity.isBaby() ? 1 : 0]));
        VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.electroPea(entity, 1)));

        model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
        model.resetPosRot(partialTick, entity);
        model.setupInvertedAnim(entity, ageInTicks, netHeadYaw, headPitch);
//        model.extraAnim(entity, new FWModelProperties()
//                .setLimbSwings(limbSwing, limbSwingAmount)
//                .setBodyRotation(bodyRot, bodyRotAmount)
//                .setFall(fall)
//                .ticks(partialTick, ageInTicks));
        model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks));
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
    }
}

package nokunami.floral_warfare.client.render.plants.firePea;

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
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.FirePeaModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyFirePeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class FirePeaFireLayer<T extends FirePea> extends RenderLayer<T, FirePeaModel<T>> {
    FirePeaModel<T> adultModel;
    BabyFirePeaModel<T> babyModel;

    public FirePeaFireLayer(RenderLayerParent<T, FirePeaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        adultModel = new FirePeaModel<>(context.bakeLayer(FWModelLayers.FIRE_PEA_INVERT));
        babyModel = new BabyFirePeaModel<>(context.bakeLayer(FWModelLayers.FIRE_PEA_BABY_INVERT));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isWet())) {
            int i = (entity.tickCount) / 2 % 8;
            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.FIRE_PEA_FIRE[(entity.isBaby() ? 8 : 0) + i]));
//            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            float alpha = entity.brightness(partialTick);
            getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, alpha);
            renderInvertedModel(vertexconsumer, poseStack, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
        }
    }

    public void renderInvertedModel(VertexConsumer vertexconsumer, PoseStack poseStack, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
//        float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
        float alpha = entity.brightness(partialTick);
        float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
        float leafSwing = entity.customWalkAnim.position(partialTick);
        float leafSwingAmount = entity.customWalkAnim.speed(partialTick);
        float bodyRot = entity.bodyRotation.position(partialTick);
        float bodyRotAmount = entity.bodyRotation.speed(partialTick);
        FirePeaModel<T> model = entity.isBaby() ? babyModel : adultModel;

        poseStack.pushPose();
        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.scale(-1, -1, -1);
//        if (entity.isBaby()) {
//            getParentModel().copyPropertiesTo(babyModel);
//            babyModel.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            babyModel.resetPosRot(partialTick, entity);
//            babyModel.setupInvertedAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
//            babyModel.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            babyModel.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
//        } else {
//            getParentModel().copyPropertiesTo(model);
//            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            model.resetPosRot(partialTick, entity);
//            model.setupInvertedAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
//            model.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
//        }

        getParentModel().copyPropertiesTo(model);
        model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
        model.resetPosRot(partialTick, entity);
        model.setupInvertedAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
//        model.extraAnim(entity, new FWModelProperties()
//                .setLimbSwings(limbSwing, limbSwingAmount)
//                .setLeafSwings(leafSwing, leafSwingAmount)
//                .setBodyRotation(bodyRot, bodyRotAmount)
//                .setFall(fall)
//                .ticks(partialTick, ageInTicks));
        model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks));
        model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
        poseStack.popPose();
    }
}

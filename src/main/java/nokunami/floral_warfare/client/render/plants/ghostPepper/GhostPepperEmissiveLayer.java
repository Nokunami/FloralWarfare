package nokunami.floral_warfare.client.render.plants.ghostPepper;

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
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperModel;
import nokunami.floral_warfare.client.model.plants.basic.baby.BabyGhostPepperModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class GhostPepperEmissiveLayer<T extends GhostPepper> extends RenderLayer<T, GhostPepperModel<T>> {
    GhostPepperModel<T> model;
    BabyGhostPepperModel<T> babyModel;

    public GhostPepperEmissiveLayer(RenderLayerParent<T, GhostPepperModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new GhostPepperModel<>(context.bakeLayer(FWModelLayers.GHOST_PEPPER));
        babyModel = new BabyGhostPepperModel<>(context);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            VertexConsumer emissive = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.GHOST_PEPPER[(entity.isBaby() ? 5 : 1) + (entity.blink ? 1 : 0)]));
            getParentModel().renderToBuffer(poseStack, emissive, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);


            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);
//            getParentModel().prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            getParentModel().resetPosRot(partialTick, entity);
////            getParentModel().setupInvertedAnim(entity, ageInTicks, netHeadYaw, headPitch);
//            getParentModel().extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            getParentModel().renderToBuffer(poseStack, outline, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);

//            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            model.resetPosRot(partialTick, entity);
//            model.animations(true, entity, netHeadYaw, headPitch);
//            model.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            model.renderToBuffer(poseStack, outline, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            GhostPepperModel<T> model1 = entity.isBaby() ? babyModel : model;
            renderModel(model1, poseStack, buffer, packedLight, entity, limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch);
            poseStack.popPose();
        }
    }

    public void renderModel(GhostPepperModel<T> model, PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        float bodyRot = entity.bodyRotation.position(partialTick);
        float bodyRotAmount = entity.bodyRotation.speed(partialTick);
        float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);

        VertexConsumer outline = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.GHOST_PEPPER[entity.isBaby() ? 7 : 3]));

        model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
        model.resetPosRot(partialTick, entity);
        model.animations(true, entity, netHeadYaw, headPitch);
//        model.extraAnim(entity, new FWModelProperties()
//                .setLimbSwings(limbSwing, limbSwingAmount)
//                .setBodyRotation(bodyRot, bodyRotAmount)
//                .setFall(fall)
//                .ticks(partialTick, ageInTicks));
        model.extraAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks));
        model.renderToBuffer(poseStack, outline, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
    }
}

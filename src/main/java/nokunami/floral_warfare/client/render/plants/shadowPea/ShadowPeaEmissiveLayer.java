package nokunami.floral_warfare.client.render.plants.shadowPea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.ShadowPeaFlameModel;
import nokunami.floral_warfare.client.model.plants.basic.ShadowPeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ShadowPeaEmissiveLayer<T extends ShadowPea> extends RenderLayer<T, ShadowPeaModel<T>> {
    protected final EntityRenderDispatcher entityRenderDispatcher;
    ShadowPeaModel<T> model;
    ShadowPeaFlameModel<T> flame;

    public ShadowPeaEmissiveLayer(RenderLayerParent<T, ShadowPeaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        entityRenderDispatcher = context.getEntityRenderDispatcher();
        model = new ShadowPeaModel<>(context.bakeLayer(FWModelLayers.SHADOW_PEA));
        flame = new ShadowPeaFlameModel<>(context.bakeLayer(FWModelLayers.SHADOW_PEA_FLAME));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        poseStack.pushPose();
        if (!entity.isInvisible()) {
            int tick = (entity.tickCount) / 2 % 4;
//            poseStack.pushPose();
//            poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
//            VertexConsumer vertexConsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPeaFire(tick, entity.getConcealMint().isEmpowered())));
//            getParentModel().renderToBuffer(poseStack, vertexConsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
//            poseStack.popPose();

//            VertexConsumer vertexConsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPeaFire(tick, entity.getConcealMint().isEmpowered())));
            VertexConsumer vertexConsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPeaFire(0, false)));
//            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
            float leafSwing = entity.customWalkAnim.position(partialTick);
            float leafSwingAmount = entity.customWalkAnim.speed(partialTick);
            float bodyRot = entity.bodyRotation.position(partialTick);
            float bodyRotAmount = entity.bodyRotation.speed(partialTick);


//            flame.fire(poseStack, entityRenderDispatcher);
//            flame.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            flame.resetPosRot(partialTick, entity);
//            flame.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .leafSwings(leafSwing, leafSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
//            flame.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);


            model.fire(poseStack, entityRenderDispatcher);
//            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
//            model.resetPosRot(partialTick, entity);
//            model.extraAnim(entity, new FWModelProperties()
//                    .limbSwings(limbSwing, limbSwingAmount)
//                    .leafSwings(leafSwing, leafSwingAmount)
//                    .bodyRotation(bodyRot, bodyRotAmount)
//                    .fall(fall)
//                    .ticks(partialTick, ageInTicks));
            model.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);


            if (PlantHiding.instance(entity).isHiding()) {
                VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPea(tick, entity.isBaby(), entity.getConcealMint().isEmpowered())));
                getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
            }
        }
        poseStack.popPose();
    }
}

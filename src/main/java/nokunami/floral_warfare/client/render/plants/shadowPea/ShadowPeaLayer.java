package nokunami.floral_warfare.client.render.plants.shadowPea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.basic.FirePeaModel;
import nokunami.floral_warfare.client.model.plants.basic.ShadowPeaFlameModel;
import nokunami.floral_warfare.client.model.plants.basic.ShadowPeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.capability.hiding.PlantHiding;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.ShadowPea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ShadowPeaLayer<T extends ShadowPea> extends RenderLayer<T, ShadowPeaModel<T>> {
    protected final EntityRenderDispatcher entityRenderDispatcher;
    ShadowPeaModel<T> model;
    ShadowPeaFlameModel<T> flame;

    public ShadowPeaLayer(RenderLayerParent<T, ShadowPeaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        entityRenderDispatcher = context.getEntityRenderDispatcher();
        model = new ShadowPeaModel<>(context.bakeLayer(FWModelLayers.SHADOW_PEA));
//        flame = new ShadowPeaFlameModel<>(context.bakeLayer(FWModelLayers.SHADOW_PEA_FLAME));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        poseStack.pushPose();
        if (!entity.isInvisible()) {
            int tick = (entity.tickCount) / 2 % 8;
//            poseStack.pushPose();
//            poseStack.mulPose(entityRenderDispatcher.cameraOrientation());
//            VertexConsumer shadowVC = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPeaFire(tick, entity.getConcealMint().isEmpowered())));
//            getParentModel().renderToBuffer(poseStack, shadowVC, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
//            poseStack.popPose();

//            VertexConsumer shadowVC = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPeaFire(tick, entity.getConcealMint().isEmpowered())));
            VertexConsumer shadowVC = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPeaFire(tick, false)));
            getParentModel().renderToBuffer(poseStack, shadowVC, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);

            float alpha = entity.brightness(partialTick);
//            FirePeaModel<T> model = entity.isBaby() ? babyModel : adultModel;

            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);

            getParentModel().copyPropertiesTo(model);
            model.setupInvertedAnim(entity, new FWModelProperties(entity, partialTick, ageInTicks, netHeadYaw, headPitch));
            model.renderToBuffer(poseStack, shadowVC, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            poseStack.popPose();


            if (PlantHiding.instance(entity).isHiding()) {
                VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.shadowPea(tick, entity.isBaby(), entity.getConcealMint().isEmpowered())));
                getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
            }
        }
        poseStack.popPose();
    }
}

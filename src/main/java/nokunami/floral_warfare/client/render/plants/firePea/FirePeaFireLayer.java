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
import nokunami.floral_warfare.client.model.plants.FirePeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class FirePeaFireLayer<T extends FirePea> extends RenderLayer<T, FirePeaModel<T>> {
    FirePeaModel<T> model;

    public FirePeaFireLayer(RenderLayerParent<T, FirePeaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new FirePeaModel<>(context.bakeLayer(FWModelLayers.FIREPEA_FIRE_INVERT));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isWet())) {
            int i = (entity.tickCount) / 2 % FWTextureUtils.FIRE_PEA_FIRE.length;
//            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityTranslucent(FWTextureUtils.FIREPEA_FIRE[i]));
            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.FIRE_PEA_FIRE[i]));
            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, alpha);
            float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
            float bodyRot = entity.bodyRotation.position(partialTick);
            float bodyRotAmount = entity.bodyRotation.speed(partialTick);

            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(180));
            poseStack.scale(-1, -1, -1);
            getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
            model.resetPosRot(partialTick, entity);
            model.setupInvertedAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            model.extraAnim(entity, new FWModelProperties()
                    .limbSwings(limbSwing, limbSwingAmount)
                    .bodyRotation(bodyRot, bodyRotAmount)
                    .fall(fall)
                    .ticks(partialTick, ageInTicks));
            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            poseStack.popPose();
        }
    }
}

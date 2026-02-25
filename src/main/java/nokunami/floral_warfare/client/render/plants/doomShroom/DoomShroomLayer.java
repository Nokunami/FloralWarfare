package nokunami.floral_warfare.client.render.plants.doomShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.FWModelProperties;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.DoomShroomModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.DoomShroom;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class DoomShroomLayer<T extends DoomShroom> extends RenderLayer<T, DoomShroomModel<T>> {
    DoomShroomModel<T> model;

    public DoomShroomLayer(RenderLayerParent<T, DoomShroomModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new DoomShroomModel<>(context.bakeLayer(FWModelLayers.DOOM_SHROOM));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.DOOM_SHROOM[2]));
            float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);
            float bodyRot = entity.bodyRotation.position(partialTick);
            float bodyRotAmount = entity.bodyRotation.speed(partialTick);

            if (!entity.blink && !entity.isPlantSleeping()) {
                getParentModel().copyPropertiesTo(model);
                model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
                model.resetPosRot(partialTick, entity);
                model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
                model.extraAnim(entity, new FWModelProperties()
                        .limbSwings(limbSwing, limbSwingAmount)
                        .bodyRotation(bodyRot, bodyRotAmount)
                        .fall(fall)
                        .ticks(partialTick, ageInTicks));
                model.renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            }

            float alpha = Mth.lerp(partialTick, entity.explodeCooldownO, entity.explodeCooldown);
            int i = entity.isPlantSleeping() || entity.blink ? 1 : 0;
            VertexConsumer vertex1 = buffer.getBuffer(RenderType.entityTranslucent(FWTextureUtils.DOOM_SHROOM[i]));

            poseStack.pushPose();
            getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
            model.resetPosRot(partialTick, entity);
            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            model.extraAnim(entity, new FWModelProperties()
                    .limbSwings(limbSwing, limbSwingAmount)
                    .bodyRotation(bodyRot, bodyRotAmount)
                    .fall(fall)
                    .ticks(partialTick, ageInTicks));
            model.renderToBuffer(poseStack, vertex1, packedLight, OverlayTexture.NO_OVERLAY, 0.5F, 0.5F, 0.5F, alpha);
            poseStack.popPose();
        }
    }
}

package nokunami.floral_warfare.client.render.plants.curendula;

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
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.CurendulaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.living.plants.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class CurendulaGlowLayer<T extends Curendula> extends RenderLayer<T, CurendulaModel<T>> {
    CurendulaModel<T> model;

    public CurendulaGlowLayer(RenderLayerParent<T, CurendulaModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new CurendulaModel<>(context.bakeLayer(FWModelLayers.CURENDULA_GLOW));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            RenderType renderLayer = RenderType.entityTranslucentEmissive(FWTextureUtils.CURENDULA[2]);
            VertexConsumer vertex = buffer.getBuffer(renderLayer);
            float fall = Mth.lerp(partialTick, entity.fallAnimO, entity.fallAnim);

            getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
            model.resetPosRot();
            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            model.extraAnim(entity, limbSwing, limbSwingAmount, entity.bodyRotation.position(), entity.bodyRotation.speed(), fall, partialTick, ageInTicks);
            model.renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
        }
    }
}

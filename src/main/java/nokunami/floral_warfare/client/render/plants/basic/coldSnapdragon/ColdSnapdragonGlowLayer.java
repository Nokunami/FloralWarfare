package nokunami.floral_warfare.client.render.plants.basic.coldSnapdragon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import nokunami.floral_warfare.client.model.plants.basic.ColdSnapdragonModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.winter.ColdSnapdragon;
import org.jetbrains.annotations.NotNull;

public class ColdSnapdragonGlowLayer<T extends ColdSnapdragon> extends RenderLayer<T, ColdSnapdragonModel<T>> {

    public ColdSnapdragonGlowLayer(RenderLayerParent<T, ColdSnapdragonModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            float alpha = entity.brightness(partialTick);
            VertexConsumer emissive = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.coldSnapdragon(entity, 2)));
            getParentModel().renderToBuffer(poseStack, emissive, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);

            VertexConsumer glow = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.coldSnapdragon(entity, 1)));
            if (alpha > 0)
                getParentModel().renderToBuffer(poseStack, glow, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
        }
    }
}

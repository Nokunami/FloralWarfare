package nokunami.floral_warfare.client.render.plants.curendula;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.api.MathFunc;
import nokunami.floral_warfare.client.model.plants.basic.CurendulaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.reinforce.Curendula;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

@OnlyIn(Dist.CLIENT)
public class CurendulaGlowLayer<T extends Curendula> extends RenderLayer<T, CurendulaModel<T>> {

    public CurendulaGlowLayer(RenderLayerParent<T, CurendulaModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
//            float alpha = entity.brightness(partialTick);
            float alpha = MathFunc.Easing.easeInCirc.apply(entity.brightness(partialTick));
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShading(plant("curendula/curendula_glow.png")));

            if (alpha > 0) {
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            }
        }
    }
}

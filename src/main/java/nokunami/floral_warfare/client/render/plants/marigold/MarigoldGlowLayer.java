package nokunami.floral_warfare.client.render.plants.marigold;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.api.MathFunc;
import nokunami.floral_warfare.client.model.plants.basic.MarigoldModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.Marigold;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class MarigoldGlowLayer<T extends Marigold> extends RenderLayer<T, MarigoldModel<T>> {
    public static ResourceLocation[] GLOW = {
            fwId("textures/entity/plants/marigold/marigold_silver.png"),
            fwId("textures/entity/plants/marigold/marigold_gold.png")
    };

    public MarigoldGlowLayer(RenderLayerParent<T, MarigoldModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isPlantBaby())) {
            float alpha = MathFunc.Easing.easeInCirc.apply(entity.brightness(partialTick));
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShading(GLOW[entity.getMoneyType()]));

            if (alpha > 0) {
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            }
        }
    }
}

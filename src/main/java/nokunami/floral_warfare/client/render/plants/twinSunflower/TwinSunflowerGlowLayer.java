package nokunami.floral_warfare.client.render.plants.twinSunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.client.model.plants.basic.TwinSunflowerModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.TwinSunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class TwinSunflowerGlowLayer<T extends TwinSunflower> extends RenderLayer<T, TwinSunflowerModel<T>> {
    public static ResourceLocation GLOW = FloralWarfare.fwId("textures/entity/plants/twin_sunflower/twin_sunflower_glow.png");

    public TwinSunflowerGlowLayer(RenderLayerParent<T, TwinSunflowerModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            float alpha = entity.brightness(partialTick);
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShading(GLOW));

            if (alpha > 0) {
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            }
        }
    }
}

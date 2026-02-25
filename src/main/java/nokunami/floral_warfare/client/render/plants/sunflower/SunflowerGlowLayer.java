package nokunami.floral_warfare.client.render.plants.sunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.plants.SunflowerModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.id;

public class SunflowerGlowLayer<T extends Sunflower> extends RenderLayer<T, SunflowerModel<T>> {
    public static ResourceLocation GLOW = id("textures/entity/plants/sunflower/sunflower_glow.png");
//    public static ResourceLocation GLOW = FWResLoc("textures/entity/plants/sunflower/sunflower.png");

    public SunflowerGlowLayer(RenderLayerParent<T, SunflowerModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShading(GLOW));

            if (alpha > 0) {
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            }
        }
    }
}

package nokunami.floral_warfare.client.render.plants.sunflower;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.MathFunc;
import nokunami.floral_warfare.client.model.plants.basic.SunflowerModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.enlighten.Sunflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.fwId;

public class SunflowerGlowLayer<T extends Sunflower> extends RenderLayer<T, SunflowerModel<T>> {
    public static ResourceLocation GLOW = FloralWarfare.fwId("textures/entity/plants/sunflower/sunflower_glow.png");

    public SunflowerGlowLayer(RenderLayerParent<T, SunflowerModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isPlantBaby())) {
//            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
//            float alpha = entity.brightness(partialTick);
            float alpha = MathFunc.Easing.easeInCirc.apply(entity.brightness(partialTick));
//            alpha *= alpha;
            alpha = Mth.lerp(alpha, 0, entity.isDoubleSun() ? 1 : 0.5F);
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShading(GLOW));

            if (alpha > 0) {
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, alpha);
            }
        }
    }
}

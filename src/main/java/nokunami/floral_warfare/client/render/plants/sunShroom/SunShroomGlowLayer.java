package nokunami.floral_warfare.client.render.plants.sunShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.plants.SunShroomModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.SunShroom;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.FloralWarfare.FWResLoc;

@OnlyIn(Dist.CLIENT)
public class SunShroomGlowLayer<T extends SunShroom> extends RenderLayer<T, SunShroomModel<T>> {
    public static ResourceLocation GLOW = FWResLoc("textures/entity/plants/sun_shroom/sun_shroom_glow.png");

    public SunShroomGlowLayer(RenderLayerParent<T, SunShroomModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            float eyeRGB = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
//            RenderType renderLayer = RenderType.entityTranslucentEmissive(GLOW);
            RenderType renderLayer = FWRenderType.eyesNoAlpha(GLOW);
            VertexConsumer vertex = buffer.getBuffer(renderLayer);
            getParentModel().renderToBuffer(poseStack, vertex, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, eyeRGB);
        }
    }
}

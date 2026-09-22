package nokunami.floral_warfare.client.render.plants.basic.moonflower;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.FloralWarfare;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.client.model.plants.basic.MoonflowerModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.capability.lunarPower.ConcealMintPowered;
import nokunami.floral_warfare.common.entity.plants.basic.conceal.Moonflower;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

public class MoonflowerLayer<T extends Moonflower> extends RenderLayer<T, MoonflowerModel<T>> {
    public static ResourceLocation GLOW = FloralWarfare.fwId("textures/entity/plants/moonflower/moonflower_glow.png");

    public MoonflowerLayer(RenderLayerParent<T, MoonflowerModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isPlantBaby())) {
            var concealMint = ConcealMintPowered.instance(entity);

            if (concealMint != null && entity.isEmpowered()) {
                VertexConsumer empoweredVC = buffer.getBuffer(FWRenderType.noShadingNoCull(plant("moonflower/moonflower_empowered.png")));
                getParentModel().renderToBuffer(poseStack, empoweredVC, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
            }

            float brightness = Easing.easeInCirc.apply(entity.brightness(partialTick));
            brightness = Mth.lerp(brightness, 0, entity.isDoubleSun() ? 1 : 0.5F);
            VertexConsumer vertex = buffer.getBuffer(FWRenderType.noShadingNoCull(GLOW));

            if (brightness > 0) {
                getParentModel().renderToBuffer(poseStack, vertex, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, brightness);
            }
        }
    }
}

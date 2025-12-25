package nokunami.floral_warfare.client.render.plants.sunShroom;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import nokunami.floral_warfare.client.model.geom.FWModelLayers;
import nokunami.floral_warfare.client.model.plants.SmallSunShroomModel;
import nokunami.floral_warfare.client.model.plants.SunShroomModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.living.plants.enlighten.SunShroom;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class SunShroomLayer<T extends SunShroom> extends RenderLayer<T, SmallSunShroomModel<T>> {
    SunShroomModel<T> model;

    public SunShroomLayer(RenderLayerParent<T, SmallSunShroomModel<T>> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        model = new SunShroomModel<>(context.bakeLayer(FWModelLayers.SUN_SHROOM));
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, @NotNull T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            float alpha = 0;
            if (entity.getGrowthTick() <= 20) alpha = 1;
            int i = entity.isPlantSleeping() ? 2 : entity.blink ? 1 : 0;
            ResourceLocation resourcelocation = FWTextureUtils.SUN_SHROOM[i];
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(resourcelocation));
            this.getParentModel().copyPropertiesTo(model);
            model.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
            model.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
            model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, alpha);
        }
    }
}

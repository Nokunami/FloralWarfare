package nokunami.floral_warfare.client.render.plants.firePea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.basic.FirePeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class FirePeaEmissiveLayer<T extends FirePea> extends RenderLayer<T, FirePeaModel<T>> {

    public FirePeaEmissiveLayer(RenderLayerParent<T, FirePeaModel<T>> pRenderer) { super(pRenderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isWet())) {
            int i = (entity.isBaby() ? 6 : 2) + (entity.blink || !entity.isPlantAlive() ? 1 : 0);
            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.FIRE_PEA[i]));
//            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            float alpha = entity.brightness(partialTick);
            getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, alpha);
        }
    }
}

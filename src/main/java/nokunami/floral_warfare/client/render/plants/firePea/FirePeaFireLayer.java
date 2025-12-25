package nokunami.floral_warfare.client.render.plants.firePea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import nokunami.floral_warfare.client.model.plants.FirePeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.living.plants.pepper.FirePea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class FirePeaFireLayer<T extends FirePea> extends RenderLayer<T, FirePeaModel<T>> {

    public FirePeaFireLayer(RenderLayerParent<T, FirePeaModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isWet())) {
            int i = (entity.tickCount) / 2 % FWTextureUtils.FIREPEA_FIRE.length;
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityTranslucent(FWTextureUtils.FIREPEA_FIRE[i]));
            float alpha = Mth.lerp(partialTick, entity.brightnessLayerO, entity.brightnessLayer);
            getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, alpha);
        }
    }
}

package nokunami.floral_warfare.client.render.plants.firePea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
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
        if (!entity.isInvisible()) {
            int i = (entity.tickCount) / 2 % FWTextureUtils.FIREPEA_FIRE.length;
//            renderColoredCutoutModel(this.getParentModel(), FWTextureUtils.FIREPEA_FIRE[i], poseStack, buffer, FULL_BRIGHT, entity, 1, 1, 1);
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(FWTextureUtils.FIREPEA_FIRE[i]));
            float alpha = 1;
            if (!entity.isPlantAlive()) {
                alpha -= 0.1F;
            }
            this.getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), alpha, alpha, alpha, alpha);
        }
    }
}

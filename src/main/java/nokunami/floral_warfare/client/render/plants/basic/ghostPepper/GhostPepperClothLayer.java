package nokunami.floral_warfare.client.render.plants.basic.ghostPepper;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.basic.GhostPepperModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.pepper.GhostPepper;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.ghostPepperCloth;

public class GhostPepperClothLayer<T extends GhostPepper> extends RenderLayer<T, GhostPepperModel<T>> {

    public GhostPepperClothLayer(RenderLayerParent<T, GhostPepperModel<T>> renderer) {
        super(renderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
            int i = (entity.tickCount) / 3 % (entity.isPlantBaby() && entity.getScareState() != 2 ? 3 : 4);
            float cooldownTick = entity.getAlpha(partialTick);
            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.entityTranslucent(ghostPepperCloth(entity, i)));
            getParentModel().renderToBuffer(poseStack, vertexconsumer, packedLight, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, cooldownTick);
        }
    }
}

package nokunami.floral_warfare.client.render.plants.gatlingPea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.basic.GatlingPeaModel;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.appease.GatlingPea;
import org.jetbrains.annotations.NotNull;

public class GatlingPeaHelmetLayer<T extends GatlingPea> extends RenderLayer<T, GatlingPeaModel<T>> {

    public GatlingPeaHelmetLayer(RenderLayerParent<T, GatlingPeaModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!(entity.isInvisible() || entity.isWet())) {
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutout(FWTextureUtils.GATLING_PEA[entity.isAlt() ? 3 : 2]));
            getParentModel().renderToBuffer(poseStack, vertexconsumer, packedLight, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
        }
    }
}

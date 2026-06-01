package nokunami.floral_warfare.client.render.plants.electroPea;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import nokunami.floral_warfare.client.model.plants.basic.ElectroPeaModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.client.render.FWTextureUtils;
import nokunami.floral_warfare.common.entity.plants.basic.fila.ElectroPea;
import org.jetbrains.annotations.NotNull;

import static net.minecraft.client.renderer.LightTexture.FULL_BRIGHT;

public class ElectroPeaEmissiveLayer<T extends ElectroPea> extends RenderLayer<T, ElectroPeaModel<T>> {

    public ElectroPeaEmissiveLayer(RenderLayerParent<T, ElectroPeaModel<T>> pRenderer) {
        super(pRenderer);
    }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.ELECTRO_PEA_EMISSIVE[(entity.isBaby() ? 2 : 0) + (entity.blink || !entity.isPlantAlive() ? 1 : 0)]));
            VertexConsumer vertexconsumer = buffer.getBuffer(FWRenderType.noShading(FWTextureUtils.electroPea(entity, 2)));
            this.getParentModel().renderToBuffer(poseStack, vertexconsumer, FULL_BRIGHT, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
        }
    }
}

package nokunami.floral_warfare.client.render.plants.basic.potatoMine;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import nokunami.floral_warfare.api.Easing;
import nokunami.floral_warfare.client.model.plants.basic.PotatoMineModel;
import nokunami.floral_warfare.client.render.FWRenderType;
import nokunami.floral_warfare.common.entity.plants.basic.bombard.PotatoMine;
import org.jetbrains.annotations.NotNull;

import static nokunami.floral_warfare.client.render.FWTextureUtils.plant;

public class PotatoMineDetectorLayer<T extends PotatoMine> extends RenderLayer<T, PotatoMineModel<T>> {

    public PotatoMineDetectorLayer(RenderLayerParent<T, PotatoMineModel<T>> renderer) { super(renderer); }

    @Override
    public void render(@NotNull PoseStack poseStack, @NotNull MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!entity.isInvisible()) {
//            float tick = (float) Mth.lerp(partialTick, entity.detectorTickO, entity.getBrightness());
            float tick = entity.brightness(partialTick);
            tick = Easing.easeInExpo.apply(tick);

            VertexConsumer vertexConsumer = buffer.getBuffer(FWRenderType.noShading(plant("potato_mine/potato_mine" + (entity.isBaby() ? "_baby" : "") +"_detector.png")));
            getParentModel().renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 1, 1, 1, tick);
        }
    }
}
